package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import java.util.Collection;
import java.util.function.Predicate;

public class Н1 implements Predicate {
   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("kick").requires(var0x -> var0x.hasPermissionLevel(3)))
            .then(
               ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.players())
                     .executes(var0x -> kickPlayers((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), new йа("multiplayer.disconnect.kicked"))))
                  .then(
                     Ез.argument("reason", 衣Ъ.message())
                        .executes(var0x -> kickPlayers((Эп)var0x.getSource(), 弟O.getPlayers(var0x, "targets"), 衣Ъ.getMessage(var0x, "reason")))
                  )
            )
      );
   }

   private static int kickPlayers(Эп var0, Collection var1, щЖ var2) {
      for (ГЕ var4 : var1) {
         var4.connection.disconnect(var2);
         var0.sendFeedback(new йа("commands.kick.success", var4.getDisplayName(), var2), true);
      }

      return var1.size();
   }
}
