package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.function.Predicate;

public class 衣С implements Predicate {
   public static int addTime(Эп var0, int var1) {
      for (Oм var3 : var0.getServer().getWorlds()) {
         var3.func_241114_a_(var3.getDayTime() + (long)var1);
      }

      int var4 = getDayTime(var0.getWorld());
      var0.sendFeedback(new йа("commands.time.set", var4), true);
      return var4;
   }

   private static int sendQueryResults(Эп var0, int var1) {
      var0.sendFeedback(new йа("commands.time.query", var1), false);
      return var1;
   }

   public static int setTime(Эп var0, int var1) {
      for (Oм var3 : var0.getServer().getWorlds()) {
         var3.func_241114_a_((long)var1);
      }

      var0.sendFeedback(new йа("commands.time.set", var1), true);
      return getDayTime(var0.getWorld());
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("time")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("set")
                                    .then(Ез.literal("day").executes(var0x -> setTime((Эп)var0x.getSource(), 1000))))
                                 .then(Ез.literal("noon").executes(var0x -> setTime((Эп)var0x.getSource(), 6000))))
                              .then(Ез.literal("night").executes(var0x -> setTime((Эп)var0x.getSource(), 13000))))
                           .then(Ез.literal("midnight").executes(var0x -> setTime((Эп)var0x.getSource(), 18000))))
                        .then(
                           Ез.argument("time", оА.func_218091_a())
                              .executes(var0x -> setTime((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "time")))
                        )
                  ))
               .then(
                  Ез.literal("add")
                     .then(
                        Ез.argument("time", оА.func_218091_a())
                           .executes(var0x -> addTime((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "time")))
                     )
               ))
            .then(
               ((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("query")
                        .then(Ез.literal("daytime").executes(var0x -> sendQueryResults((Эп)var0x.getSource(), getDayTime(((Эп)var0x.getSource()).getWorld())))))
                     .then(
                        Ез.literal("gametime")
                           .executes(var0x -> sendQueryResults((Эп)var0x.getSource(), (int)(((Эп)var0x.getSource()).getWorld().getGameTime() % 2147483647L)))
                     ))
                  .then(
                     Ез.literal("day")
                        .executes(
                           var0x -> sendQueryResults((Эп)var0x.getSource(), (int)(((Эп)var0x.getSource()).getWorld().getDayTime() / 24000L % 2147483647L))
                        )
                  )
            )
      );
   }

   private static int getDayTime(Oм var0) {
      return (int)(var0.getDayTime() % 24000L);
   }
}
