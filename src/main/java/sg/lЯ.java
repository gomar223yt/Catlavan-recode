package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType.Function;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.OptionalInt;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.IntFunction;

public class lЯ implements Function {
   Dynamic2CommandExceptionType TOO_MANY_BLOCKS;
   BinaryOperator COMBINE_ON_RESULT_COMPLETE;
   static SuggestionProvider field_229760_e_;
   SimpleCommandExceptionType TEST_FAILED;
   DynamicCommandExceptionType TEST_FAILED_COUNT;

   private static Collection checkIfMatches(CommandContext var0, boolean var1, boolean var2) {
      return (Collection)(var2 == var1 ? Collections.singleton((Эп)var0.getSource()) : Collections.emptyList());
   }

   private static OptionalInt countMatchingBlocks(Oм var0, цМ var1, цМ var2, цМ var3, boolean var4) {
      сЮ var5 = new сЮ(var1, var2);
      сЮ var6 = new сЮ(var3, var3.add(var5.getLength()));
      цМ var7 = new цМ(var6.minX - var5.minX, var6.minY - var5.minY, var6.minZ - var5.minZ);
      int var8 = var5.getXSize() * var5.getYSize() * var5.getZSize();
      if (var8 > 32768) {
         throw TOO_MANY_BLOCKS.create(32768, var8);
      } else {
         int var9 = 0;

         for (int var10 = var5.minZ; var10 <= var5.maxZ; var10++) {
            for (int var11 = var5.minY; var11 <= var5.maxY; var11++) {
               for (int var12 = var5.minX; var12 <= var5.maxX; var12++) {
                  цМ var13 = new цМ(var12, var11, var10);
                  цМ var14 = var13.add(var7);
                  йщ var15 = var0.getBlockState(var13);
                  if (!var4 || !var15.isIn(Рщ.AIR)) {
                     if (var15 != var0.getBlockState(var14)) {
                        return OptionalInt.empty();
                     }

                     ев var16 = var0.getTileEntity(var13);
                     ев var17 = var0.getTileEntity(var14);
                     if (var16 != null) {
                        if (var17 == null) {
                           return OptionalInt.empty();
                        }

                        ЛЛ var18 = var16.write(new ЛЛ());
                        var18.remove("x");
                        var18.remove("y");
                        var18.remove("z");
                        ЛЛ var19 = var17.write(new ЛЛ());
                        var19.remove("x");
                        var19.remove("y");
                        var19.remove("z");
                        if (!var18.equals(var19)) {
                           return OptionalInt.empty();
                        }
                     }

                     var9++;
                  }
               }
            }
         }

         return OptionalInt.of(var9);
      }
   }

   private static boolean compareScores(CommandContext var0, BiPredicate var1) {
      String var2 = Ши.getSingleScoreHolderNoObjectives(var0, "target");
      зI var3 = 3Ю.getObjective(var0, "targetObjective");
      String var4 = Ши.getSingleScoreHolderNoObjectives(var0, "source");
      зI var5 = 3Ю.getObjective(var0, "sourceObjective");
      lп var6 = ((Эп)var0.getSource()).getServer().getScoreboard();
      if (var6.entityHasObjective(var2, var3) && var6.entityHasObjective(var4, var5)) {
         Пе var7 = var6.getOrCreateScore(var2, var3);
         Пе var8 = var6.getOrCreateScore(var4, var5);
         return var1.test(var7.getScorePoints(), var8.getScorePoints());
      } else {
         return false;
      }
   }

   private static Эп storeIntoNBT(Эп var0, Хэ var1, й2 var2, IntFunction var3, boolean var4) {
      return var0.withResultConsumer((var4x, var5, var6) -> {
         ЛЛ var7 = var1.getData();
         int var8 = var4 ? var6 : (var5 ? 1 : 0);
         var2.func_218076_b(var7, () -> (衣弟)var3.apply(var8));
         var1.mergeData(var7);
      }, COMBINE_ON_RESULT_COMPLETE);
   }

   private static int func_218831_a(Хэ var0, й2 var1) {
      return var1.func_218069_b(var0.getData());
   }

