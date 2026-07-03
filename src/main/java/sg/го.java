package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class го implements ArgumentType {
   DynamicCommandExceptionType COLOR_INVALID;
   Collection EXAMPLES;

   public static го color() {
      return new го();
   }

   private го() {
   }

   public ж诶 parse(StringReader var1) {
      String var2 = var1.readUnquotedString();
      ж诶 var3 = ж诶.getValueByName(var2);
      if (var3 != null && !var3.isFancyStyling()) {
         return var3;
      } else {
         throw COLOR_INVALID.create(var2);
      }
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void _Ю() {
      EXAMPLES = Arrays.asList("red", "green");
      COLOR_INVALID = new DynamicCommandExceptionType(var0 -> new йа("argument.color.invalid", var0));
   }

   public static ж诶 getColor(CommandContext var0, String var1) {
      return (ж诶)var0.getArgument(var1, ж诶.class);
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggest(ж诶.getValidValues(true, false), var2);
   }
}
