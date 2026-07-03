package sg;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Set;
import java.util.function.Supplier;

public class Ши implements ArgumentType {
   SimpleCommandExceptionType EMPTY_EXCEPTION;
   boolean allowMultiple;
   SuggestionProvider SUGGEST_ENTITY_SELECTOR;
   Collection EXAMPLES;

   public static Collection getScoreHolderNoObjectives(CommandContext var0, String var1) {
      return getScoreHolder(var0, var1, Collections::emptyList);
   }

   public static Collection getScoreHolder(CommandContext var0, String var1, Supplier var2) {
      Collection var3 = ((гж)var0.getArgument(var1, гж.class)).getNames((Эп)var0.getSource(), var2);
      if (var3.isEmpty()) {
         throw 弟O.ENTITY_NOT_FOUND.create();
      } else {
         return var3;
      }
   }

   public гж parse(StringReader var1) {
      if (var1.canRead() && var1.peek() == '@') {
         Ал var5 = new Ал(var1);
         O必 var6 = var5.parse();
         if (!this.allowMultiple && var6.getLimit() > 1) {
            throw 弟O.TOO_MANY_ENTITIES.create();
         } else {
            return new Пз(var6);
         }
      } else {
         int var2 = var1.getCursor();

         while (var1.canRead() && var1.peek() != ' ') {
            var1.skip();
         }

         String var3 = var1.getString().substring(var2, var1.getCursor());
         if (var3.equals("*")) {
            return (var0, var1x) -> {
               Collection var2x = (Collection)var1x.get();
               if (var2x.isEmpty()) {
                  throw EMPTY_EXCEPTION.create();
               } else {
                  return var2x;
               }
            };
         } else {
            Set var4 = Collections.singleton(var3);
            return (var1x, var2x) -> var4;
         }
      }
   }

   public static void Бв() {
      SUGGEST_ENTITY_SELECTOR = (var0, var1) -> {
         StringReader var2 = new StringReader(var1.getInput());
         var2.setCursor(var1.getStart());
         Ал var3 = new Ал(var2);
         var3.parse();
         return var3.fillSuggestions(var1, var1x -> Фя.suggest(((Эп)var0.getSource()).getPlayerNames(), var1x));
      };
      EXAMPLES = Arrays.asList("Player", "0123", "*", "@e");
      EMPTY_EXCEPTION = new SimpleCommandExceptionType(new йа("argument.scoreHolder.empty"));
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public Ши(boolean var1) {
      this.allowMultiple = var1;
   }

   public static Ши scoreHolder() {
      return new Ши(false);
   }

   public static String getSingleScoreHolderNoObjectives(CommandContext var0, String var1) {
      return (String)getScoreHolderNoObjectives(var0, var1).iterator().next();
   }

   public static Ши scoreHolders() {
      return new Ши(true);
   }

   public static Collection getScoreHolder(CommandContext var0, String var1) {
      return getScoreHolder(var0, var1, ((Эп)var0.getSource()).getServer().getScoreboard()::getObjectiveNames);
   }
}
