package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.concurrent.CompletableFuture;

public class 7м implements ArgumentType {
   Collection EXAMPLES;
   DynamicCommandExceptionType OBJECTIVE_INVALID_CRITERIA;

   public 弟т parse(StringReader var1) {
      int var2 = var1.getCursor();

      while (var1.canRead() && var1.peek() != ' ') {
         var1.skip();
      }

      String var3 = var1.getString().substring(var2, var1.getCursor());
      return (弟т)弟т.func_216390_a(var3).orElseThrow(() -> {
         var1.setCursor(var2);
         return OBJECTIVE_INVALID_CRITERIA.create(var3);
      });
   }

   public String makeStatName(Пщ var1, Object var2) {
      return Оы.buildName(var1, var2);
   }

   public Collection getExamples() {
      return EXAMPLES;
   }

   public static void 西5() {
      EXAMPLES = Arrays.asList("foo", "foo.bar.baz", "minecraft:foo");
      OBJECTIVE_INVALID_CRITERIA = new DynamicCommandExceptionType(var0 -> new йа("argument.criteria.invalid", var0));
   }

   public CompletableFuture listSuggestions(CommandContext var1, SuggestionsBuilder var2) {
      ArrayList var3 = Lists.newArrayList(弟т.INSTANCES.keySet());

      for (Пщ var5 : 2У.STATS) {
         for (Object var7 : var5.getRegistry()) {
            String var8 = this.makeStatName(var5, var7);
            var3.add(var8);
         }
      }

      return Фя.suggest(var3, var2);
   }

   public static 7м objectiveCriteria() {
      return new 7м();
   }

   private _м/* $VF was: 7м*/() {
   }

   public static 弟т getObjectiveCriteria(CommandContext var0, String var1) {
      return (弟т)var0.getArgument(var1, 弟т.class);
   }
}
