package sg;

import com.google.common.collect.Iterables;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class 弟O implements ArgumentType {
   boolean single;
   boolean playersOnly;
   SimpleCommandExceptionType TOO_MANY_PLAYERS;
   static SimpleCommandExceptionType TOO_MANY_ENTITIES;
   SimpleCommandExceptionType ONLY_PLAYERS_ALLOWED;
   static Collection EXAMPLES;
   SimpleCommandExceptionType ENTITY_NOT_FOUND;
   SimpleCommandExceptionType PLAYER_NOT_FOUND;
   SimpleCommandExceptionType SELECTOR_NOT_ALLOWED;

   public static Collection getEntitiesAllowingNone(CommandContext var0, String var1) {
      return ((O必)var0.getArgument(var1, O必.class)).select((Эп)var0.getSource());
   }

   public static 弟O player() {
      return new 弟O(true, true);
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      if (var1.getSource() instanceof Фя) {
         StringReader var3 = new StringReader(var2.getInput());
         var3.setCursor(var2.getStart());
         Фя var4 = (Фя)var1.getSource();
         Ал var5 = new Ал(var3, var4.hasPermissionLevel(2));
         var5.parse();
         return var5.fillSuggestions(var2, var2x -> {
            Collection var3x = var4.getPlayerNames();
            Object var4x = this.playersOnly ? var3x : Iterables.concat(var3x, var4.getTargetedEntity());
            Фя.suggest((Iterable)var4x, var2x);
         });
      } else {
         return Suggestions.empty();
      }
   }

   public O必 parse(StringReader var1) {
      boolean var2 = false;
      Ал var3 = new Ал(var1);
      O必 var4 = var3.parse();
      if (var4.getLimit() > 1 && this.single) {
         if (this.playersOnly) {
            var1.setCursor(0);
            throw TOO_MANY_PLAYERS.createWithContext(var1);
         } else {
            var1.setCursor(0);
            throw TOO_MANY_ENTITIES.createWithContext(var1);
         }
      } else if (var4.includesEntities() && this.playersOnly && !var4.isSelfSelector()) {
         var1.setCursor(0);
         throw ONLY_PLAYERS_ALLOWED.createWithContext(var1);
      } else {
         return var4;
      }
   }

   public static 弟O entities() {
      return new 弟O(false, false);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static ГЕ getPlayer(CommandContext var0, String var1) {
      return ((O必)var0.getArgument(var1, O必.class)).selectOnePlayer((Эп)var0.getSource());
   }

   public static void ЖЦ() {
      EXAMPLES = Arrays.asList("Player", "0123", "@e", "@e[type=foo]", "dd12be42-52a9-4a91-a8a1-11c01849e498");
      TOO_MANY_ENTITIES = new SimpleCommandExceptionType(new йа("argument.entity.toomany"));
      TOO_MANY_PLAYERS = new SimpleCommandExceptionType(new йа("argument.player.toomany"));
      ONLY_PLAYERS_ALLOWED = new SimpleCommandExceptionType(new йа("argument.player.entities"));
      ENTITY_NOT_FOUND = new SimpleCommandExceptionType(new йа("argument.entity.notfound.entity"));
      PLAYER_NOT_FOUND = new SimpleCommandExceptionType(new йа("argument.entity.notfound.player"));
      SELECTOR_NOT_ALLOWED = new SimpleCommandExceptionType(new йа("argument.entity.selector.not_allowed"));
   }

   public static Collection getPlayers(CommandContext var0, String var1) {
      List var2 = ((O必)var0.getArgument(var1, O必.class)).selectPlayers((Эп)var0.getSource());
      if (var2.isEmpty()) {
         throw PLAYER_NOT_FOUND.create();
      } else {
         return var2;
      }
   }

   public static Collection getEntities(CommandContext var0, String var1) {
      Collection var2 = getEntitiesAllowingNone(var0, var1);
      if (var2.isEmpty()) {
         throw ENTITY_NOT_FOUND.create();
      } else {
         return var2;
      }
   }

   public static ЪЮ getEntity(CommandContext var0, String var1) {
      return ((O必)var0.getArgument(var1, O必.class)).selectOne((Эп)var0.getSource());
   }

   public static 弟O entity() {
      return new 弟O(true, false);
   }

   public static 弟O players() {
      return new 弟O(false, true);
   }

   protected 弟O(boolean var1, boolean var2) {
      this.single = var1;
      this.playersOnly = var2;
   }

   public static Collection getPlayersAllowingNone(CommandContext var0, String var1) {
      return ((O必)var0.getArgument(var1, O必.class)).selectPlayers((Эп)var0.getSource());
   }
}
