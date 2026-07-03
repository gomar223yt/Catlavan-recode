package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.function.Predicate;

public class ж衣 implements Predicate {
   public static void register(CommandDispatcher var0) {
      LiteralArgumentBuilder var1 = (LiteralArgumentBuilder)Ез.literal("gamerule").requires(var0x -> var0x.hasPermissionLevel(2));
      вЯ.visitAll(new ЛМ(var1));
      var0.register(var1);
   }

   private static int func_223485_b(CommandContext var0, хм var1) {
      Эп var2 = (Эп)var0.getSource();
      яЫ var3 = var2.getServer().getGameRules().get(var1);
      var3.updateValue(var0, "value");
      var2.sendFeedback(new йа("commands.gamerule.set", var1.getName(), var3.toString()), true);
      return var3.intValue();
   }

   private static int func_223486_b(Эп var0, хм var1) {
      яЫ var2 = var0.getServer().getGameRules().get(var1);
      var0.sendFeedback(new йа("commands.gamerule.query", var1.getName(), var2.toString()), false);
      return var2.intValue();
   }
}
