package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class 6У implements ArgumentType {
   static Collection EXAMPLES;

   public static void МО() {
      EXAMPLES = Arrays.asList("stick", "minecraft:stick", "stick{foo=bar}");
   }

   public static йП getItem(CommandContext var0, String var1) {
      return (йП)var0.getArgument(var1, йП.class);
   }

   public static 6У item() {
      return new 6У();
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getInput());
      var3.setCursor(var2.getStart());
      МO var4 = new МO(var3, false);
      var4.parse();
      return var4.fillSuggestions(var2, П_.getCollection());
   }

   public йП parse(StringReader var1) {
      МO var2 = new МO(var1, false).parse();
      return new йП(var2.getItem(), var2.getNbt());
   }
}
