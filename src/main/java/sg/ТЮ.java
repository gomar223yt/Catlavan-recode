package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Predicate;

public class ТЮ implements Predicate {
   public static void register(CommandDispatcher var0) {
      LiteralArgumentBuilder var1 = (LiteralArgumentBuilder)Ез.literal("gamemode").requires(var0x -> var0x.hasPermissionLevel(2));

      for (ТШ var5 : ТШ.values()) {
         if (var5 != ТШ.NOT_SET) {
            var1.then(
               ((LiteralArgumentBuilder)Ез.literal(var5.getName())
                     .executes(var1x -> setGameMode(var1x, Collections.singleton(((Эп)var1x.getSource()).asPlayer()), var5)))
                  .then(Ез.argument("target", 弟O.players()).executes(var1x -> setGameMode(var1x, 弟O.getPlayers(var1x, "target"), var5)))
            );
         }
      }

      var0.register(var1);
   }

   private static void sendGameModeFeedback(Эп var0, ГЕ var1, ТШ var2) {
      йа var3 = new йа("gameMode." + var2.getName());
      if (var0.getEntity() == var1) {
         var0.sendFeedback(new йа("commands.gamemode.success.self", var3), true);
      } else {
         if (var0.getWorld().getGameRules().getBoolean(вЯ.SEND_COMMAND_FEEDBACK)) {
            var1.sendMessage(new йа("gameMode.changed", var3), 诶У.DUMMY_UUID);
         }

         var0.sendFeedback(new йа("commands.gamemode.success.other", var1.getDisplayName(), var3), true);
      }
   }

   private static int setGameMode(CommandContext var0, Collection var1, ТШ var2) {
      int var3 = 0;

      for (ГЕ var5 : var1) {
         if (var5.interactionManager.getGameType() != var2) {
            var5.setGameType(var2);
            sendGameModeFeedback((Эп)var0.getSource(), var5, var2);
            var3++;
         }
      }

      return var3;
   }
}
