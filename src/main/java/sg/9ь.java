package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;

public class 9ь implements Predicate {
   private static int setSpawnPoint(Эп var0, Collection var1, цМ var2, float var3) {
      мд var4 = var0.getWorld().getDimensionKey();

      for (ГЕ var6 : var1) {
         var6.func_242111_a(var4, var2, var3, true, false);
      }

      String var7 = var4.getLocation().toString();
      if (var1.size() == 1) {
         var0.sendFeedback(
            new йа("commands.spawnpoint.success.single", var2.getX(), var2.getY(), var2.getZ(), var3, var7, ((ГЕ)var1.iterator().next()).getDisplayName()),
            true
         );
      } else {
         var0.sendFeedback(new йа("commands.spawnpoint.success.multiple", var2.getX(), var2.getY(), var2.getZ(), var3, var7, var1.size()), true);
      }

      return var1.size();
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("spawnpoint").requires(var0x -> var0x.hasPermissionLevel(2)))
               .executes(
                  var0x -> setSpawnPoint(
                        (Эп)var0x.getSource(), Collections.singleton(((Эп)var0x.getSource()).asPlayer()), new цМ(((Эп)var0x.getSource()).getPos()), 0.0F
                     )
               ))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                     .executes(var0x -> setSpawnPoint((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), new цМ(((Эп)var0x.getSource()).getPos()), 0.0F)))
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("pos", ам.blockPos())
                           .executes(var0x -> setSpawnPoint((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), ам.getBlockPos(var0x, "pos"), 0.0F)))
                        .then(
                           Ез.argument("angle", ыХ.func_242991_a())
                              .executes(
                                 var0x -> setSpawnPoint(
                                       (Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), ам.getBlockPos(var0x, "pos"), ыХ.func_242992_a(var0x, "angle")
                                    )
                              )
                        )
                  )
            )
      );
   }
}
