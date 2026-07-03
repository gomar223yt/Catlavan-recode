package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class 3Ю implements ArgumentType {
   DynamicCommandExceptionType OBJECTIVE_NAME_TOO_LONG;
   DynamicCommandExceptionType OBJECTIVE_NOT_FOUND;
   Collection EXAMPLES;
   DynamicCommandExceptionType OBJECTIVE_READ_ONLY;

   public String parse(StringReader var1) {
      String var2 = var1.readUnquotedString();
      if (var2.length() > 16) {
         throw OBJECTIVE_NAME_TOO_LONG.create(16);
      } else {
         return var2;
      }
   }

   public static 3Ю objective() {
      return new 3Ю();
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      if (var1.getSource() instanceof Эп) {
         return Фя.suggest(((Эп)var1.getSource()).getServer().getScoreboard().func_197897_d(), var2);
      } else if (var1.getSource() instanceof Фя) {
         Фя var3 = (Фя)var1.getSource();
         return var3.getSuggestionsFromServer(var1, var2);
      } else {
         return Suggestions.empty();
      }
   }

   public static зI getObjective(CommandContext var0, String var1) {
      String var2 = (String)var0.getArgument(var1, String.class);
      lп var3 = ((Эп)var0.getSource()).getServer().getScoreboard();
      зI var4 = var3.getObjective(var2);
      if (var4 == null) {
         throw OBJECTIVE_NOT_FOUND.create(var2);
      } else {
         return var4;
      }
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static зI getWritableObjective(CommandContext var0, String var1) {
      зI var2 = getObjective(var0, var1);
      if (var2.getCriteria().isReadOnly()) {
         throw OBJECTIVE_READ_ONLY.create(var2.getName());
      } else {
         return var2;
      }
   }

   public static void Эу() {
      EXAMPLES = Arrays.asList("foo", "*", "012");
      OBJECTIVE_NOT_FOUND = new DynamicCommandExceptionType(var0 -> new йа("arguments.objective.notFound", var0));
      OBJECTIVE_READ_ONLY = new DynamicCommandExceptionType(var0 -> new йа("arguments.objective.readonly", var0));
      OBJECTIVE_NAME_TOO_LONG = new DynamicCommandExceptionType(var0 -> new йа("commands.scoreboard.objectives.add.longName", var0));
   }
}
