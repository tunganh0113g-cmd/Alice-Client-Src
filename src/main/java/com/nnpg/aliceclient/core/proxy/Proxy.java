package com.nnpg.aliceclient.core.proxy;

import com.nnpg.aliceclient.access.b.in;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Pattern;
public final class Proxy {
   public static final int MAX_NAME_LENGTH = 64;
   public static final int MAX_CREDENTIAL_LENGTH = 255;
   private static final Pattern DOTTED_NUMERIC = Pattern.compile(Proxy.tgVoOB62iAGaGdJo[5]);
   private static final Pattern HOST_LABEL = Pattern.compile(Proxy.tgVoOB62iAGaGdJo[4]);
   private final String name;
   private final ProxyType type;
   private final String address;
   private final int port;
   private final String username;
   private final String password;
   private volatile boolean enabled;
   private volatile Proxy.Status status = Proxy.Status.UNCHECKED;
   private volatile long latencyMs = -1L;
   private volatile String checkMessage = "";
   @GeneratedField
   private static String[] tgVoOB62iAGaGdJo = new String[20];

   public Proxy(String var1, ProxyType var2, String var3, int var4, String var5, String var6) {
      this.type = Objects.requireNonNull(var2, tgVoOB62iAGaGdJo[13]);
      this.address = normaliseAddress(var3);
      if (var4 >= 1 && var4 <= 65535) {
         this.port = var4;
         this.username = checkCredential(tgVoOB62iAGaGdJo[11], var5);
         this.password = checkCredential(tgVoOB62iAGaGdJo[12], var6);
         if (!this.password.isEmpty() && this.username.isEmpty()) {
            throw new IllegalArgumentException(tgVoOB62iAGaGdJo[15]);
         }

         if (var2 == ProxyType.SOCKS4 && !this.password.isEmpty()) {
            throw new IllegalArgumentException(tgVoOB62iAGaGdJo[14]);
         }

         this.name = checkName(var1, this.address + tgVoOB62iAGaGdJo[0] + var4);
      } else {
         throw new IllegalArgumentException(tgVoOB62iAGaGdJo[16] + var4);
      }
   }

   public String getName() {
      return this.name;
   }

   public ProxyType getType() {
      return this.type;
   }

   public String getAddress() {
      return this.address;
   }

   public int getPort() {
      return this.port;
   }

   public String getUsername() {
      return this.username;
   }

   public String getPassword() {
      return this.password;
   }

   public boolean hasCredentials() {
      return !this.username.isEmpty();
   }

   public String getEndpoint() {
      return this.address + tgVoOB62iAGaGdJo[0] + this.port;
   }

