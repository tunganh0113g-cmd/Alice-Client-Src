package com.nnpg.aliceclient;

import com.nnpg.aliceclient.access.b.an;
import com.nnpg.aliceclient.access.b.cU;
import com.nnpg.aliceclient.access.b.cv;
import com.nnpg.aliceclient.access.b.ep;
import com.nnpg.aliceclient.access.b.gF;
import com.nnpg.aliceclient.access.b.gf;
import com.nnpg.aliceclient.access.b.hQ;
import com.nnpg.aliceclient.access.b.he;
import com.nnpg.aliceclient.access.b.iR;
import com.nnpg.aliceclient.access.b.it;
import com.nnpg.aliceclient.access.b.kQ;
import com.nnpg.aliceclient.access.b.lH;
import com.nnpg.aliceclient.access.b.le;
import com.nnpg.aliceclient.access.b.na;
import com.nnpg.aliceclient.access.b.oq;
import com.nnpg.aliceclient.access.b.pt;
import com.nnpg.aliceclient.access.b.qV;
import com.nnpg.aliceclient.access.b.rK;
import com.nnpg.aliceclient.access.b.ro;
import com.nnpg.aliceclient.access.b.sm;
import com.nnpg.aliceclient.access.b.sp;
import com.nnpg.aliceclient.access.b.tp;
import com.nnpg.aliceclient.access.b.tr;
import com.nnpg.aliceclient.access.b.vU;
import com.nnpg.aliceclient.core.command.Commands;
import com.nnpg.aliceclient.core.config.ConfigStore;
import com.nnpg.aliceclient.core.event.EventBus;
import com.nnpg.aliceclient.core.event.GameSession;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.Modules;
import com.nnpg.aliceclient.gui.ClickGuiKey;
import com.nnpg.aliceclient.gui.GuiSettings;
import com.nnpg.aliceclient.hud.BossBars;
import com.nnpg.aliceclient.hud.Hud;
import com.nnpg.aliceclient.modules.GrimCombatCoordinator;
import com.nnpg.aliceclient.utils.Rotations;
import com.nnpg.aliceclient.utils.TickRate;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class AliceClient implements ClientModInitializer {
   public static final String MOD_ID = "aliceclient";
   public static final Logger LOG = LoggerFactory.getLogger("ALICE Client");
   public static final EventBus EVENT_BUS = new EventBus();
   public static final GameSession GAME_SESSION = new GameSession(EVENT_BUS);
   public static final ConfigStore CONFIG = new ConfigStore(FabricLoader.getInstance().getGameDir().resolve("alice-client"));
public void onInitializeClient() {
      LOG.info("ALICE Client initialising");
      if (cU.c()) {
         tr.c();
      } else {
         tr.a();
      }

      hQ.a();
      EVENT_BUS.subscribe(qV.INSTANCE);
      EVENT_BUS.subscribe(new ClickGuiKey());
      EVENT_BUS.subscribe(new tp());
      EVENT_BUS.subscribe(new iR());
      EVENT_BUS.subscribe(new pt());
      EVENT_BUS.subscribe(new sm());
      it.a();
      EVENT_BUS.subscribe(TickRate.INSTANCE);
      EVENT_BUS.subscribe(Rotations.INSTANCE);
      Commands.get();
      GrimCombatCoordinator.install();
      EVENT_BUS.subscribe(an.a());
      EVENT_BUS.subscribe(rK.a());
      EVENT_BUS.subscribe(Hud.INSTANCE);
      EVENT_BUS.subscribe(BossBars.INSTANCE);
      lH.a(Modules.get());
      AliceCategories.pp$ff2fbf99$registerAll(Modules.get());
      he.b();
      na.a(Modules.get());
      ro.a(Modules.get());
      ep var1 = new ep(Modules.get());
      Modules.get().setStore(var1);
      CONFIG.register(var1);
      CONFIG.register(new le(Friends.get()));
      CONFIG.register(GuiSettings.get());
      CONFIG.register(kQ.a());
      CONFIG.register(new gF(cv.a()));
      CONFIG.register(new vU(sp.a()));
      CONFIG.register(new gf(an.a()));
      CONFIG.register(new oq(rK.a()));
      CONFIG.loadAll();
      ro.c(Modules.get());
      EVENT_BUS.subscribe(CONFIG);
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var0 -> CONFIG.saveChanged());
      LOG.info("ALICE Client ready: {} categories, {} modules, {} friends", new Object[]{Modules.get().getCategories().size(), Modules.get().getCount(), Friends.get().count()});
   }

}
