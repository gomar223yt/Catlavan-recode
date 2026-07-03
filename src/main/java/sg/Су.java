package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class Су implements ArgumentType {
   Collection EXMAPLES;
   DynamicCommandExceptionType ANCHOR_INVALID;

   public static void Чю() {
      EXMAPLES = Arrays.asList("eyes", "feet");
      ANCHOR_INVALID = new DynamicCommandExceptionType(var0 -> new йа("argument.anchor.invalid", var0));
   }

   public static Су entityAnchor() {
      return new Су();
   }

   public Су$西 parse(StringReader var1) {
      int var2 = var1.getCursor();
      String var3 = var1.readUnquotedString();
      Су$西 var4 = Су$西.getByName(var3);
      if (var4 == null) {
         var1.setCursor(var2);
         throw ANCHOR_INVALID.createWithContext(var1, var3);
      } else {
         return var4;
      }
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggest(Су$西.BY_NAME.keySet(), var2);
   }

   public Collection getExamples() {
      return EXMAPLES;
   }

   public static Су$西 getEntityAnchor(CommandContext var0, String var1) {
      return (Су$西)var0.getArgument(var1, Су$西.class);
   }
}
