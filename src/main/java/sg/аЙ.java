package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.function.Predicate;

public class аЙ implements Predicate {
   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("tellraw").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(Ез.argument("targets", 弟O.players()).then(Ез.argument("message", Яъ.component()).executes(var0x -> {
               int var1 = 0;

               for (ГЕ var3 : 弟O.getPlayers(var0x, "targets")) {
                  var3.sendMessage(ЯЦ.func_240645_a_((Эп)var0x.getSource(), Яъ.getComponent(var0x, "message"), var3, 0), 诶У.DUMMY_UUID);
                  var1++;
               }

               return var1;
            })))
      );
   }
}
