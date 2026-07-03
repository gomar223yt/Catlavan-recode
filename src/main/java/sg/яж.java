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

public class яж implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType UNKNOWN_TAG;

   public static яж blockPredicate() {
      return new яж();
   }

   public static void эг() {
      EXAMPLES = Arrays.asList("stone", "minecraft:stone", "stone[foo=bar]", "#stone", "#stone[foo=bar]{baz=nbt}");
      UNKNOWN_TAG = new DynamicCommandExceptionType(var0 -> new йа("arguments.block.tag.unknown", var0));
   }

   public эЪ parse(StringReader var1) {
      Фг var2 = new Фг(var1, true).parse(true);
      if (var2.getState() != null) {
         сК var4 = new сК(var2.getState(), var2.getProperties().keySet(), var2.getNbt());
         return var1x -> var4;
      } else {
         до var3 = var2.getTag();
         return var2x -> {
            еъ var3x = var2x.getBlockTags().get(var3);
            if (var3x == null) {
               throw UNKNOWN_TAG.create(var3.toString());
            } else {
               return new СЪ(var3x, var2.getStringProperties(), var2.getNbt());
            }
         };
      }
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static Predicate getBlockPredicate(CommandContext var0, String var1) {
      return ((эЪ)var0.getArgument(var1, эЪ.class)).create(((Эп)var0.getSource()).getServer().func_244266_aF());
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      StringReader var3 = new StringReader(var2.getInput());
      var3.setCursor(var2.getStart());
      Фг var4 = new Фг(var3, true);
      var4.parse(true);
      return var4.getSuggestions(var2, Еи.getCollection());
   }
}
