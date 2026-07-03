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

public class ьЪ implements ArgumentType {
   DynamicCommandExceptionType TEAM_NOT_FOUND;
   Collection EXAMPLES;

   public static а6 getTeam(CommandContext var0, String var1) {
      String var2 = (String)var0.getArgument(var1, String.class);
      lп var3 = ((Эп)var0.getSource()).getServer().getScoreboard();
      а6 var4 = var3.getTeam(var2);
      if (var4 == null) {
         throw TEAM_NOT_FOUND.create(var2);
      } else {
         return var4;
      }
   }

   public static ьЪ team() {
      return new ьЪ();
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      return var1.getSource() instanceof Фя ? Фя.suggest(((Фя)var1.getSource()).getTeamNames(), var2) : Suggestions.empty();
   }

   public static void вГ() {
      EXAMPLES = Arrays.asList("foo", "123");
      TEAM_NOT_FOUND = new DynamicCommandExceptionType(var0 -> new йа("team.notFound", var0));
   }

   public String parse(StringReader var1) {
      return var1.readUnquotedString();
   }
}
