package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;

public class Нъ implements SuggestionProvider {
   SimpleCommandExceptionType NOT_PRIMED;
   SimpleCommandExceptionType NOT_A_TRIGGER;

   private static int addToTrigger(Эп var0, Пе var1, int var2) {
      var1.increaseScore(var2);
      var0.sendFeedback(new йа("commands.trigger.add.success", var1.getObjective().func_197890_e(), var2), true);
      return var1.getScorePoints();
   }

   private static int setTrigger(Эп var0, Пе var1, int var2) {
      var1.setScorePoints(var2);
      var0.sendFeedback(new йа("commands.trigger.set.success", var1.getObjective().func_197890_e(), var2), true);
      return var2;
   }

   public static CompletableFuture suggestTriggers(Эп var0, SuggestionsBuilder var1) {
      ЪЮ var2 = var0.getEntity();
      ArrayList var3 = Lists.newArrayList();
      if (var2 != null) {
         lп var4 = var0.getServer().getScoreboard();
         String var5 = var2.getScoreboardName();

         for (зI var7 : var4.getScoreObjectives()) {
            if (var7.getCriteria() == 弟т.TRIGGER && var4.entityHasObjective(var5, var7)) {
               Пе var8 = var4.getOrCreateScore(var5, var7);
               if (!var8.isLocked()) {
                  var3.add(var7.getName());
               }
            }
         }
      }

      return Фя.suggest(var3, var1);
   }

   private static int incrementTrigger(Эп var0, Пе var1) {
      var1.increaseScore(1);
      var0.sendFeedback(new йа("commands.trigger.simple.success", var1.getObjective().func_197890_e()), true);
      return var1.getScorePoints();
   }

   public static void ЕЫ() {
      NOT_PRIMED = new SimpleCommandExceptionType(new йа("commands.trigger.failed.unprimed"));
      NOT_A_TRIGGER = new SimpleCommandExceptionType(new йа("commands.trigger.failed.invalid"));
   }

   private static Пе checkValidTrigger(ГЕ var0, зI var1) {
      if (var1.getCriteria() != 弟т.TRIGGER) {
         throw NOT_A_TRIGGER.create();
      } else {
         ЯЕ var2 = var0.getWorldScoreboard();
         String var3 = var0.getScoreboardName();
         if (!var2.entityHasObjective(var3, var1)) {
            throw NOT_PRIMED.create();
         } else {
            Пе var4 = var2.getOrCreateScore(var3, var1);
            if (var4.isLocked()) {
               throw NOT_PRIMED.create();
            } else {
               var4.setLocked(true);
               return var4;
            }
         }
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)Ез.literal("trigger")
            .then(
               ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("objective", 3Ю.objective())
                        .suggests((var0x, var1) -> suggestTriggers((Эп)var0x.getSource(), var1))
                        .executes(
                           var0x -> incrementTrigger(
                                 (Эп)var0x.getSource(), checkValidTrigger(((Эп)var0x.getSource()).asPlayer(), 3Ю.getObjective(var0x, "objective"))
                              )
                        ))
                     .then(
                        Ез.literal("add")
                           .then(
                              Ез.argument("value", IntegerArgumentType.integer())
                                 .executes(
                                    var0x -> addToTrigger(
                                          (Эп)var0x.getSource(),
                                          checkValidTrigger(((Эп)var0x.getSource()).asPlayer(), 3Ю.getObjective(var0x, "objective")),
                                          IntegerArgumentType.getInteger(var0x, "value")
                                       )
                                 )
                           )
                     ))
                  .then(
                     Ез.literal("set")
                        .then(
                           Ез.argument("value", IntegerArgumentType.integer())
                              .executes(
                                 var0x -> setTrigger(
                                       (Эп)var0x.getSource(),
                                       checkValidTrigger(((Эп)var0x.getSource()).asPlayer(), 3Ю.getObjective(var0x, "objective")),
                                       IntegerArgumentType.getInteger(var0x, "value")
                                    )
                              )
                        )
                  )
            )
      );
   }
}
