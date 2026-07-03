package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class бэ implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType SCOREBOARD_UNKNOWN_DISPLAY_SLOT;

   public static int getScoreboardSlot(CommandContext var0, String var1) {
      return (Integer)var0.getArgument(var1, Integer.class);
   }

   private бэ() {
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static бэ scoreboardSlot() {
      return new бэ();
   }

   public Integer parse(StringReader var1) {
      String var2 = var1.readUnquotedString();
      int var3 = ЯЕ.getObjectiveDisplaySlotNumber(var2);
      if (var3 == -1) {
         throw SCOREBOARD_UNKNOWN_DISPLAY_SLOT.create(var2);
      } else {
         return var3;
      }
   }

   public static void Щж() {
      EXAMPLES = Arrays.asList("sidebar", "foo.bar");
      SCOREBOARD_UNKNOWN_DISPLAY_SLOT = new DynamicCommandExceptionType(var0 -> new йа("argument.scoreboardDisplaySlot.invalid", var0));
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return Фя.suggest(ЯЕ.getDisplaySlotStrings(), var2);
   }
}
