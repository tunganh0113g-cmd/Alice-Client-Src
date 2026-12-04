package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.bridge.BuildRepairBridge;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.command.Commands;
import java.util.Iterator;
import java.util.Objects;
import java.util.stream.Collectors;

public final class gw extends Command {
   private static final String a;
   private final Commands b;
public gw(Commands var1) {
      super("help", "Lists the commands, or shows what one command does and how to use it.");
      this.b = Objects.requireNonNull(var1, "commands");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)var1.executes(var1x -> {
         this.a();
         return 1;
      })).then(argument("command", StringArgumentType.word()).executes(var1x -> {
         this.b((String)var1x.getArgument("command", String.class));
         return 1;
      }));
   }

   private void a() {
      String var1 = this.b.getPrefix();
      String var10001 = "--- Commands (%d) ---";
      Object[] var10002 = new Object[1];
      var10002[0] = this.b.getAll().size();
      this.info(var10001, var10002);
      var10001 = "%s";
      var10002 = new Object[1];
      var10002[0] = this.b.getAll().stream().map(var1x -> var1 + var1x.getName()).collect(Collectors.joining(", "));
      this.info(var10001, var10002);
   }

   private void b(String var1) throws CommandSyntaxException {
      int var6 = -1952205633;
      var6 = cT.e(var6, 1432597653);
      Command var2;
      String var3;
      switch (var6) {
         case 1488724212:
            G.q(16, -8);
            H.j();
            return;
         case 1488724213:
         default:
            var2 = this.b.get(var1);
            if (var2 == null) {
               var6 = -745734299 / 4
                  + (-1924197816)
                  - -462730326
                  + (-234457570);
            } else {
               var6 = 866784632;
               var6 = cT.a(var6, -1897009696);
            }

            switch (var6) {
               case -1882358635:
                  BuildRepairBridge.clientHookInstallecase -1882358633:
                  var3 = this.b.getPrefix();
                  String var10001 = "%s%s: %s";
                  Object[] var10002 = new Object[3];
                  var10002[0] = var3;
                  var10002[1] = var2.getName();
                  var10002[2] = var2.getDescription();
                  this.info(var10001, var10002);
                  if (!var2.getAliases().isEmpty()) {
                     var6 = 131554290;
                     var6 = cT.b(var6, 659408099);
                  } else {
                     var6 = Math.max(
                           Math.max(-1790046739 - (-1293796101), 749010967),
                           1376591865
                        )
                        + (875665310);
                  }
                  break;
               case -1882358634:
               default:
                  throw er.a("No command named " + var1 + ".");
            }
      }

      while (true) {
         switch (var6) {
            case -2042710122:
            default:
               String var16 = "Aliases: %s";
               Object[] var18 = new Object[1];
               var18[0] = String.join(", ", var2.getAliases());
               this.info(var16, var18);
               var6 = Math.max(
                     Math.max(-1790046739 - (-1293796101), 749010967), 1376591865
                  )
                  + (875665310);
               break;
            case -2042710121:
               this.info("Usage:");
               Iterator var4 = this.b.usage(var2).iterator();
               var6 = -1261476312;
               var6 = cT.c(var6, -231041735);

               while (true) {
                  switch (var6) {
                     case -1861097332:
                        return;
                     case -1861097331:
                     default:
                        if (var4.hasNext()) {
                           var6 = (
                                 1060756464 / 15 + -577548842
                                    ^ 674360013
                                    ^ -1188484239
                              )
                              - -541018827;
                        } else {
                           var6 = 784500997;
                           var6 = cT.d(var6, 2008012031);
                        }
                        break;
                     case -1861097330:
                        String var5 = (String)var4.next();
                        String var15 = "%s%s";
                        Object[] var17 = new Object[2];
                        var17[0] = var3;
                        var17[1] = var5;
                        this.info(var15, var17);
                        var6 = -1261476312 * (1709076619) + 1226043605;
                        break;
                     case -1861097329:
                        sk.a();
                        pc.j(
                           Double.longBitsToDouble(Long.parseUnsignedLong("an9lvbc60kgel", 32) ^ 1465569126520603093L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("3rjiuf2gc1ldr", 32) ^ -9066205127664151109L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("15qpmpnmnqsbb", 32) ^ -3256323747484962453L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("dl94030id67d1", 32) ^ -1921770299794973279L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("4bm5m7omfavoa", 32) ^ 8806989449481518858L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("nlcqdni7khi9", 32) ^ 5458814020125083209L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("827l52jpbkv80", 32) ^ -4524247266256847616L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("f537js8dqn943", 32) ^ 3649309750529336451L),
                           Double.longBitsToDouble(Long.parseUnsignedLong("2l5au3vsjgno1", 32) ^ -1538720206258938111L)
                        );
                        return;
                  }
               }
            case -2042710120:
               ob.b(
                  2,
                  -5,
                  -1,
                  10,
                  5
               );
               ki.c(Float.intBitsToFloat(1092616192), Float.intBitsToFloat(0));
               return;
         }
      }
   }

   static {
      String[] var10000 = new String[1];
      _u("؇Ҕܥҗޥ١ݽר", var10000, 0, 1, 1839500373);
      _s = var10000;
      a = _s[0];
}

}