   private static ArgumentBuilder makeIfCommand(CommandNode var0, LiteralArgumentBuilder var1, boolean var2) {
      ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)var1.then(
                     Ез.literal("block")
                        .then(
                           Ез.argument("pos", ам.blockPos())
                              .then(
                                 buildIfResult(
                                    var0,
                                    Ез.argument("block", яж.blockPredicate()),
                                    var2,
                                    var0x -> яж.getBlockPredicate(var0x, "block")
                                          .test(new ъМ(((Эп)var0x.getSource()).getWorld(), ам.getLoadedBlockPos(var0x, "pos"), true))
                                 )
                              )
                        )
                  ))
                  .then(
                     Ез.literal("score")
                        .then(
                           Ез.argument("target", Ши.scoreHolder())
                              .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                              .then(
                                 ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                                      "targetObjective", 3Ю.objective()
                                                   )
                                                   .then(
                                                      Ез.literal("=")
                                                         .then(
                                                            Ез.argument("source", Ши.scoreHolder())
                                                               .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                               .then(
                                                                  buildIfResult(
                                                                     var0,
                                                                     Ез.argument("sourceObjective", 3Ю.objective()),
                                                                     var2,
                                                                     var0x -> compareScores(var0x, Integer::equals)
                                                                  )
                                                               )
                                                         )
                                                   ))
                                                .then(
                                                   Ез.literal("<")
                                                      .then(
                                                         Ез.argument("source", Ши.scoreHolder())
                                                            .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                            .then(
                                                               buildIfResult(
                                                                  var0,
                                                                  Ез.argument("sourceObjective", 3Ю.objective()),
                                                                  var2,
                                                                  var0x -> compareScores(var0x, (var0xx, var1x) -> var0xx < var1x)
                                                               )
                                                            )
                                                      )
                                                ))
                                             .then(
                                                Ез.literal("<=")
                                                   .then(
                                                      Ез.argument("source", Ши.scoreHolder())
                                                         .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                         .then(
                                                            buildIfResult(
                                                               var0,
                                                               Ез.argument("sourceObjective", 3Ю.objective()),
                                                               var2,
                                                               var0x -> compareScores(var0x, (var0xx, var1x) -> var0xx <= var1x)
                                                            )
                                                         )
                                                   )
                                             ))
                                          .then(
                                             Ез.literal(">")
                                                .then(
                                                   Ез.argument("source", Ши.scoreHolder())
                                                      .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                      .then(
                                                         buildIfResult(
                                                            var0,
                                                            Ез.argument("sourceObjective", 3Ю.objective()),
                                                            var2,
                                                            var0x -> compareScores(var0x, (var0xx, var1x) -> var0xx > var1x)
                                                         )
                                                      )
                                                )
                                          ))
                                       .then(
                                          Ез.literal(">=")
                                             .then(
                                                Ез.argument("source", Ши.scoreHolder())
                                                   .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                                                   .then(
                                                      buildIfResult(
                                                         var0,
                                                         Ез.argument("sourceObjective", 3Ю.objective()),
                                                         var2,
                                                         var0x -> compareScores(var0x, (var0xx, var1x) -> var0xx >= var1x)
                                                      )
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("matches")
                                          .then(
                                             buildIfResult(
                                                var0, Ез.argument("range", ьН.intRange()), var2, var0x -> checkScore(var0x, ы2.getIntRange(var0x, "range"))
                                             )
                                          )
                                    )
                              )
                        )
                  ))
               .then(
                  Ез.literal("blocks")
                     .then(
                        Ез.argument("start", ам.blockPos())
                           .then(
                              Ез.argument("end", ам.blockPos())
                                 .then(
                                    ((RequiredArgumentBuilder)Ез.argument("destination", ам.blockPos())
                                          .then(buildIfBlocks(var0, Ез.literal("all"), var2, false)))
                                       .then(buildIfBlocks(var0, Ез.literal("masked"), var2, true))
                                 )
                           )
                     )
               ))
            .then(
               Ез.literal("entity")
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("entities", 弟O.entities())
                           .fork(var0, var1x -> checkIfMatches(var1x, var2, !弟O.getEntitiesAllowingNone(var1x, "entities").isEmpty())))
                        .executes(func_218834_a(var2, var0x -> 弟O.getEntitiesAllowingNone(var0x, "entities").size()))
                  )
            ))
         .then(
            Ез.literal("predicate")
               .then(
                  buildIfResult(
                     var0,
                     Ез.argument("predicate", ЖВ.resourceLocation()).suggests(field_229760_e_),
                     var2,
                     var0x -> func_229767_a_((Эп)var0x.getSource(), ЖВ.func_228259_c_(var0x, "predicate"))
                  )
               )
         );

      for (П4 var4 : 7в.field_218956_c) {
         var1.then(
            var4.createArgument(
               Ез.literal("data"),
               var3 -> var3.then(
                     ((RequiredArgumentBuilder)Ез.argument("path", Ль.nbtPath())
                           .fork(var0, var2xx -> checkIfMatches(var2xx, var2, func_218831_a(var4.createAccessor(var2xx), Ль.getNBTPath(var2xx, "path")) > 0)))
                        .executes(func_218834_a(var2, var1xx -> func_218831_a(var4.createAccessor(var1xx), Ль.getNBTPath(var1xx, "path"))))
                  )
            )
         );
      }

      return var1;
   }

   public static void register(CommandDispatcher var0) {
      LiteralCommandNode var1 = var0.register((LiteralArgumentBuilder)Ез.literal("execute").requires(var0x -> var0x.hasPermissionLevel(2)));
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                                   "execute"
                                                )
                                                .requires(var0x -> var0x.hasPermissionLevel(2)))
                                             .then(Ез.literal("run").redirect(var0.getRoot())))
                                          .then(makeIfCommand(var1, Ез.literal("if"), true)))
                                       .then(makeIfCommand(var1, Ез.literal("unless"), false)))
                                    .then(Ез.literal("as").then(Ез.argument("targets", 弟O.entities()).fork(var1, var0x -> {
                                       ArrayList var1x = Lists.newArrayList();

                                       for (ЪЮ var3 : 弟O.getEntitiesAllowingNone(var0x, "targets")) {
                                          var1x.add(((Эп)var0x.getSource()).withEntity(var3));
                                       }

                                       return var1x;
                                    }))))
                                 .then(Ез.literal("at").then(Ез.argument("targets", 弟O.entities()).fork(var1, var0x -> {
                                    ArrayList var1x = Lists.newArrayList();

                                    for (ЪЮ var3 : 弟O.getEntitiesAllowingNone(var0x, "targets")) {
                                       var1x.add(
                                          ((Эп)var0x.getSource()).withWorld((Oм)var3.world).withPos(var3.getPositionVec()).withRotation(var3.getPitchYaw())
                                       );
                                    }

                                    return var1x;
                                 }))))
                              .then(
                                 ((LiteralArgumentBuilder)Ез.literal("store").then(makeStoreSubcommand(var1, Ез.literal("result"), true)))
                                    .then(makeStoreSubcommand(var1, Ез.literal("success"), false))
                              ))
                           .then(
                              ((LiteralArgumentBuilder)Ез.literal("positioned")
                                    .then(
                                       Ез.argument("pos", РЖ.vec3())
                                          .redirect(var1, var0x -> ((Эп)var0x.getSource()).withPos(РЖ.getVec3(var0x, "pos")).withEntityAnchorType(Су$西.FEET))
                                    ))
                                 .then(Ез.literal("as").then(Ез.argument("targets", 弟O.entities()).fork(var1, var0x -> {
                                    ArrayList var1x = Lists.newArrayList();

                                    for (ЪЮ var3 : 弟O.getEntitiesAllowingNone(var0x, "targets")) {
                                       var1x.add(((Эп)var0x.getSource()).withPos(var3.getPositionVec()));
                                    }

                                    return var1x;
                                 })))
                           ))
                        .then(
                           ((LiteralArgumentBuilder)Ез.literal("rotated")
                                 .then(
                                    Ез.argument("rot", йк.rotation())
                                       .redirect(
                                          var1, var0x -> ((Эп)var0x.getSource()).withRotation(йк.getRotation(var0x, "rot").getRotation((Эп)var0x.getSource()))
                                       )
                                 ))
                              .then(Ез.literal("as").then(Ез.argument("targets", 弟O.entities()).fork(var1, var0x -> {
                                 ArrayList var1x = Lists.newArrayList();

                                 for (ЪЮ var3 : 弟O.getEntitiesAllowingNone(var0x, "targets")) {
                                    var1x.add(((Эп)var0x.getSource()).withRotation(var3.getPitchYaw()));
                                 }

                                 return var1x;
                              })))
                        ))
                     .then(
                        ((LiteralArgumentBuilder)Ез.literal("facing")
                              .then(
                                 Ез.literal("entity")
                                    .then(Ез.argument("targets", 弟O.entities()).then(Ез.argument("anchor", Су.entityAnchor()).fork(var1, var0x -> {
                                       ArrayList var1x = Lists.newArrayList();
                                       Су$西 var2 = Су.getEntityAnchor(var0x, "anchor");

                                       for (ЪЮ var4 : 弟O.getEntitiesAllowingNone(var0x, "targets")) {
                                          var1x.add(((Эп)var0x.getSource()).withRotation(var4, var2));
                                       }

                                       return var1x;
                                    })))
                              ))
                           .then(Ез.argument("pos", РЖ.vec3()).redirect(var1, var0x -> ((Эп)var0x.getSource()).withRotation(РЖ.getVec3(var0x, "pos"))))
                     ))
                  .then(
                     Ез.literal("align")
                        .then(
                           Ез.argument("axes", тя.swizzle())
                              .redirect(var1, var0x -> ((Эп)var0x.getSource()).withPos(((Эп)var0x.getSource()).getPos().align(тя.getSwizzle(var0x, "axes"))))
                        )
                  ))
               .then(
                  Ез.literal("anchored")
                     .then(
                        Ез.argument("anchor", Су.entityAnchor())
                           .redirect(var1, var0x -> ((Эп)var0x.getSource()).withEntityAnchorType(Су.getEntityAnchor(var0x, "anchor")))
                     )
               ))
            .then(
               Ез.literal("in")
                  .then(
                     Ез.argument("dimension", ф衣.getDimension())
                        .redirect(var1, var0x -> ((Эп)var0x.getSource()).withWorld(ф衣.getDimensionArgument(var0x, "dimension")))
                  )
            )
      );
   }

   private static Эп storeIntoScore(Эп var0, Collection var1, зI var2, boolean var3) {
      lп var4 = var0.getServer().getScoreboard();
      return var0.withResultConsumer((var4x, var5, var6) -> {
         for (String var8 : var1) {
            Пе var9 = var4.getOrCreateScore(var8, var2);
            int var10 = var3 ? var6 : (var5 ? 1 : 0);
            var9.setScorePoints(var10);
         }
      }, COMBINE_ON_RESULT_COMPLETE);
   }

   private static ArgumentBuilder buildIfBlocks(CommandNode var0, ArgumentBuilder var1, boolean var2, boolean var3) {
      return var1.fork(var0, var2x -> checkIfMatches(var2x, var2, countMatchingBlocks(var2x, var3).isPresent()))
         .executes(var2 ? var1x -> checkBlockCountIf(var1x, var3) : var1x -> checkBlockCountUnless(var1x, var3));
   }

   private static Command func_218834_a(boolean var0, ЩМ var1) {
      return var0 ? var1x -> {
         int var2 = var1.test(var1x);
         if (var2 > 0) {
            ((Эп)var1x.getSource()).sendFeedback(new йа("commands.execute.conditional.pass_count", var2), false);
            return var2;
         } else {
            throw TEST_FAILED.create();
         }
      } : var1x -> {
         int var2 = var1.test(var1x);
         if (var2 == 0) {
            ((Эп)var1x.getSource()).sendFeedback(new йа("commands.execute.conditional.pass"), false);
            return 1;
         } else {
            throw TEST_FAILED_COUNT.create(var2);
         }
      };
   }

   private static boolean checkScore(CommandContext var0, еу var1) {
      String var2 = Ши.getSingleScoreHolderNoObjectives(var0, "target");
      зI var3 = 3Ю.getObjective(var0, "targetObjective");
      lп var4 = ((Эп)var0.getSource()).getServer().getScoreboard();
      return !var4.entityHasObjective(var2, var3) ? false : var1.test(var4.getOrCreateScore(var2, var3).getScorePoints());
   }

   private static ArgumentBuilder makeStoreSubcommand(LiteralCommandNode var0, LiteralArgumentBuilder var1, boolean var2) {
      var1.then(
         Ез.literal("score")
            .then(
               Ез.argument("targets", Ши.scoreHolders())
                  .suggests(Ши.SUGGEST_ENTITY_SELECTOR)
                  .then(
                     Ез.argument("objective", 3Ю.objective())
                        .redirect(
                           var0, var1x -> storeIntoScore((Эп)var1x.getSource(), Ши.getScoreHolder(var1x, "targets"), 3Ю.getObjective(var1x, "objective"), var2)
                        )
                  )
            )
      );
      var1.then(
         Ез.literal("bossbar")
            .then(
               ((RequiredArgumentBuilder)Ез.argument("id", ЖВ.resourceLocation())
                     .suggests(Й衣.SUGGESTIONS_PROVIDER)
                     .then(Ез.literal("value").redirect(var0, var1x -> storeIntoBossbar((Эп)var1x.getSource(), Й衣.getBossbar(var1x), true, var2))))
                  .then(Ез.literal("max").redirect(var0, var1x -> storeIntoBossbar((Эп)var1x.getSource(), Й衣.getBossbar(var1x), false, var2)))
            )
      );

      for (П4 var4 : 7в.field_218955_b) {
         var4.createArgument(
            var1,
            var3 -> var3.then(
                  ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument(
                                       "path", Ль.nbtPath()
                                    )
                                    .then(
                                       Ез.literal("int")
                                          .then(
                                             Ез.argument("scale", DoubleArgumentType.doubleArg())
                                                .redirect(
                                                   var0,
                                                   var2xx -> storeIntoNBT(
                                                         (Эп)var2xx.getSource(),
                                                         var4.createAccessor(var2xx),
                                                         Ль.getNBTPath(var2xx, "path"),
                                                         var1xxx -> Йй.valueOf((int)((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale"))),
                                                         var2
                                                      )
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("float")
                                       .then(
                                          Ез.argument("scale", DoubleArgumentType.doubleArg())
                                             .redirect(
                                                var0,
                                                var2xx -> storeIntoNBT(
                                                      (Эп)var2xx.getSource(),
                                                      var4.createAccessor(var2xx),
                                                      Ль.getNBTPath(var2xx, "path"),
                                                      var1xxx -> нх.valueOf((float)((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale"))),
                                                      var2
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("short")
                                    .then(
                                       Ез.argument("scale", DoubleArgumentType.doubleArg())
                                          .redirect(
                                             var0,
                                             var2xx -> storeIntoNBT(
                                                   (Эп)var2xx.getSource(),
                                                   var4.createAccessor(var2xx),
                                                   Ль.getNBTPath(var2xx, "path"),
                                                   var1xxx -> Эж.valueOf((short)((int)((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale")))),
                                                   var2
                                                )
                                          )
                                    )
                              ))
                           .then(
                              Ез.literal("long")
                                 .then(
                                    Ез.argument("scale", DoubleArgumentType.doubleArg())
                                       .redirect(
                                          var0,
                                          var2xx -> storeIntoNBT(
                                                (Эп)var2xx.getSource(),
                                                var4.createAccessor(var2xx),
                                                Ль.getNBTPath(var2xx, "path"),
                                                var1xxx -> Ув.valueOf((long)((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale"))),
                                                var2
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("double")
                              .then(
                                 Ез.argument("scale", DoubleArgumentType.doubleArg())
                                    .redirect(
                                       var0,
                                       var2xx -> storeIntoNBT(
                                             (Эп)var2xx.getSource(),
                                             var4.createAccessor(var2xx),
                                             Ль.getNBTPath(var2xx, "path"),
                                             var1xxx -> РШ.valueOf((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale")),
                                             var2
                                          )
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("byte")
                           .then(
                              Ез.argument("scale", DoubleArgumentType.doubleArg())
                                 .redirect(
                                    var0,
                                    var2xx -> storeIntoNBT(
                                          (Эп)var2xx.getSource(),
                                          var4.createAccessor(var2xx),
                                          Ль.getNBTPath(var2xx, "path"),
                                          var1xxx -> фI.valueOf((byte)((int)((double)var1xxx * DoubleArgumentType.getDouble(var2xx, "scale")))),
                                          var2
                                       )
                                 )
                           )
                     )
               )
         );
      }

      return var1;
   }

   private static int checkBlockCountIf(CommandContext var0, boolean var1) {
      OptionalInt var2 = countMatchingBlocks(var0, var1);
      if (var2.isPresent()) {
         ((Эп)var0.getSource()).sendFeedback(new йа("commands.execute.conditional.pass_count", var2.getAsInt()), false);
         return var2.getAsInt();
      } else {
         throw TEST_FAILED.create();
      }
   }

   private static ArgumentBuilder buildIfResult(CommandNode var0, ArgumentBuilder var1, boolean var2, 2й var3) {
      return var1.fork(var0, var2x -> checkIfMatches(var2x, var2, var3.test(var2x))).executes(var2x -> {
         if (var2 == var3.test(var2x)) {
            ((Эп)var2x.getSource()).sendFeedback(new йа("commands.execute.conditional.pass"), false);
            return 1;
         } else {
            throw TEST_FAILED.create();
         }
      });
   }

   private static boolean func_229767_a_(Эп var0, _Ъ var1) {
      Oм var2 = var0.getWorld();
      9O$ж var3 = new 9O$ж(var2).withParameter(西т.field_237457_g_, var0.getPos()).withNullableParameter(西т.THIS_ENTITY, var0.getEntity());
      return var1.test(var3.build(0у.COMMAND));
   }

   public static void Ч弟() {
      TOO_MANY_BLOCKS = new Dynamic2CommandExceptionType((var0, var1) -> new йа("commands.execute.blocks.toobig", var0, var1));
      TEST_FAILED = new SimpleCommandExceptionType(new йа("commands.execute.conditional.fail"));
      TEST_FAILED_COUNT = new DynamicCommandExceptionType(var0 -> new йа("commands.execute.conditional.fail_count", var0));
      COMBINE_ON_RESULT_COMPLETE = (var0, var1) -> (var2, var3, var4) -> {
            var0.onCommandComplete(var2, var3, var4);
            var1.onCommandComplete(var2, var3, var4);
         };
      field_229760_e_ = (var0, var1) -> {
         Зl var2 = ((Эп)var0.getSource()).getServer().func_229736_aP_();
         return Фя.suggestIterable(var2.func_227513_a_(), var1);
      };
   }

   private static Эп storeIntoBossbar(Эп var0, 3З var1, boolean var2, boolean var3) {
      return var0.withResultConsumer((var3x, var4, var5) -> {
         int var6 = var3 ? var5 : (var4 ? 1 : 0);
         if (var2) {
            var1.setValue(var6);
         } else {
            var1.setMax(var6);
         }
      }, COMBINE_ON_RESULT_COMPLETE);
   }

   private static int checkBlockCountUnless(CommandContext var0, boolean var1) {
      OptionalInt var2 = countMatchingBlocks(var0, var1);
      if (var2.isPresent()) {
         throw TEST_FAILED_COUNT.create(var2.getAsInt());
      } else {
         ((Эп)var0.getSource()).sendFeedback(new йа("commands.execute.conditional.pass"), false);
         return 1;
      }
   }

   private static OptionalInt countMatchingBlocks(CommandContext var0, boolean var1) {
      return countMatchingBlocks(
         ((Эп)var0.getSource()).getWorld(),
         ам.getLoadedBlockPos(var0, "start"),
         ам.getLoadedBlockPos(var0, "end"),
         ам.getLoadedBlockPos(var0, "destination"),
         var1
      );
   }
}
