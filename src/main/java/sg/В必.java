package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class В必 implements ArgumentType {
   Collection EXAMPLES;
   SimpleCommandExceptionType OPERATION_DIVIDE_BY_ZERO;
   SimpleCommandExceptionType OPERATION_INVALID;

   public static В必 operation() {
      return new В必();
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggest(new String[]{"=", "+=", "-=", "*=", "/=", "%=", "<", ">", "><"}, var2);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   private static СЖ parseOperation(String var0) {
      return (СЖ)(var0.equals("><") ? (var0x, var1) -> {
         int var2 = var0x.getScorePoints();
         var0x.setScorePoints(var1.getScorePoints());
         var1.setScorePoints(var2);
      } : parseOperation0(var0));
   }

   public СЖ parse(StringReader var1) {
      if (!var1.canRead()) {
         throw OPERATION_INVALID.create();
      } else {
         int var2 = var1.getCursor();

         while (var1.canRead() && var1.peek() != ' ') {
            var1.skip();
         }

         return parseOperation(var1.getString().substring(var2, var1.getCursor()));
      }
   }

   public static СЖ getOperation(CommandContext var0, String var1) {
      return (СЖ)var0.getArgument(var1, СЖ.class);
   }

   private static ОУ parseOperation0(String var0) {
      switch (var0) {
         case "=":
            return (var0x, var1) -> var1;
         case "+=":
            return (var0x, var1) -> var0x + var1;
         case "-=":
            return (var0x, var1) -> var0x - var1;
         case "*=":
            return (var0x, var1) -> var0x * var1;
         case "/=":
            return (var0x, var1) -> {
               if (var1 == 0) {
                  throw OPERATION_DIVIDE_BY_ZERO.create();
               } else {
                  return УХ.intFloorDiv(var0x, var1);
               }
            };
         case "%=":
            return (var0x, var1) -> {
               if (var1 == 0) {
                  throw OPERATION_DIVIDE_BY_ZERO.create();
               } else {
                  return УХ.normalizeAngle(var0x, var1);
               }
            };
         case "<":
            return Math::min;
         case ">":
            return Math::max;
         default:
            throw OPERATION_INVALID.create();
      }
   }

   public static void б9() {
      EXAMPLES = Arrays.asList("=", ">", "<");
      OPERATION_INVALID = new SimpleCommandExceptionType(new йа("arguments.operation.invalid"));
      OPERATION_DIVIDE_BY_ZERO = new SimpleCommandExceptionType(new йа("arguments.operation.div0"));
   }
}
