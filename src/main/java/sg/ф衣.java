package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ф衣 implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType INVALID_DIMENSION_EXCEPTION;

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return var1.getSource() instanceof Фя
         ? Фя.func_212476_a(((Фя)var1.getSource()).func_230390_p_().stream().map(мд::getLocation), var2)
         : Suggestions.empty();
   }

   public static void Дпу() {
      EXAMPLES = Stream.of(Вг.OVERWORLD, Вг.THE_NETHER).map(var0 -> var0.getLocation().toString()).collect(Collectors.toList());
      INVALID_DIMENSION_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("argument.dimension.invalid", var0));
   }

   public static ф衣 getDimension() {
      return new ф衣();
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public до parse(StringReader var1) {
      return до.read(var1);
   }

   public static Oм getDimensionArgument(CommandContext var0, String var1) {
      до var2 = (до)var0.getArgument(var1, до.class);
      мд var3 = мд.getOrCreateKey(2У.WORLD_KEY, var2);
      Oм var4 = ((Эп)var0.getSource()).getServer().getWorld(var3);
      if (var4 == null) {
         throw INVALID_DIMENSION_EXCEPTION.create(var2);
      } else {
         return var4;
      }
   }
}
