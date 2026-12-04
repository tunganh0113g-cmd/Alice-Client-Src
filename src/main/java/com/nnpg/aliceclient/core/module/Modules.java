package com.nnpg.aliceclient.core.module;

import com.nnpg.aliceclient.AliceClient;
import com.nnpg.aliceclient.access.b.hG;
import com.nnpg.aliceclient.bridge.port18.AutoShopContract;
import com.nnpg.aliceclient.core.event.AliceHandler;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.event.events.GameJoinedEvent;
import com.nnpg.aliceclient.core.event.events.GameLeftEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.BooleanSupplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
public final class Modules {
   private final EventBus bus;
   private final BooleanSupplier inGame;
   private final ModuleGate gate;
   private final Executor clientThread;
   private final ModuleMessages messages;
   private volatile boolean revoked;
   private ModuleStore store = ModuleStore.NONE;
   private final Map<String, Category> categories = new LinkedHashMap<>();
   private final Map<String, Module> byName = new LinkedHashMap<>();
   private final Map<Class<?>, Module> byClass = new HashMap<>();
   private final Map<Category, List<Module>> groups = new LinkedHashMap<>();
   private final List<Module> active = new ArrayList<>();
public Modules(EventBus var1, BooleanSupplier var2, ModuleGate var3, Executor var4, ModuleMessages var5) {
      this.bus = Objects.requireNonNull(var1, "bus");
      this.inGame = Objects.requireNonNull(var2, "inGame");
      this.gate = Objects.requireNonNull(var3, "gate");
      this.clientThread = Objects.requireNonNull(var4, "clientThread");
      this.messages = Objects.requireNonNull(var5, "messages");
      var1.subscribe(new Modules.SessionHooks());
   }

   public static void installGate(ModuleGate var0) {
      Modules.GateHolder.pp$fcdfc3c7$install(var0);
   }

   public static Modules get() {
      return Modules.Global.INSTANCE;
   }

   public static void registerCategory(Category var0) {
      get().addCategory(var0);
   }

   public static Iterable<Category> loopCategories() {
      return get().getCategories();
   }

   public void addCategory(Category var1) {
      Objects.requireNonNull(var1, "category");
      String var2 = key(var1.name);
      Category var3 = this.categories.get(var2);
      if (var3 != var1) {
         if (var3 != null) {
            throw new IllegalArgumentException("Category already registered: " + var1.name);
         }

         this.categories.put(var2, var1);
         this.groups.put(var1, new ArrayList<>());
      }
   }

   public List<Category> getCategories() {
      return List.copyOf(this.categories.values());
   }

   public boolean isRegistered(Category var1) {
      return var1 != null && this.categories.get(key(var1.name)) == var1;
   }

   public void add(Module var1) {
      Objects.requireNonNull(var1, "module");
      if (!this.isRegistered(var1.category)) {
         throw new IllegalArgumentException("Module " + var1.name + " uses unregistered category " + var1.category);
      }

      var1.pp$fcdfc3c7$attach(this);
      Module var2 = this.byName.get(key(var1.name));
      if (var2 != var1) {
         if (var2 != null) {
            this.remove(var2);
         }

         Module var3 = this.byClass.get(var1.getClass());
         if (var3 != null) {
            AliceClient.LOG.warn("Module {} replaces {}: one module per class", var1.name, var3.name);
            this.remove(var3);
         }

         this.byName.put(key(var1.name), var1);
         this.byClass.put(var1.getClass(), var1);
         this.groups.get(var1.category).add(var1);
         this.store.saved(var1.name).ifPresent(var1::fromTag);
      }
   }

   public void addDelivered(Module var1) {
      if (this.get(var1.name) == null && !this.byClass.containsKey(var1.getClass())) {
         this.add(var1);
         if (var1 instanceof AutoShopContract) {
            var1.toggle();
         }
      } else {
         throw new IllegalStateException("Delivered module conflicts with an existing module: " + var1.name);
      }
   }

