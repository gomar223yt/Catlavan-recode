package sg;

import com.mojang.authlib.GameProfile;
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

public class OА implements ArgumentType {
   SimpleCommandExceptionType PLAYER_UNKNOWN;
   Collection EXAMPLES;

   public static OА gameProfile() {
      return new OА();
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      if (var1.getSource() instanceof Фя) {
         StringReader var3 = new StringReader(var2.getInput());
         var3.setCursor(var2.getStart());
         Ал var4 = new Ал(var3);
         var4.parse();
         return var4.fillSuggestions(var2, var1x -> Фя.suggest(((Фя)var1.getSource()).getPlayerNames(), var1x));
      } else {
         return Suggestions.empty();
      }
   }

   public static void _ъ/* $VF was: 4ъ*/() {
      EXAMPLES = Arrays.asList("Player", "0123", "dd12be42-52a9-4a91-a8a1-11c01849e498", "@e");
      PLAYER_UNKNOWN = new SimpleCommandExceptionType(new йа("argument.player.unknown"));
   }

   public static Collection getGameProfiles(CommandContext var0, String var1) {
      return ((56)var0.getArgument(var1, 56.class)).getNames((Эп)var0.getSource());
   }

   public 56 parse(StringReader var1) {
      if (var1.canRead() && var1.peek() == '@') {
         Ал var4 = new Ал(var1);
         O必 var5 = var4.parse();
         if (var5.includesEntities()) {
            throw 弟O.ONLY_PLAYERS_ALLOWED.create();
         } else {
            return new ря(var5);
         }
      } else {
         int var2 = var1.getCursor();

         while (var1.canRead() && var1.peek() != ' ') {
            var1.skip();
         }

         String var3 = var1.getString().substring(var2, var1.getCursor());
         return var1x -> {
            GameProfile var2x = var1x.getServer().getPlayerProfileCache().getGameProfileForUsername(var3);
            if (var2x == null) {
               throw PLAYER_UNKNOWN.create();
            } else {
               return Collections.singleton(var2x);
            }
         };
      }
   }

   public Collection getExamples() {
      return EXAMPLES;
   }
}
