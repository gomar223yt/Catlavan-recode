package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collection;
import java.util.function.Predicate;

public class ВШ implements Predicate {
   SimpleCommandExceptionType SET_POINTS_INVALID_EXCEPTION;

   private static int queryExperience(Эп var0, ГЕ var1, Г3 var2) {
      int var3 = var2.xpGetter.applyAsInt(var1);
      var0.sendFeedback(new йа("commands.experience.query." + var2.name, var1.getDisplayName(), var3), false);
      return var3;
   }

   private static int addExperience(Эп var0, Collection var1, int var2, Г3 var3) {
      for (ГЕ var5 : var1) {
         var3.xpAdder.accept(var5, var2);
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.experience.add." + var3.name + ".success.single", var2, ((ГЕ)var1.iterator().next()).getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.experience.add." + var3.name + ".success.multiple", var2, var1.size()), true);
      }

      return var1.size();
   }

   private static int setExperience(Эп var0, Collection var1, int var2, Г3 var3) {
      int var4 = 0;

      for (ГЕ var6 : var1) {
         if (var3.xpSetter.test(var6, var2)) {
            var4++;
         }
      }

      if (var4 == 0) {
         throw SET_POINTS_INVALID_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.experience.set." + var3.name + ".success.single", var2, ((ГЕ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.experience.set." + var3.name + ".success.multiple", var2, var1.size()), true);
         }

         return var1.size();
      }
   }

   public static void Тх() {
      SET_POINTS_INVALID_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.experience.set.points.invalid"));
   }

   public static void register(CommandDispatcher var0) {
      LiteralCommandNode var1 = var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("experience")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     Ез.literal("add")
                        .then(
                           Ез.argument("targets", 弟O.players())
                              .then(
                                 ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("amount", IntegerArgumentType.integer())
                                          .executes(
                                             var0x -> addExperience(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   IntegerArgumentType.getInteger(var0x, "amount"),
                                                   Г3.POINTS
                                                )
                                          ))
                                       .then(
                                          Ез.literal("points")
                                             .executes(
                                                var0x -> addExperience(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getPlayers(var0x, "targets"),
                                                      IntegerArgumentType.getInteger(var0x, "amount"),
                                                      Г3.POINTS
                                                   )
                                             )
                                       ))
                                    .then(
                                       Ез.literal("levels")
                                          .executes(
                                             var0x -> addExperience(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   IntegerArgumentType.getInteger(var0x, "amount"),
                                                   Г3.LEVELS
                                                )
                                          )
                                    )
                              )
                        )
                  ))
               .then(
                  Ез.literal("set")
                     .then(
                        Ез.argument("targets", 弟O.players())
                           .then(
                              ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("amount", IntegerArgumentType.integer(0))
                                       .executes(
                                          var0x -> setExperience(
                                                (Эп)var0x.getSource(),
                                                弟O.getPlayers(var0x, "targets"),
                                                IntegerArgumentType.getInteger(var0x, "amount"),
                                                Г3.POINTS
                                             )
                                       ))
                                    .then(
                                       Ез.literal("points")
                                          .executes(
                                             var0x -> setExperience(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getPlayers(var0x, "targets"),
                                                   IntegerArgumentType.getInteger(var0x, "amount"),
                                                   Г3.POINTS
                                                )
                                          )
                                    ))
                                 .then(
                                    Ез.literal("levels")
                                       .executes(
                                          var0x -> setExperience(
                                                (Эп)var0x.getSource(),
                                                弟O.getPlayers(var0x, "targets"),
                                                IntegerArgumentType.getInteger(var0x, "amount"),
                                                Г3.LEVELS
                                             )
                                       )
                                 )
                           )
                     )
               ))
            .then(
               Ез.literal("query")
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.player())
                           .then(Ез.literal("points").executes(var0x -> queryExperience((Эп)var0x.getSource(), 弟O.getPlayer(var0x, "targets"), Г3.POINTS))))
                        .then(Ез.literal("levels").executes(var0x -> queryExperience((Эп)var0x.getSource(), 弟O.getPlayer(var0x, "targets"), Г3.LEVELS)))
                  )
            )
      );
      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("xp").requires(var0x -> var0x.hasPermissionLevel(2))).redirect(var1));
   }
}
