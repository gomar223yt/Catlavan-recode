package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.concurrent.CompletableFuture;

public class лД implements ArgumentType {
   static Collection EXAMPLES;
   SimpleCommandExceptionType INCOMPLETE_EXCEPTION;

   public static 6с fromBlockPos(CommandContext var0, String var1) {
      цМ var2 = ((и2)var0.getArgument(var1, и2.class)).getBlockPos((Эп)var0.getSource());
      return new 6с(var2.getX(), var2.getZ());
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      if (!(var1.getSource() instanceof Фя)) {
         return Suggestions.empty();
      } else {
         String var3 = var2.getRemaining();
         Object var4;
         if (!var3.isEmpty() && var3.charAt(0) == '^') {
            var4 = Collections.singleton(пН.DEFAULT_LOCAL);
         } else {
            var4 = ((Фя)var1.getSource()).func_217294_q();
         }

         return Фя.func_211269_a(var3, (Collection)var4, var2, Ез.predicate(this::parse));
      }
   }

   public static лД columnPos() {
      return new лД();
   }

   public и2 parse(StringReader var1) {
      int var2 = var1.getCursor();
      if (!var1.canRead()) {
         throw INCOMPLETE_EXCEPTION.createWithContext(var1);
      } else {
         ЕО var3 = ЕО.parseInt(var1);
         if (var1.canRead() && var1.peek() == ' ') {
            var1.skip();
            ЕО var4 = ЕО.parseInt(var1);
            return new 西А(var3, new ЕО(true, 0.0), var4);
         } else {
            var1.setCursor(var2);
            throw INCOMPLETE_EXCEPTION.createWithContext(var1);
         }
      }
   }

   public static void Эц() {
      EXAMPLES = Arrays.asList("0 0", "~ ~", "~1 ~-2", "^ ^", "^-1 ^0");
      INCOMPLETE_EXCEPTION = new SimpleCommandExceptionType(new йа("argument.pos2d.incomplete"));
   }
}
