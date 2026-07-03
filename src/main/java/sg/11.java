package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.function.Predicate;

public class 11 implements Predicate {
   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("say").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(Ез.argument("message", 衣Ъ.message()).executes(var0x -> {
               щЖ var1 = 衣Ъ.getMessage(var0x, "message");
               йа var2 = new йа("chat.type.announcement", ((Эп)var0x.getSource()).getDisplayName(), var1);
               ЪЮ var3 = ((Эп)var0x.getSource()).getEntity();
               if (var3 != null) {
                  ((Эп)var0x.getSource()).getServer().getPlayerList().func_232641_a_(var2, ОО.CHAT, var3.getUniqueID());
               } else {
                  ((Эп)var0x.getSource()).getServer().getPlayerList().func_232641_a_(var2, ОО.SYSTEM, 诶У.DUMMY_UUID);
               }

               return 1;
            }))
      );
   }
}