   public void restoreDeliveredActivation(Module var1) {
      if (!(var1 instanceof AutoShopContract)) {
         if (this.get(var1.name) == var1 && this.store.saved(var1.name).map(var0 -> var0.getBoolean("active", false)).orElse(false)) {
            var1.enable();
         }
      }
   }

   public void removeDelivered(Module var1, boolean var2) {
      if (this.get(var1.name) == var1) {
         try {
            if (var2) {
               this.store.remember(var1);
            }
         } finally {
            this.remove(var1);
         }
      }
   }

   private void remove(Module var1) {
      var1.disable();
      this.byName.remove(key(var1.name));
      this.byClass.remove(var1.getClass(), var1);
      this.groups.get(var1.category).remove(var1);
      var1.pp$fcdfc3c7$detach();
   }

   public <T extends Module> T get(Class<T> var1) {
      return (T)var1.cast(this.byClass.get(var1));
   }

   public <T> T contract(Class<T> var1) {
      Objects.requireNonNull(var1, "contract");
      Object var2 = null;

      for (Module var4 : List.copyOf(this.byName.values())) {
         if (var1.isInstance(var4)) {
            if (var2 != null) {
               return null;
            }

            var2 = var1.cast(var4);
         }
      }

      return (T)var2;
   }

   public Module get(String var1) {
      return var1 == null ? null : this.byName.get(key(var1));
   }

   public boolean isActive(Class<? extends Module> var1) {
      Module var2 = this.byClass.get(var1);
      return var2 != null && var2.isActive();
   }

   public List<Module> getAll() {
      return List.copyOf(this.byName.values());
   }

   public List<Module> getActive() {
      return List.copyOf(this.active);
   }

   public List<Module> getGroup(Category var1) {
      List var2 = this.groups.get(var1);
      return var2 == null ? List.of() : Collections.unmodifiableList(new ArrayList<>(var2));
   }

   public int getCount() {
      return this.byName.size();
   }

   public void disableAll() {
      for (Module var2 : List.copyOf(this.active)) {
         var2.disable();
      }
   }

   public void revoke() {
      this.revoked = true;
      this.clientThread.execute(this::disableAll);
   }

   public void suspend() {
      this.clientThread.execute(() -> {
         for (Module var2 : List.copyOf(this.active)) {
            var2.pp$fcdfc3c7$sessionEnded();
         }
      });
   }

   public boolean isOpen() {
      return !this.revoked && this.gate.isOpen();
   }

   public void setStore(ModuleStore var1) {
      this.store = Objects.requireNonNull(var1, "store");
   }

   public EventBus pp$fcdfc3c7$bus() {
      return this.bus;
   }

   public ModuleMessages pp$fcdfc3c7$messages() {
      return this.messages;
   }

   public boolean pp$fcdfc3c7$shouldRun(Module var1) {
      return var1.runInMainMenu || this.inGame.getAsBoolean();
   }

   public void pp$fcdfc3c7$activated(Module var1) {
      if (!this.active.contains(var1)) {
         this.active.add(var1);
      }
   }

   public void pp$fcdfc3c7$deactivated(Module var1) {
      this.active.remove(var1);
   }

   public void pp$fcdfc3c7$reportFailure(Module var1, String var2, Throwable var3) {
      AliceClient.LOG.error("Module {} failed in {}", new Object[]{var1.name, var2, var3});

      try {
         this.messages.send(var1, ModuleMessages.Level.ERROR, Text.literal(var2 + " failed: " + var3));
      } catch (RuntimeException var5) {
         AliceClient.LOG.error("Module message sink failed", var5);
      }
   }

   private static String key(String var0) {
      return var0.toLowerCase(Locale.ROOT);
   }

