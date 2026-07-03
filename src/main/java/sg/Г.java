package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class Г implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType UNKNOWN_TAG;

   public static Predicate getItemPredicate(CommandContext var0, String var1) {
      return ((Бп)var0.getArgument(var1, Бп.class)).create(var0);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getInput());
      var3.setCursor(var2.getStart());
      МO var4 = new МO(var3, true);
      var4.parse();
      return var4.fillSuggestions(var2, П_.getCollection());
   }

   public Бп parse(StringReader var1) {
      МO var2 = new МO(var1, true).parse();
      if (var2.getItem() != null) {
         Юы var4 = new Юы(var2.getItem(), var2.getNbt());
         return var1x -> var4;
      } else {
         до var3 = var2.getTag();
         return var2x -> {
            еъ var3x = ((Эп)var2x.getSource()).getServer().func_244266_aF().getItemTags().get(var3);
            if (var3x == null) {
               throw UNKNOWN_TAG.create(var3.toString());
            } else {
               return new 9с(var3x, var2.getNbt());
            }
         };
      }
   }

   public static Г itemPredicate() {
      return new Г();
   }

   public static void з2() {
      EXAMPLES = Arrays.asList("stick", "minecraft:stick", "#stick", "#stick{foo=bar}");
      UNKNOWN_TAG = new DynamicCommandExceptionType(var0 -> new йа("arguments.item.tag.unknown", var0));
   }
}
