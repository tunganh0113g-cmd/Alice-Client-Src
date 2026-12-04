package com.nnpg.aliceclient.access.b;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.nnpg.aliceclient.core.command.Command;
import com.nnpg.aliceclient.core.friend.Friend;
import com.nnpg.aliceclient.core.friend.Friends;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class am extends Command {
   private final Friends a;
   private final Supplier<? extends Collection<jd>> b;
public am(Friends var1, Supplier<? extends Collection<jd>> var2) {
      super("friends", "Lists your friends, or adds an online player or removes a friend.");
      this.a = Objects.requireNonNull(var1, "friends");
      this.b = Objects.requireNonNull(var2, "online");
   }

   @Override
   public void build(LiteralArgumentBuilder<gV> var1) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.executes(var1x -> this.a()))
               .then(literal("list").executes(var1x -> this.a())))
            .then(literal("add").then(argument("player", new fi(this.b)).executes(var1x -> this.b(fi.a(var1x))))))
         .then(literal("remove").then(argument("friend", new sx(this.a)).executes(var1x -> this.c(sx.a(var1x)))));
   }

   private int a() {
      int var2 = -1485205694;
      var2 = je.c(var2, 2229279);
      List var1;
      switch (var2) {
         case -706173063:
         default:
            var1 = this.a.getAll();
            String var10001 = "--- Friends (%d) ---";
            Object[] var10002 = new Object[1];
            var10002[0] = var1.sizthis.info(var10001, var10002);
            if (!var1.isEmpty()) {
               var2 = 453212182;
               var2 = je.b(var2, -902647191);
            } else {
               var2 = 1151224229;
               var2 = je.a(var2, 903218018);
            }
            break;
         case -706173062:
            throw null;
      }

      while (true) {
         switch (var2) {
            case 2056767173:
               cF.s(
                  Double.longBitsToDouble(Long.parseUnsignedLong("b9f75nkcdbdi1", 32) ^ -811521232505293247L),
                  8,
                  Double.longBitsToDouble(Long.parseUnsignedLong("24futldlmho3i", 32) ^ 7069487768399306866L),
                  (boolean)((int)532489466L ^ true),
                  Double.longBitsToDouble(Long.parseUnsignedLong("dd859vp0skla3", 32) ^ -2981196043828701885L)
               );
               return fI.x(
                  Long.parseUnsignedLong("9peja72u6031q", 32) ^ -7153288266213487560L,
                  Long.parseUnsignedLong("62v0uve16gl2g", 32) ^ 7024523584364631122L,
                  Long.parseUnsignedLong("5t3ssj67ugeht", 32) ^ 6813836944593140284L
               );
            case 2056767174:
            default:
               String var7 = "%s";
               Object[] var8 = new Object[1];
               var8[0] = var1.stream().map(Friend::getName).collect(Collectors.joining(", "));
               this.info(var7, var8);
               var2 = Math.max(
                        Math.max(1151224229 / (7), 1870092809), 519987621
                     )
                     / 10
                  + 1869757895;
               break;
            case 2056767175:
               return 1;
         }
      }
   }

   private int b(jd var1) throws CommandSyntaxException {
      int var2 = 755102047 * (747171313) ^ -1580595685;

      while (true) {
         switch (var2) {
            case 403385200:
               throw null;
            case 403385201:
               throw er.a(var1.a() + " is already a friend.");
            case 403385202:
               throw er.a("Could not add " + var1.a() + ": another friend has that name.");
            case 403385203:
               String var10001 = "Added %s to friends.";
               Object[] var10002 = new Object[1];
               var10002[0] = var1.a();
               this.info(var10001, var10002);
               return 1;
            case 403385204:
            default:
               if (this.a.isFriend(var1.a(), var1.b())) {
                  var2 = -213411728;
                  var2 = je.e(var2, 1334356205);
               } else {
                  var2 = 691743556;
                  var2 = je.d(var2, -415641305);
               }
               break;
            case 403385205:
               if (!this.a.add(new Friend(var1.a(), var1.b()))) {
                  var2 = -678379598;
                  var2 = je.g(var2, -332953929);
               } else {
                  var2 = -1775591508;
                  var2 = je.f(var2, -1928990204);
               }
         }
      }
   }

   private int c(Friend var1) throws CommandSyntaxException {
      int var2 = (-2102067579) + (1291515765) + (-1438555196);

      while (true) {
         switch (var2) {
            case 2045860284:
               throw er.a("Could not remove " + var1.getName() + ".");
            case 2045860285:
               String var10001 = "Removed %s from friends.";
               Object[] var10002 = new Object[1];
               var10002[0] = var1.getNamthis.info(var10001, var10002);
               return 1;
            case 2045860286:
            default:
               if (!this.a.remove(var1)) {
                  var2 = 1619393491 + 426466793;
               } else {
                  var2 = -2072744521 * (491446349) ^ 1360689590;
               }
               break;
            case 2045860287:
               oy.f(
                  Double.longBitsToDouble(Long.parseUnsignedLong("3fos7qfei22na", 32) ^ 8638897854244522730L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("1641mvje74muh", 32) ^ -5989727044744619055L),
                  Float.intBitsToFloat(0),
                  (boolean)(1),
                  Double.longBitsToDouble(Long.parseUnsignedLong("8c2ujqs2lbc1n", 32) ^ 4178165999777198135L),
                  Double.longBitsToDouble(Long.parseUnsignedLong("e3clgboq1q5ba", 32) ^ -2431186930178910870L),
                  Float.intBitsToFloat(1065353216),
                  (boolean)(1)
               );
               return 1;
         }
      }
   }

}
