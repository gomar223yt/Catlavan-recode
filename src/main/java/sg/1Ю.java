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

public class 1Ю implements ArgumentType {
   Collection EXAMPLES;
   SimpleCommandExceptionType VEC2_INCOMPLETE;
   boolean centerIntegers;

   public static 衣х getVec2f(CommandContext var0, String var1) {
      Ды var2 = ((и2)var0.getArgument(var1, и2.class)).getPosition((Эп)var0.getSource());
      return new 衣х((float)var2.x, (float)var2.z);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void Я必() {
      EXAMPLES = Arrays.asList("0 0", "~ ~", "0.1 -0.5", "~1 ~-2");
      VEC2_INCOMPLETE = new SimpleCommandExceptionType(new йа("argument.pos2d.incomplete"));
   }

   public _Ю/* $VF was: 1Ю*/(boolean var1) {
      this.centerIntegers = var1;
   }

   public static 1Ю vec2() {
      return new 1Ю(true);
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
            var4 = ((Фя)var1.getSource()).func_217293_r();
         }

         return Фя.func_211269_a(var3, (Collection)var4, var2, Ез.predicate(this::parse));
      }
   }

   public и2 parse(StringReader var1) {
      int var2 = var1.getCursor();
      if (!var1.canRead()) {
         throw VEC2_INCOMPLETE.createWithContext(var1);
      } else {
         ЕО var3 = ЕО.parseDouble(var1, this.centerIntegers);
         if (var1.canRead() && var1.peek() == ' ') {
            var1.skip();
            ЕО var4 = ЕО.parseDouble(var1, this.centerIntegers);
            return new 西А(var3, new ЕО(true, 0.0), var4);
         } else {
            var1.setCursor(var2);
            throw VEC2_INCOMPLETE.createWithContext(var1);
         }
      }
   }
}
