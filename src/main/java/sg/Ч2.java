package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Collection;

public class Ч2 implements SuggestionProvider {
   static SuggestionProvider FUNCTION_SUGGESTER;

   public static void Ьш() {
      FUNCTION_SUGGESTER = (var0, var1) -> {
         эБ var2 = ((Эп)var0.getSource()).getServer().getFunctionManager();
         Фя.suggestIterable(var2.getFunctionTagIdentifiers(), var1, "#");
         return Фя.suggestIterable(var2.getFunctionIdentifiers(), var1);
      };
   }

   private static int executeFunctions(Эп var0, Collection var1) {
      int var2 = 0;

      for (тЖ var4 : var1) {
         var2 += var0.getServer().getFunctionManager().execute(var4, var0.withFeedbackDisabled().withMinPermissionLevel(2));
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.function.success.single", var2, ((тЖ)var1.iterator().next()).getId()), true);
      } else {
         var0.sendFeedback(new йа("commands.function.success.multiple", var2, var1.size()), true);
      }

      return var2;
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("function").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("name", 必_.function())
                  .suggests(FUNCTION_SUGGESTER)
                  .executes(var0x -> executeFunctions((Эп)var0x.getSource(), 必_.getFunctions(var0x, "name")))
            )
      );
   }
}
