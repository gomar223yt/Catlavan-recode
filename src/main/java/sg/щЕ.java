package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class щЕ implements ArgumentType {
   Collection EXAMPLES;

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getInput());
      var3.setCursor(var2.getStart());
      Фг var4 = new Фг(var3, false);
      var4.parse(true);
      return var4.getSuggestions(var2, Еи.getCollection());
   }

   public static void бз() {
      EXAMPLES = Arrays.asList("stone", "minecraft:stone", "stone[foo=bar]", "foo{bar=baz}");
   }

   public Iи parse(StringReader var1) {
      Фг var2 = new Фг(var1, false).parse(true);
      return new Iи(var2.getState(), var2.getProperties().keySet(), var2.getNbt());
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static Iи getBlockState(CommandContext var0, String var1) {
      return (Iи)var0.getArgument(var1, Iи.class);
   }

   public static щЕ blockState() {
      return new щЕ();
   }
}