   public boolean sameEndpoint(Proxy var1) {
      return var1 != null && this.type == var1.type && this.address.equals(var1.address) && this.port == var1.port;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public Proxy.Status getStatus() {
      return this.status;
   }

   public long getLatencyMs() {
      return this.latencyMs;
   }

   public String getCheckMessage() {
      return this.checkMessage;
   }

   public void pp$ece54503$setEnabled(boolean var1) {
      this.enabled = var1;
   }

   public void pp$ece54503$markChecking() {
      this.status = Proxy.Status.CHECKING;
   }

   public void pp$ece54503$recordCheck(in var1) {
      if (var1.c()) {
         this.latencyMs = var1.d();
         this.checkMessage = "";
         this.status = Proxy.Status.ALIVE;
      } else {
         this.latencyMs = -1L;
         this.checkMessage = var1.f();
         this.status = Proxy.Status.DEAD;
      }
   }

   @Override
   public String toString() {
      return tgVoOB62iAGaGdJo[19] + this.name + tgVoOB62iAGaGdJo[18] + this.type + tgVoOB62iAGaGdJo[18] + this.getEndpoint() + tgVoOB62iAGaGdJo[17];
   }

   private static String normaliseAddress(String var0) {
      String var1 = var0 == null ? "" : var0.strip();
      if (DOTTED_NUMERIC.matcher(var1).matches()) {
         return normaliseIpv4(var1);
      } else if (isHostName(var1)) {
         return var1.toLowerCase(Locale.ROOT);
      } else {
         throw new IllegalArgumentException(tgVoOB62iAGaGdJo[6] + var1);
      }
   }

   private static String normaliseIpv4(String var0) {
      String[] var1 = var0.split(tgVoOB62iAGaGdJo[3], -1);
      if (var1.length != 4) {
         throw new IllegalArgumentException(tgVoOB62iAGaGdJo[7] + var0);
      }

      StringBuilder var2 = new StringBuilder(15);

      for (int var3 = 0; var3 < 4; var3++) {
         String var4 = var1[var3];
         if (var4.isEmpty() || var4.length() > 3) {
            throw new IllegalArgumentException(tgVoOB62iAGaGdJo[7] + var0);
         }

         int var5 = Integer.parseInt(var4);
         if (var5 > 255) {
            throw new IllegalArgumentException(tgVoOB62iAGaGdJo[7] + var0);
         }

         if (var3 > 0) {
            var2.append('.');
         }

         var2.append(var5);
      }

      return var2.toString();
   }

   private static boolean isHostName(String var0) {
      if (!var0.isEmpty() && var0.length() <= 253) {
         for (String var4 : var0.split(tgVoOB62iAGaGdJo[3], -1)) {
            if (!HOST_LABEL.matcher(var4).matches()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private static String checkName(String var0, String var1) {
      String var2 = var0 == null ? "" : var0.strip();
      if (var2.isEmpty()) {
         return var1;
      } else if (var2.length() > 64) {
         throw new IllegalArgumentException(tgVoOB62iAGaGdJo[1]);
      } else if (hasControl(var2)) {
         throw new IllegalArgumentException(tgVoOB62iAGaGdJo[2]);
      } else {
         return var2;
      }
   }

   private static String checkCredential(String var0, String var1) {
      String var2 = var1 == null ? "" : var1;
      if (var2.length() > 255) {
         throw new IllegalArgumentException(var0 + tgVoOB62iAGaGdJo[9] + 255 + tgVoOB62iAGaGdJo[10]);
      } else if (!var2.chars().allMatch(var0x -> var0x >= 32 && var0x <= 126)) {
         throw new IllegalArgumentException(var0 + tgVoOB62iAGaGdJo[8]);
      } else {
         return var2;
      }
   }

   private static boolean hasControl(String var0) {
      return var0.chars().anyMatch(Character::isISOControl);
   }

   static {
      LglBXU9lRZYLcehQ();
   }

   @GeneratedMethod
   private static String _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(char[] var0, long var1, int var3) {
      int var4 = 1879689670 ^ var3;

      for (int var5 = 0; var5 < var0.length; var5++) {
         int var7 = var4 ^ (int)var1 ^ ~var5;
         int var8 = var7 ^ var3 - var5 * var0.length;
         var4 = -var8 * var3 | var5;
         var0[var5] = (char)(var0[var5] ^ var4);
         int var6 = var5 & 0xFF;
         var3 = var3 << var6 | var3 >>> -var6;
         var1 ^= var6;
      }

      return new String(var0);
   }

   @GeneratedMethod
   private static void LglBXU9lRZYLcehQ() {
      tgVoOB62iAGaGdJo[0] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'も'}, 11462L, 1070307512);
      tgVoOB62iAGaGdJo[1] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '\ued3b',
            '\u19dc',
            '擏',
            '䡦',
            '茴',
            'פּ',
            '鱽',
            'ԧ',
            '躃',
            '䣰',
            '茐',
            '௨',
            '\ue079',
            '懶',
            '傎',
            'ⓛ',
            '⊗',
            '湖',
            '䚼',
            '\u18f7',
            '㓊',
            '謫',
            '춶',
            '䞼',
            '듰',
            '莚',
            '䍬',
            '▚',
            '렼',
            '㚋',
            '깛',
            '\uebcd',
            '꾌'
         },
         49448L,
         421889531
      );
      tgVoOB62iAGaGdJo[2] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '恷',
            'ᥠ',
            '克',
            '壮',
            '昷',
            '糼',
            '툉',
            '菑',
            '夏',
            '羘',
            '拇',
            'ӵ',
            '冟',
            '퀍',
            '撝',
            '挠',
            'ऺ',
            '䓥',
            '楄',
            '䐼',
            '\ue4d8',
            'ힽ',
            '犵',
            '鬷',
            '膹',
            '쇋',
            'ᓻ',
            '솜',
            'ڨ',
            '\udb18',
            '阬',
            '푬'
         },
         13468L,
         514657947
      );
      tgVoOB62iAGaGdJo[3] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'㟊', '㪵'}, 63215L, -1913489953);
      tgVoOB62iAGaGdJo[4] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '肧',
            '晨',
            '֮',
            '\uf591',
            '籅',
            '㉚',
            '盵',
            '彯',
            '쭓',
            'ፐ',
            '婢',
            '\udc07',
            '㝁',
            'ᢷ',
            '\ue6d4',
            '\ud9ee',
            '왗',
            '썫',
            'ꚺ',
            '鸾',
            '瞦',
            '∅',
            '裚',
            '敎',
            '晴',
            'ﬂ',
            '脁',
            '㣋',
            '划',
            '୫',
            '\ue04e',
            '젂',
            '핳',
            '꧲',
            'ꄒ',
            '땹',
            '㧇',
            '䖈',
            '瓅',
            '顗',
            '\uf305',
            '鴒',
            '轶',
            'ゆ',
            '\ue681'
         },
         80759L,
         -2088782162
      );
      tgVoOB62iAGaGdJo[5] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'﵇', '\uf33f', '킣', 'Ꭲ', '뤚', '䱢', 'ꖤ'}, 36501L, 343309995);
      tgVoOB62iAGaGdJo[6] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '垾',
            '摌',
            '\ue0b3',
            '앛',
            '벽',
            '\ue189',
            '畏',
            '狶',
            '㵘',
            '눻',
            '\uf36f',
            '∻',
            '굯',
            'ڻ',
            '\ue96a',
            '\ued3d',
            '夵',
            '惠',
            'ᔡ',
            '旳',
            'ᑻ',
            'ᶭ',
            '\ufb3f',
            '繿',
            '᜵',
            'ꏮ',
            'ॊ',
            '띟',
            '爲',
            '㰼',
            '⍲',
            '頺',
            'Ϙ',
            'ﻕ'
         },
         74273L,
         -759451646
      );
      tgVoOB62iAGaGdJo[7] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{'䯺', 'ⓡ', '盠', '勲', '\uf499', '虌', '岲', '퉯', '䲡', '\uf3dd', '\udbd8', 'ѿ', '賍', '팬', '䐺', '䓋', '癪', '톰', '畭', '顤', '\uf0e7', '숷'},
         94394L,
         2146215503
      );
      tgVoOB62iAGaGdJo[8] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '덖', '庼', '俻', '跀', '瀉', 'ₕ', '杴', '麲', '\ue4d8', '\uec79', '뻸', 'ᯖ', '\ufff2', '녋', '⒏', '䵭', '鲽', 'ⴸ', '\ue9de', '\ue972', '㵮', '줜', '㻷', '㿾'
         },
         30318L,
         67631494
      );
      tgVoOB62iAGaGdJo[9] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{'䨀', '䈌', '엔', '߿', '࿀', '秈', '앁', '䨐', '爭', '۹', '纋', '碯', '䕶', '\u169e', '힀', '㲟'}, 86817L, -512082412
      );
      tgVoOB62iAGaGdJo[10] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{'愜', '\uea96', '䁲', 'ꉖ', 'ܾ', '挬', '亅', '롛', '䋝', '掹', '豽'}, 36898L, -784672628
      );
      tgVoOB62iAGaGdJo[11] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'喳', '鶪', '쵋', 'ב', '䊺', '甜', '扫', '퍚'}, 93586L, -895216466);
      tgVoOB62iAGaGdJo[12] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'晰', '〚', '鍙', '晨', '졳', '\uf1c0', '봽', '莳'}, 37177L, 828868822);
      tgVoOB62iAGaGdJo[13] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'驎', '豰', '訆', '봊'}, 17774L, 1229316778);
      tgVoOB62iAGaGdJo[14] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{'鯐', '䨀', '貽', '䃄', '⌏', '햹', '㶖', 'ǧ', '\u209d', '䭺', 'ʮ', '簡', '縐', 'ㅝ', '逞', '굮', '㭠', '\udaca', '혩', '\ueed4', '䰆', '맻'},
         45708L,
         1219708329
      );
      tgVoOB62iAGaGdJo[15] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{
            '逓',
            '턿',
            '०',
            '☂',
            '뽼',
            '\ufdce',
            '俩',
            '煸',
            '긭',
            '䠍',
            '흪',
            '솕',
            '먉',
            '\ude7a',
            '\ue99a',
            '僬',
            '东',
            '瞞',
            '䴞',
            '\uefee',
            '\ua7e4',
            '⣘',
            'ꇬ',
            'ዑ',
            '쓾',
            '롔',
            '젛'
         },
         26672L,
         400275102
      );
      tgVoOB62iAGaGdJo[16] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(
         new char[]{'\ue209', '錈', '䦜', '訟', '끬', '틠', '憻', '➬', '能', '⠯', '\ued1c', '梎', '웽', '\ue3fe', '孎', '쮫', '㯖', '嘑', 'Ἤ', 'ﮮ', '팉', 'ྤ', '廃', '硅', '劘'},
         49350L,
         -766664327
      );
      tgVoOB62iAGaGdJo[17] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'\uf1ac'}, 91766L, -566282687);
      tgVoOB62iAGaGdJo[18] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'\ue88a'}, 2827L, -510821661);
      tgVoOB62iAGaGdJo[19] = _n06mimdjQjIiNyM/* $VF was: 1n06mimdjQjIiNyM */(new char[]{'䉨', '狣', '乍', '挗', '揭', 'Ṇ'}, 64182L, -516925000);
   }

   public enum Status {
      UNCHECKED,
      CHECKING,
      DEAD,
      ALIVE;

}
}
