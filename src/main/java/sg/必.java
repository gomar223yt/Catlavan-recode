package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Collection;
import java.util.function.Predicate;

public class 必 implements Predicate {
   private static int killEntities(Эп var0, Collection var1) {
      for (ЪЮ var3 : var1) {
         var3.onKillCommand();
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.kill.success.single", ((ЪЮ)var1.iterator().next()).getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.kill.success.multiple", var1.size()), true);
      }

      return var1.size();
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("kill").requires(var0x -> var0x.hasPermissionLevel(2)))
               .executes(var0x -> killEntities((Эп)var0x.getSource(), ImmutableList.of(((Эп)var0x.getSource()).assertIsEntity()))))
            .then(Ез.argument("targets", 弟O.entities()).executes(var0x -> killEntities((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"))))
      );
   }
}
