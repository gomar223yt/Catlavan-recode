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

public class РЖ implements ArgumentType {
   static Collection EXAMPLES;
   boolean centerIntegers;
   SimpleCommandExceptionType POS_INCOMPLETE;
   SimpleCommandExceptionType POS_MIXED_TYPES;

   public static РЖ vec3() {
      return new РЖ(true);
   }

   public static Ды getVec3(CommandContext var0, String var1) {
      return ((и2)var0.getArgument(var1, и2.class)).getPosition((Эп)var0.getSource());
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static и2 getLocation(CommandContext var0, String var1) {
      return (и2)var0.getArgument(var1, и2.class);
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

         return Фя.func_209000_a(var3, (Collection)var4, var2, Ез.predicate(this::parse));
      }
   }

   public РЖ(boolean var1) {
      this.centerIntegers = var1;
   }

   public static void 衣р() {
      EXAMPLES = Arrays.asList("0 0 0", "~ ~ ~", "^ ^ ^", "^1 ^ ^-5", "0.1 -0.5 .9", "~0.5 ~1 ~-5");
      POS_INCOMPLETE = new SimpleCommandExceptionType(new йа("argument.pos3d.incomplete"));
      POS_MIXED_TYPES = new SimpleCommandExceptionType(new йа("argument.pos.mixed"));
   }

   public и2 parse(StringReader var1) {
      return (и2)(var1.canRead() && var1.peek() == '^' ? Кц.parse(var1) : 西А.parseDouble(var1, this.centerIntegers));
   }

   public static РЖ vec3(boolean var0) {
      return new РЖ(var0);
   }
}
