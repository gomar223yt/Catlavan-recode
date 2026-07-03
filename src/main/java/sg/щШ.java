package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class щШ implements ArgumentType {
   DynamicCommandExceptionType ENCHANTMENT_UNKNOWN;
   Collection EXAMPLES;

   public жЭ parse(StringReader var1) {
      до var2 = до.read(var1);
      return (жЭ)2У.ENCHANTMENT.getOptional(var2).orElseThrow(() -> ENCHANTMENT_UNKNOWN.create(var2));
   }

   public static жЭ getEnchantment(CommandContext var0, String var1) {
      return (жЭ)var0.getArgument(var1, жЭ.class);
   }

   public static щШ enchantment() {
      return new щШ();
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggestIterable(2У.ENCHANTMENT.keySet(), var2);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void Ю衣() {
      EXAMPLES = Arrays.asList("unbreaking", "silk_touch");
      ENCHANTMENT_UNKNOWN = new DynamicCommandExceptionType(var0 -> new йа("enchantment.unknown", var0));
   }
}
