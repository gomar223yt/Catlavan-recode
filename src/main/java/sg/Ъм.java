package sg;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.List;
import java.util.function.Function;

public class Ъм implements Command {
   private static int listNames(Эп var0) {
      return listPlayers(var0, М3::getDisplayName);
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("list").executes(var0x -> listNames((Эп)var0x.getSource())))
            .then(Ез.literal("uuids").executes(var0x -> listUUIDs((Эп)var0x.getSource())))
      );
   }

   private static int listUUIDs(Эп var0) {
      return listPlayers(var0, var0x -> new йа("commands.list.nameAndId", var0x.getName(), var0x.getGameProfile().getId()));
   }

   private static int listPlayers(Эп var0, Function var1) {
      l3 var2 = var0.getServer().getPlayerList();
      List var3 = var2.getPlayers();
      рЗ var4 = ЯЦ.func_240649_b_(var3, var1);
      var0.sendFeedback(new йа("commands.list.players", var3.size(), var2.getMaxPlayers(), var4), false);
      return var3.size();
   }
}
