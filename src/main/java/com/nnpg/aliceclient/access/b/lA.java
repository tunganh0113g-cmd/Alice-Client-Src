package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.LiteralMessage;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.nnpg.aliceclient.bridge.BuildInventoryBridge;
import com.nnpg.aliceclient.bridge.port18.CrystalSharedMath;
import com.nnpg.aliceclient.core.friend.Friends;
import com.nnpg.aliceclient.core.module.Module;
import com.nnpg.aliceclient.core.module.Modules;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;

public final class lA implements ArgumentType<Module> {
   public static final String a;
   private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType(var0 -> new LiteralMessage("No module named " + var0 + "."));
   private final Modules c;
public lA(Modules var1) {
      this.c = Objects.requireNonNull(var1, "modules");
   }

   public static Module a(CommandContext<?> var0) {
      return (Module)var0.getArgument("module", Module.class);
   }

   public Module b(StringReader var1) throws CommandSyntaxException {
      int var5 = (Math.max(-743576785, 944634160) ^ -1329404560) + -1319348117
         ^ -228875912;
      int var2;
      String var3;
      Module var4;
      switch (var5) {
         case -877603374:
            Friends.get();
         case -877603373:
         default:
            var2 = var1.getCursor();
            var3 = var1.readUnquotedString();
            var4 = this.c.get(var3);
            if (var4 == null) {
               var5 = -400818910;
               var5 = dC.b(var5, 1973557519);
            } else {
               var5 = (-1090261619)
                  - (2121419050)
                  - 1731456528
                  - -891729915
                  - (-653150580);
            }
      }

      while (true) {
         switch (var5) {
            case 896710592:
            default:
               var1.setCursor(var2);
               throw b.createWithContext(var1, var3);
            case 896710593:
               BuildInventoryBridge.rejectNativeTransfer();
               var5 = 950889013;
               var5 = dC.a(var5, 1919636839);
               break;
            case 896710594:
               return var4;
         }
      }
   }

   public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> var1, SuggestionsBuilder var2) {
      int var6 = (-425631146) + (-813222313) - -775673504;

      while (true) {
         switch (var6) {
            case -463179955:
            default:
               String var3 = var2.getRemainingLowerCase();
               Iterator var4 = this.c.getAll().iterator();
               var6 = Math.max(1009765721 * (620561897) / 4, -2007417118)
                  + (-1298011051);

               label34:
               while (true) {
                  Module var5;
                  switch (var6) {
                     case -1115663085:
                        var5 = (Module)var4.next();
                        if (var5.name.toLowerCase(Locale.ROOT).startsWith(var3)) {
                           var6 = 813110082;
                           var6 = dC.d(var6, -865418501);
                        } else {
                           var6 = -478548745;
                           var6 = dC.c(var6, -2096074563);
                        }
                        break;
                     case -1115663084:
                        return null;
                     case -1115663083:
                     default:
                        if (var4.hasNext()) {
                           var6 = Math.max(-1526195218, -1073208165) + (-42454920);
                        } else {
                           var6 = 1436938625 * (-1976967899)
                              + 1555802793
                              - (-2003701460)
                              + -1113765423
                              - -1368919331;
                        }
                        continue;
                     case -1115663082:
                        return var2.buildFuture();
                  }

                  while (true) {
                     switch (var6) {
                        case -1695528701:
                        default:
                           var2.suggest(var5.name);
                           var6 = -478548745 * -1388220631
                              - 473915701
                              + (-184273476)
                              + (1613653999);
                           break;
                        case -1695528700:
                           sZ.x();
                           CrystalSharedMath.steppedAngle(
                              Double.longBitsToDouble(Long.parseUnsignedLong("754oano96mjp3", 32) ^ -3647059461770883293L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("82ukuks47o6nk", 32) ^ -4716783219478095116L),
                              Double.longBitsToDouble(Long.parseUnsignedLong("epha6dollkgs1", 32) ^ -6008850363831401599L)
                           );
                           return null;
                        case -1695528699:
                           var6 = Math.max(
                                 1009765721 * (620561897) / 4,
                                 -2007417118
                              )
                              + (-1298011051);
                           continue label34;
                     }
                  }
               }
            case -463179954:
               bi.o(-1);
               iC.r(100, -2, 10, 1);
               var6 = (-41075218) / (3) + (254915180) ^ -2079179290;
         }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("ԩԽӑֵܩׂҸ", var10000, 0, 1, -1796095335);
      _s = var10000;
      a = _s[0];
}

}