   static {
      _i0XPT8GjNknb425/* $VF was: 4i0XPT8GjNknb425 */();
   }

@GeneratedMethod
   private static void _i0XPT8GjNknb425/* $VF was: 4i0XPT8GjNknb425 */() {
      "contract" = b052gdGvPIBBg0Ib(new char[]{'᫅', '菎', '稙', '傗', '㿼', '\ue9f4', '殝', '᧫'}, 5245L, -1438343987);
      "store" = b052gdGvPIBBg0Ib(new char[]{'\ued49', 'ྃ', '륱', '\uf4a9', '墱'}, 55329L, 126634925);
      "active" = b052gdGvPIBBg0Ib(new char[]{'\u2437', '铰', '\udc5e', '倊', '\uf330', '輦'}, 34885L, 774607673);
      "category" = b052gdGvPIBBg0Ib(new char[]{'픍', '냰', '㷂', '顺', 'ꢒ', 'Ḑ', '莌', '\u180e'}, 43722L, -36600310);
      "Category already registered: " = b052gdGvPIBBg0Ib(
         new char[]{
            '齷',
            '襺',
            '퇮',
            '壾',
            '聫',
            '\ude62',
            '緝',
            '뽶',
            '槺',
            '氜',
            '篓',
            '섩',
            'ˋ',
            '\uf02c',
            '卻',
            '㯖',
            '宔',
            '괡',
            '忞',
            '⎔',
            '祵',
            '₤',
            '흃',
            '剚',
            '谈',
            '\ue2b8',
            '䠚',
            'ࡁ',
            '鉜'
         },
         64707L,
         1931171821
      );
      "Delivered module conflicts with an existing module: " = b052gdGvPIBBg0Ib(
         new char[]{
            '\uf2f2',
            'ⅾ',
            'ꢞ',
            'ᾪ',
            '\uf520',
            '钘',
            'ጽ',
            '\uf6aa',
            '㞌',
            '쭟',
            '绲',
            '퍴',
            '炘',
            '퍨',
            '턢',
            'Ḫ',
            '⁔',
            'ㄜ',
            '⩐',
            'ㇽ',
            '㏘',
            '䅛',
            '\ude16',
            '꿴',
            'Ữ',
            '㋎',
            '\uf03f',
            '̌',
            '癷',
            '纩',
            '堷',
            'ᛟ',
            '赗',
            '썅',
            '柋',
            '䵒',
            '煮',
            '䷆',
            '旜',
            '䗃',
            '捅',
            '\ue341',
            '鮘',
            '\u20cb',
            '凓',
            '遐',
            '\ud88a',
            '馊',
            '\udf5e',
            '괘',
            '\udfc8',
            '鰓'
         },
         13225L,
         442475919
      );
      "gate" = b052gdGvPIBBg0Ib(new char[]{'蟅', '䠶', '៶', '玢'}, 56165L, 1599476747);
      "clientThread" = b052gdGvPIBBg0Ib(new char[]{'\uf622', '腏', 'ꫧ', 'ㆾ', '䎣', '늑', '\uf262', 'ᕷ', '䂻', '妼', '꒫', '傏'}, 70726L, 91603063);
      "bus" = b052gdGvPIBBg0Ib(new char[]{'觊', '覜', '짡'}, 82005L, 2097173756);
      "inGame" = b052gdGvPIBBg0Ib(new char[]{'ᛁ', '\uf7d3', '\uea64', '둦', '詋', '忀'}, 24969L, -2010265916);
      "messages" = b052gdGvPIBBg0Ib(new char[]{'甁', '\ue4fc', '\uf2f9', '\u206c', '痶', '攀', '蜃', '픜'}, 9224L, 1824572940);
      "Module {} failed in {}" = b052gdGvPIBBg0Ib(
         new char[]{'骍', '\uf14e', '扦', '⩶', '줪', '쌚', '\ued97', '囤', '\udb23', '僯', '秬', '扎', '㳥', '㓱', '娚', '㋫', '᪺', 'ꕒ', '棔', '혓', '⒇', 'Ԋ'},
         90785L,
         510051168
      );
      " failed: " = b052gdGvPIBBg0Ib(new char[]{'퀧', 'ᅙ', '伯', '攒', '⬋', '\uf140', '\ue4e2', 'ꑕ', '㜿'}, 48400L, 740882647);
      "Module message sink failed" = b052gdGvPIBBg0Ib(
         new char[]{
            'ඪ',
            'ࠆ',
            '묂',
            '뿢',
            '婹',
            '\udad8',
            '\ufdde',
            '橺',
            'ꈼ',
            '伪',
            '\udf6d',
            '\uf5ea',
            '\udbbb',
            'ุ',
            '◞',
            '캬',
            '溱',
            '햷',
            '족',
            '镳',
            '熲',
            '\uf094',
            '旟',
            'ƛ',
            '픝',
            '씽'
         },
         53854L,
         -2045148103
      );
      "Module {} replaces {}: one module per class" = b052gdGvPIBBg0Ib(
         new char[]{
            '뵏',
            '\ue05c',
            '\u2efa',
            '\ue402',
            '\uf5b0',
            '璲',
            '\uf866',
            '껜',
            '\uf5c5',
            'ꡙ',
            '࢈',
            '䴚',
            '瓍',
            '磱',
            '큏',
            '蓼',
            '䭰',
            '\uee6a',
            'ῲ',
            '\ue3cc',
            'ꋀ',
            '᱇',
            '缾',
            '퍸',
            '╓',
            '旜',
            'ພ',
            '\ud812',
            '↓',
            '咛',
            '\ud88b',
            '쯳',
            '㟝',
            '꣗',
            '떂',
            '拆',
            '\ud8cf',
            '\ue55d',
            '動',
            '⻋',
            '\ue789',
            '긎',
            '䵍'
         },
         71066L,
         1900459430
      );
      " uses unregistered category " = b052gdGvPIBBg0Ib(
         new char[]{
            'ဈ',
            '\ude04',
            '鬁',
            '\ue6a6',
            '퇧',
            '탍',
            '穻',
            '䲹',
            '虎',
            '륬',
            '甹',
            '\uec46',
            'ዿ',
            '⟹',
            '⻋',
            '귝',
            '뫙',
            '轝',
            '诲',
            '뢴',
            '\ud9d5',
            '뵡',
            'ᙓ',
            '멘',
            '\ue5f7',
            '朋',
            '涃',
            '\ud93f'
         },
         87344L,
         315590312
      );
      "module" = b052gdGvPIBBg0Ib(new char[]{'㑽', '呪', '쎾', 'ꖖ', '\u0e70', '촺'}, 66159L, 531359675);
      "Module " = b052gdGvPIBBg0Ib(new char[]{'嚂', '\uf444', '寂', '\u0af2', '퓱', 'Ᏸ', '훾'}, 25854L, 1696883441);
   }

