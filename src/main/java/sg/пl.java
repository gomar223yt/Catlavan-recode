package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType.Function;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;

public class пl implements Function {
   SimpleCommandExceptionType DISPLAY_ALREADY_SET_EXCEPTION;
   SimpleCommandExceptionType OBJECTIVE_ALREADY_EXISTS_EXCEPTION;
   SimpleCommandExceptionType DISPLAY_ALREADY_CLEAR_EXCEPTION;
   SimpleCommandExceptionType ENABLE_TRIGGER_FAILED;
   SimpleCommandExceptionType ENABLE_TRIGGER_INVALID;
   Dynamic2CommandExceptionType SCOREBOARD_PLAYER_NOT_FOUND_EXCEPTION;

   private static int applyScoreOperation(Эп var0, Collection var1, зI var2, СЖ var3, Collection var4, зI var5) {
      lп var6 = var0.getServer().getScoreboard();
      int var7 = 0;

      for (String var9 : var1) {
         Пе var10 = var6.getOrCreateScore(var9, var2);

         for (String var12 : var4) {
            Пе var13 = var6.getOrCreateScore(var12, var5);
            var3.apply(var10, var13);
         }

         var7 += var10.getScorePoints();
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.operation.success.single", var2.func_197890_e(), var1.iterator().next(), var7), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.operation.success.multiple", var2.func_197890_e(), var1.size()), true);
      }

      return var7;
   }

   private static int removeFromPlayerScore(Эп var0, Collection var1, зI var2, int var3) {
      lп var4 = var0.getServer().getScoreboard();
      int var5 = 0;

      for (String var7 : var1) {
         Пе var8 = var4.getOrCreateScore(var7, var2);
         var8.setScorePoints(var8.getScorePoints() - var3);
         var5 += var8.getScorePoints();
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.remove.success.single", var3, var2.func_197890_e(), var1.iterator().next(), var5), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.remove.success.multiple", var3, var2.func_197890_e(), var1.size()), true);
      }

      return var5;
   }

   private static int setPlayerScore(Эп var0, Collection var1, зI var2, int var3) {
      lп var4 = var0.getServer().getScoreboard();

      for (String var6 : var1) {
         Пе var7 = var4.getOrCreateScore(var6, var2);
         var7.setScorePoints(var3);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.set.success.single", var2.func_197890_e(), var1.iterator().next(), var3), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.set.success.multiple", var2.func_197890_e(), var1.size(), var3), true);
      }

      return var3 * var1.size();
   }

   private static int setObjectiveDisplaySlot(Эп var0, int var1, зI var2) {
      lп var3 = var0.getServer().getScoreboard();
      if (var3.getObjectiveInDisplaySlot(var1) == var2) {
         throw DISPLAY_ALREADY_SET_EXCEPTION.create();
      } else {
         var3.setObjectiveInDisplaySlot(var1, var2);
         var0.sendFeedback(new йа("commands.scoreboard.objectives.display.set", ЯЕ.getDisplaySlotStrings()[var1], var2.getDisplayName()), true);
         return 0;
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("scoreboard").requires(var0x -> var0x.hasPermissionLevel(2)))
               .then(
                  ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("objectives")
                                 .then(Ез.literal("list").executes(var0x -> listObjectives((Эп)var0x.getSource()))))
                              .then(
                                 Ез.literal("add")
                                    .then(
                                       Ез.argument("objective", StringArgumentType.word())
                                          .then(
                                             ((RequiredArgumentBuilder)Ез.argument("criteria", 7м.objectiveCriteria())
                                                   .executes(
                                                      var0x -> addObjective(
                                                            (Эп)var0x.getSource(),
                                                            StringArgumentType.getString(var0x, "objective"),
                                                            7м.getObjectiveCriteria(var0x, "criteria"),
                                                            new аЖ(StringArgumentType.getString(var0x, "objective"))
                                                         )
                                                   ))
                                                .then(
                                                   Ез.argument("displayName", Яъ.component())
                                                      .executes(
                                                         var0x -> addObjective(
                                                               (Эп)var0x.getSource(),
                                                               StringArgumentType.getString(var0x, "objective"),
                                                               7м.getObjectiveCriteria(var0x, "criteria"),
                                                               Яъ.getComponent(var0x, "displayName")
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("modify")
                                 .then(
                                    ((RequiredArgumentBuilder)Ез.argument("objective", 3Ю.objective())
                                          .then(
                                             Ез.literal("displayname")
                                                .then(
                                                   Ез.argument("displayName", Яъ.component())
                                                      .executes(
                                                         var0x -> setDisplayName(
                                                               (Эп)var0x.getSource(),
                                                               3Ю.getObjective(var0x, "objective"),
                                                               Яъ.getComponent(var0x, "displayName")
                                                            )
                                                      )
                                                )
                                          ))
                                       .then(createRenderTypeArgument())
                                 )
                           ))
                        .then(
                           Ез.literal("remove")
                              .then(
                                 Ез.argument("objective", 3Ю.objective())
                                    .executes(var0x -> removeObjective((Эп)var0x.getSource(), 3Ю.getObjective(var0x, "objective")))
                              )
                        ))
                     .then(
                        Ез.literal("setdisplay")
                           .then(
                              ((RequiredArgumentBuilder)Ез.argument("slot", бэ.scoreboardSlot())
                                    .executes(var0x -> clearObjectiveDisplaySlot((Эп)var0x.getSource(), бэ.getScoreboardSlot(var0x, "slot"))))
                                 .then(
                                    Ез.argument("objective", 3Ю.objective())
                                       .executes(
                                          var0x -> setObjectiveDisplaySlot(
                                                (Эп)var0x.getSource(), бэ.getScoreboardSlot(var0x, "slot"), 3Ю.getObjective(var0x, "objective")
                                             )
                                       )
                                 )
                           )
                     )
               ))
            .then(
               ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                          "players"
                                       )
                                       .then(
                                          ((LiteralArgumentBuilder)Ез.literal("list").executes(var0x -> listPlayers((Эп)var0x.getSource())))
                                             .then(
                                                Ез.argument("target", Ши.scoreHolder())
                                                   .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                   .executes(
                                                      var0x -> listPlayerScores((Эп)var0x.getSource(), Ши.getSingleScoreHolderNoObjectives(var0x, "target"))
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("set")
                                          .then(
                                             Ез.argument("targets", Ши.scoreHolders())
                                                .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                .then(
                                                   Ез.argument("objective", 3Ю.objective())
                                                      .then(
                                                         Ез.argument("score", IntegerArgumentType.integer())
                                                            .executes(
                                                               var0x -> setPlayerScore(
                                                                     (Эп)var0x.getSource(),
                                                                     Ши.getScoreHolder(var0x, "targets"),
                                                                     3Ю.getWritableObjective(var0x, "objective"),
                                                                     IntegerArgumentType.getInteger(var0x, "score")
                                                                  )
                                                            )
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("get")
                                       .then(
                                          Ез.argument("target", Ши.scoreHolder())
                                             .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                             .then(
                                                Ез.argument("objective", 3Ю.objective())
                                                   .executes(
                                                      var0x -> getPlayerScore(
                                                            (Эп)var0x.getSource(),
                                                            Ши.getSingleScoreHolderNoObjectives(var0x, "target"),
                                                            3Ю.getObjective(var0x, "objective")
                                                         )
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("add")
                                    .then(
                                       Ез.argument("targets", Ши.scoreHolders())
                                          .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                          .then(
                                             Ез.argument("objective", 3Ю.objective())
                                                .then(
                                                   Ез.argument("score", IntegerArgumentType.integer(0))
                                                      .executes(
                                                         var0x -> addToPlayerScore(
                                                               (Эп)var0x.getSource(),
                                                               Ши.getScoreHolder(var0x, "targets"),
                                                               3Ю.getWritableObjective(var0x, "objective"),
                                                               IntegerArgumentType.getInteger(var0x, "score")
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("remove")
                                 .then(
                                    Ез.argument("targets", Ши.scoreHolders())
                                       .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                       .then(
                                          Ез.argument("objective", 3Ю.objective())
                                             .then(
                                                Ез.argument("score", IntegerArgumentType.integer(0))
                                                   .executes(
                                                      var0x -> removeFromPlayerScore(
                                                            (Эп)var0x.getSource(),
                                                            Ши.getScoreHolder(var0x, "targets"),
                                                            3Ю.getWritableObjective(var0x, "objective"),
                                                            IntegerArgumentType.getInteger(var0x, "score")
                                                         )
                                                   )
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("reset")
                              .then(
                                 ((RequiredArgumentBuilder)Ез.argument("targets", Ши.scoreHolders())
                                       .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                       .executes(var0x -> resetPlayerAllScores((Эп)var0x.getSource(), Ши.getScoreHolder(var0x, "targets"))))
                                    .then(
                                       Ез.argument("objective", 3Ю.objective())
                                          .executes(
                                             var0x -> resetPlayerScore(
                                                   (Эп)var0x.getSource(), Ши.getScoreHolder(var0x, "targets"), 3Ю.getObjective(var0x, "objective")
                                                )
                                          )
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("enable")
                           .then(
                              Ез.argument("targets", Ши.scoreHolders())
                                 .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                 .then(
                                    Ез.argument("objective", 3Ю.objective())
                                       .suggests((var0x, var1) -> suggestTriggers((Эп)var0x.getSource(), Ши.getScoreHolder(var0x, "targets"), var1))
                                       .executes(
                                          var0x -> enableTrigger(
                                                (Эп)var0x.getSource(), Ши.getScoreHolder(var0x, "targets"), 3Ю.getObjective(var0x, "objective")
                                             )
                                       )
                                 )
                           )
                     ))
                  .then(
                     Ез.literal("operation")
                        .then(
                           Ез.argument("targets", Ши.scoreHolders())
                              .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                              .then(
                                 Ез.argument("targetObjective", 3Ю.objective())
                                    .then(
                                       Ез.argument("operation", В必.operation())
                                          .then(
                                             Ез.argument("source", Ши.scoreHolders())
                                                .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                .then(
                                                   Ез.argument("sourceObjective", 3Ю.objective())
                                                      .executes(
                                                         var0x -> applyScoreOperation(
                                                               (Эп)var0x.getSource(),
                                                               Ши.getScoreHolder(var0x, "targets"),
                                                               3Ю.getWritableObjective(var0x, "targetObjective"),
                                                               В必.getOperation(var0x, "operation"),
                                                               Ши.getScoreHolder(var0x, "source"),
                                                               3Ю.getObjective(var0x, "sourceObjective")
                                                            )
                                                      )
                                                )
                                          )
                                    )
                              )
                        )
                  )
            )
      );
   }

   private static int setDisplayName(Эп var0, зI var1, щЖ var2) {
      if (!var1.getDisplayName().equals(var2)) {
         var1.setDisplayName(var2);
         var0.sendFeedback(new йа("commands.scoreboard.objectives.modify.displayname", var1.getName(), var1.func_197890_e()), true);
      }

      return 0;
   }

   private static int addObjective(Эп var0, String var1, 弟т var2, щЖ var3) {
      lп var4 = var0.getServer().getScoreboard();
      if (var4.getObjective(var1) != null) {
         throw OBJECTIVE_ALREADY_EXISTS_EXCEPTION.create();
      } else if (var1.length() > 16) {
         throw 3Ю.OBJECTIVE_NAME_TOO_LONG.create(16);
      } else {
         var4.addObjective(var1, var2, var3, var2.getRenderType());
         зI var5 = var4.getObjective(var1);
         var0.sendFeedback(new йа("commands.scoreboard.objectives.add.success", var5.func_197890_e()), true);
         return var4.getScoreObjectives().size();
      }
   }

   private static LiteralArgumentBuilder createRenderTypeArgument() {
      LiteralArgumentBuilder var0 = Ез.literal("rendertype");

      for (弟т$西 var4 : 弟т$西.values()) {
         var0.then(Ез.literal(var4.getId()).executes(var1 -> setRenderType((Эп)var1.getSource(), 3Ю.getObjective(var1, "objective"), var4)));
      }

      return var0;
   }

   private static int removeObjective(Эп var0, зI var1) {
      lп var2 = var0.getServer().getScoreboard();
      var2.removeObjective(var1);
      var0.sendFeedback(new йа("commands.scoreboard.objectives.remove.success", var1.func_197890_e()), true);
      return var2.getScoreObjectives().size();
   }

   private static int addToPlayerScore(Эп var0, Collection var1, зI var2, int var3) {
      lп var4 = var0.getServer().getScoreboard();
      int var5 = 0;

      for (String var7 : var1) {
         Пе var8 = var4.getOrCreateScore(var7, var2);
         var8.setScorePoints(var8.getScorePoints() + var3);
         var5 += var8.getScorePoints();
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.add.success.single", var3, var2.func_197890_e(), var1.iterator().next(), var5), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.add.success.multiple", var3, var2.func_197890_e(), var1.size()), true);
      }

      return var5;
   }

   private static int resetPlayerScore(Эп var0, Collection var1, зI var2) {
      lп var3 = var0.getServer().getScoreboard();

      for (String var5 : var1) {
         var3.removeObjectiveFromEntity(var5, var2);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.reset.specific.single", var2.func_197890_e(), var1.iterator().next()), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.reset.specific.multiple", var2.func_197890_e(), var1.size()), true);
      }

      return var1.size();
   }

   private static int listPlayers(Эп var0) {
      Collection var1 = var0.getServer().getScoreboard().getObjectiveNames();
      if (var1.isEmpty()) {
         var0.sendFeedback(new йа("commands.scoreboard.players.list.empty"), false);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.list.success", var1.size(), ЯЦ.makeGreenSortedList(var1)), false);
      }

      return var1.size();
   }

   private static int clearObjectiveDisplaySlot(Эп var0, int var1) {
      lп var2 = var0.getServer().getScoreboard();
      if (var2.getObjectiveInDisplaySlot(var1) == null) {
         throw DISPLAY_ALREADY_CLEAR_EXCEPTION.create();
      } else {
         var2.setObjectiveInDisplaySlot(var1, (зI)null);
         var0.sendFeedback(new йа("commands.scoreboard.objectives.display.cleared", ЯЕ.getDisplaySlotStrings()[var1]), true);
         return 0;
      }
   }

   private static int resetPlayerAllScores(Эп var0, Collection var1) {
      lп var2 = var0.getServer().getScoreboard();

      for (String var4 : var1) {
         var2.removeObjectiveFromEntity(var4, (зI)null);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.scoreboard.players.reset.all.single", var1.iterator().next()), true);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.reset.all.multiple", var1.size()), true);
      }

      return var1.size();
   }

   public static void яО() {
      OBJECTIVE_ALREADY_EXISTS_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.scoreboard.objectives.add.duplicate"));
      DISPLAY_ALREADY_CLEAR_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.scoreboard.objectives.display.alreadyEmpty"));
      DISPLAY_ALREADY_SET_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.scoreboard.objectives.display.alreadySet"));
      ENABLE_TRIGGER_FAILED = new SimpleCommandExceptionType(new йа("commands.scoreboard.players.enable.failed"));
      ENABLE_TRIGGER_INVALID = new SimpleCommandExceptionType(new йа("commands.scoreboard.players.enable.invalid"));
      SCOREBOARD_PLAYER_NOT_FOUND_EXCEPTION = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.scoreboard.players.get.null", var0, var1));
   }

   private static int enableTrigger(Эп var0, Collection var1, зI var2) {
      if (var2.getCriteria() != 弟т.TRIGGER) {
         throw ENABLE_TRIGGER_INVALID.create();
      } else {
         lп var3 = var0.getServer().getScoreboard();
         int var4 = 0;

         for (String var6 : var1) {
            Пе var7 = var3.getOrCreateScore(var6, var2);
            if (var7.isLocked()) {
               var7.setLocked(false);
               var4++;
            }
         }

         if (var4 == 0) {
            throw ENABLE_TRIGGER_FAILED.create();
         } else {
            if (var1.size() == 1) {
               var0.sendFeedback(new йа("commands.scoreboard.players.enable.success.single", var2.func_197890_e(), var1.iterator().next()), true);
            } else {
               var0.sendFeedback(new йа("commands.scoreboard.players.enable.success.multiple", var2.func_197890_e(), var1.size()), true);
            }

            return var4;
         }
      }
   }

   private static int listObjectives(Эп var0) {
      Collection var1 = var0.getServer().getScoreboard().getScoreObjectives();
      if (var1.isEmpty()) {
         var0.sendFeedback(new йа("commands.scoreboard.objectives.list.empty"), false);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.objectives.list.success", var1.size(), ЯЦ.func_240649_b_(var1, зI::func_197890_e)), false);
      }

      return var1.size();
   }

   private static int setRenderType(Эп var0, зI var1, 弟т$西 var2) {
      if (var1.getRenderType() != var2) {
         var1.setRenderType(var2);
         var0.sendFeedback(new йа("commands.scoreboard.objectives.modify.rendertype", var1.func_197890_e()), true);
      }

      return 0;
   }

   private static int getPlayerScore(Эп var0, String var1, зI var2) {
      lп var3 = var0.getServer().getScoreboard();
      if (!var3.entityHasObjective(var1, var2)) {
         throw SCOREBOARD_PLAYER_NOT_FOUND_EXCEPTION.create(var2.getName(), var1);
      } else {
         Пе var4 = var3.getOrCreateScore(var1, var2);
         var0.sendFeedback(new йа("commands.scoreboard.players.get.success", var1, var4.getScorePoints(), var2.func_197890_e()), false);
         return var4.getScorePoints();
      }
   }

   private static CompletableFuture suggestTriggers(Эп var0, Collection var1, SuggestionsBuilder var2) {
      ArrayList var3 = Lists.newArrayList();
      lп var4 = var0.getServer().getScoreboard();

      for (зI var6 : var4.getScoreObjectives()) {
         if (var6.getCriteria() == 弟т.TRIGGER) {
            boolean var7 = false;

            for (String var9 : var1) {
               if (!var4.entityHasObjective(var9, var6) || var4.getOrCreateScore(var9, var6).isLocked()) {
                  var7 = true;
                  break;
               }
            }

            if (var7) {
               var3.add(var6.getName());
            }
         }
      }

      return Фя.suggest(var3, var2);
   }

   private static int listPlayerScores(Эп var0, String var1) {
      Map var2 = var0.getServer().getScoreboard().getObjectivesForEntity(var1);
      if (var2.isEmpty()) {
         var0.sendFeedback(new йа("commands.scoreboard.players.list.entity.empty", var1), false);
      } else {
         var0.sendFeedback(new йа("commands.scoreboard.players.list.entity.success", var1, var2.size()), false);

         for (Entry var4 : var2.entrySet()) {
            var0.sendFeedback(
               new йа("commands.scoreboard.players.list.entity.entry", ((зI)var4.getKey()).func_197890_e(), ((Пе)var4.getValue()).getScorePoints()), false
            );
         }
      }

      return var2.size();
   }
}
