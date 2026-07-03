package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.function.Predicate;

public class 衣Е implements Predicate {
   private static int setGameType(Эп var0, ТШ var1) {
      int var2 = 0;
      ОЮ var3 = var0.getServer();
      var3.setGameType(var1);
      if (var3.getForceGamemode()) {
         for (ГЕ var5 : var3.getPlayerList().getPlayers()) {
            if (var5.interactionManager.getGameType() != var1) {
               var5.setGameType(var1);
               var2++;
            }
         }
      }

      var0.sendFeedback(new йа("commands.defaultgamemode.success", var1.getDisplayName()), true);
      return var2;
   }

   public static void register(CommandDispatcher var0) {
      LiteralArgumentBuilder var1 = (LiteralArgumentBuilder)Ез.literal("defaultgamemode").requires(var0x -> var0x.hasPermissionLevel(2));

      for (ТШ var5 : ТШ.values()) {
         if (var5 != ТШ.NOT_SET) {
            var1.then(Ез.literal(var5.getName()).executes(var1x -> setGameType((Эп)var1x.getSource(), var5)));
         }
      }

      var0.register(var1);
   }
}