   private static final class GateHolder {
      private static ModuleGate installed;
      private static boolean taken;
public static synchronized void pp$fcdfc3c7$install(ModuleGate var0) {
         Objects.requireNonNull(var0, "gate");
         if (taken) {
            throw new IllegalStateException("Modules.get() already created the registry; gate is fixed");
         }

         if (installed != null) {
            throw new IllegalStateException("A module gate is already installed");
         }

         installed = var0;
      }

      public static synchronized ModuleGate pp$fcdfc3c7$take() {
         taken = true;
         return installed != null ? installed : ModuleGate.DENY;
      }

}

   private static final class Global {
      public static final Modules INSTANCE = new Modules(
         AliceClient.EVENT_BUS,
         AliceClient.GAME_SESSION::inGame,
         Modules.GateHolder.pp$fcdfc3c7$take(),
         var0 -> MinecraftClient.getInstance().execute(var0),
         new hG()
      );
   }

   private final class SessionHooks {
      @AliceHandler(order = 0)
      private void onGameJoined(GameJoinedEvent var1) {
         for (Module var3 : List.copyOf(Modules.this.active)) {
            if (!var3.runInMainMenu) {
               var3.pp$fcdfc3c7$sessionStarted();
            }
         }
      }

      @AliceHandler(order = 1)
      private void onGameLeft(GameLeftEvent var1) {
         for (Module var3 : List.copyOf(Modules.this.active)) {
            if (!var3.runInMainMenu) {
               var3.pp$fcdfc3c7$sessionEnded();
            }
         }
      }
   }
}
