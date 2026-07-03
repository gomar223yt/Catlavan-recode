package sg;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

public class р必 implements Command {
   private static щЖ func_244711_a(CommandContext var0, String var1) {
      return new йа("chat.type.emote", ((Эп)var0.getSource()).getDisplayName(), var1);
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)Ез.literal("me")
            .then(
               Ез.argument("action", StringArgumentType.greedyString())
                  .executes(
                     var0x -> {
                        String var1 = StringArgumentType.getString(var0x, "action");
                        ЪЮ var2 = ((Эп)var0x.getSource()).getEntity();
                        ОЮ var3 = ((Эп)var0x.getSource()).getServer();
                        if (var2 != null) {
                           if (var2 instanceof ГЕ) {
                              мХ var4 = ((ГЕ)var2).func_244529_Q();
                              if (var4 != null) {
                                 var4.func_244432_a(var1)
                                    .thenAcceptAsync(
                                       var3x -> var3x.ifPresent(
                                             var3xx -> var3.getPlayerList().func_232641_a_(func_244711_a(var0x, var3xx), ОО.CHAT, var2.getUniqueID())
                                          ),
                                       var3
                                    );
                                 return 1;
                              }
                           }

                           var3.getPlayerList().func_232641_a_(func_244711_a(var0x, var1), ОО.CHAT, var2.getUniqueID());
                        } else {
                           var3.getPlayerList().func_232641_a_(func_244711_a(var0x, var1), ОО.SYSTEM, 诶У.DUMMY_UUID);
                        }

                        return 1;
                     }
                  )
            )
      );
   }
}
