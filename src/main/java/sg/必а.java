package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.function.Predicate;

public class 必а implements Predicate {
   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("setworldspawn").requires(var0x -> var0x.hasPermissionLevel(2)))
               .executes(var0x -> setSpawn((Эп)var0x.getSource(), new цМ(((Эп)var0x.getSource()).getPos()), 0.0F)))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("pos", ам.blockPos())
                     .executes(var0x -> setSpawn((Эп)var0x.getSource(), ам.getBlockPos(var0x, "pos"), 0.0F)))
                  .then(
                     Ез.argument("angle", ыХ.func_242991_a())
                        .executes(var0x -> setSpawn((Эп)var0x.getSource(), ам.getBlockPos(var0x, "pos"), ыХ.func_242992_a(var0x, "angle")))
                  )
            )
      );
   }

   private static int setSpawn(Эп var0, цМ var1, float var2) {
      var0.getWorld().func_241124_a__(var1, var2);
      var0.sendFeedback(new йа("commands.setworldspawn.success", var1.getX(), var1.getY(), var1.getZ(), var2), true);
      return 1;
   }
}
