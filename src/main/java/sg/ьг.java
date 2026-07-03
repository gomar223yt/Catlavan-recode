package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Locale;
import java.util.function.Predicate;

public class ьг implements Predicate {
   SimpleCommandExceptionType WARNING_TIME_NO_CHANGE;
   SimpleCommandExceptionType SIZE_NO_CHANGE;
   SimpleCommandExceptionType SIZE_TOO_SMALL;
   SimpleCommandExceptionType SIZE_TOO_BIG;
   SimpleCommandExceptionType CENTER_NO_CHANGE;
   SimpleCommandExceptionType WARNING_DISTANCE_NO_CHANGE;
   SimpleCommandExceptionType DAMAGE_BUFFER_NO_CHANGE;
   SimpleCommandExceptionType DAMAGE_AMOUNT_NO_CHANGE;

   private static int getSize(Эп var0) {
      double var1 = var0.getWorld().getWorldBorder().getDiameter();
      var0.sendFeedback(new йа("commands.worldborder.get", String.format(Locale.ROOT, "%.0f", var1)), false);
      return УХ.floor(var1 + 0.5);
   }

   private static int setWarningTime(Эп var0, int var1) {
      пг var2 = var0.getWorld().getWorldBorder();
      if (var2.getWarningTime() == var1) {
         throw WARNING_TIME_NO_CHANGE.create();
      } else {
         var2.setWarningTime(var1);
         var0.sendFeedback(new йа("commands.worldborder.warning.time.success", var1), true);
         return var1;
      }
   }

   private static int setSize(Эп var0, double var1, long var3) {
      пг var5 = var0.getWorld().getWorldBorder();
      double var6 = var5.getDiameter();
      if (var6 == var1) {
         throw SIZE_NO_CHANGE.create();
      } else if (var1 < 1.0) {
         throw SIZE_TOO_SMALL.create();
      } else if (var1 > 6.0E7) {
         throw SIZE_TOO_BIG.create();
      } else {
         if (var3 > 0L) {
            var5.setTransition(var6, var1, var3);
            if (var1 > var6) {
               var0.sendFeedback(new йа("commands.worldborder.set.grow", String.format(Locale.ROOT, "%.1f", var1), Long.toString(var3 / 1000L)), true);
            } else {
               var0.sendFeedback(new йа("commands.worldborder.set.shrink", String.format(Locale.ROOT, "%.1f", var1), Long.toString(var3 / 1000L)), true);
            }
         } else {
            var5.setTransition(var1);
            var0.sendFeedback(new йа("commands.worldborder.set.immediate", String.format(Locale.ROOT, "%.1f", var1)), true);
         }

         return (int)(var1 - var6);
      }
   }

   public static void Г弟() {
      CENTER_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.center.failed"));
      SIZE_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.set.failed.nochange"));
      SIZE_TOO_SMALL = new SimpleCommandExceptionType(new йа("commands.worldborder.set.failed.small."));
      SIZE_TOO_BIG = new SimpleCommandExceptionType(new йа("commands.worldborder.set.failed.big."));
      WARNING_TIME_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.warning.time.failed"));
      WARNING_DISTANCE_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.warning.distance.failed"));
      DAMAGE_BUFFER_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.damage.buffer.failed"));
      DAMAGE_AMOUNT_NO_CHANGE = new SimpleCommandExceptionType(new йа("commands.worldborder.damage.amount.failed"));
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal(
                                 "worldborder"
                              )
                              .requires(var0x -> var0x.hasPermissionLevel(2)))
                           .then(
                              Ез.literal("add")
                                 .then(
                                    ((RequiredArgumentBuilder)Ез.argument("distance", FloatArgumentType.floatArg(-6.0E7F, 6.0E7F))
                                          .executes(
                                             var0x -> setSize(
                                                   (Эп)var0x.getSource(),
                                                   ((Эп)var0x.getSource()).getWorld().getWorldBorder().getDiameter()
                                                      + (double)FloatArgumentType.getFloat(var0x, "distance"),
                                                   0L
                                                )
                                          ))
                                       .then(
                                          Ез.argument("time", IntegerArgumentType.integer(0))
                                             .executes(
                                                var0x -> setSize(
                                                      (Эп)var0x.getSource(),
                                                      ((Эп)var0x.getSource()).getWorld().getWorldBorder().getDiameter()
                                                         + (double)FloatArgumentType.getFloat(var0x, "distance"),
                                                      ((Эп)var0x.getSource()).getWorld().getWorldBorder().getTimeUntilTarget()
                                                         + (long)IntegerArgumentType.getInteger(var0x, "time") * 1000L
                                                   )
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.literal("set")
                              .then(
                                 ((RequiredArgumentBuilder)Ез.argument("distance", FloatArgumentType.floatArg(-6.0E7F, 6.0E7F))
                                       .executes(var0x -> setSize((Эп)var0x.getSource(), (double)FloatArgumentType.getFloat(var0x, "distance"), 0L)))
                                    .then(
                                       Ез.argument("time", IntegerArgumentType.integer(0))
                                          .executes(
                                             var0x -> setSize(
                                                   (Эп)var0x.getSource(),
                                                   (double)FloatArgumentType.getFloat(var0x, "distance"),
                                                   (long)IntegerArgumentType.getInteger(var0x, "time") * 1000L
                                                )
                                          )
                                    )
                              )
                        ))
                     .then(
                        Ез.literal("center").then(Ез.argument("pos", 1Ю.vec2()).executes(var0x -> setCenter((Эп)var0x.getSource(), 1Ю.getVec2f(var0x, "pos"))))
                     ))
                  .then(
                     ((LiteralArgumentBuilder)Ез.literal("damage")
                           .then(
                              Ез.literal("amount")
                                 .then(
                                    Ез.argument("damagePerBlock", FloatArgumentType.floatArg(0.0F))
                                       .executes(var0x -> setDamageAmount((Эп)var0x.getSource(), FloatArgumentType.getFloat(var0x, "damagePerBlock")))
                                 )
                           ))
                        .then(
                           Ез.literal("buffer")
                              .then(
                                 Ез.argument("distance", FloatArgumentType.floatArg(0.0F))
                                    .executes(var0x -> setDamageBuffer((Эп)var0x.getSource(), FloatArgumentType.getFloat(var0x, "distance")))
                              )
                        )
                  ))
               .then(Ез.literal("get").executes(var0x -> getSize((Эп)var0x.getSource()))))
            .then(
               ((LiteralArgumentBuilder)Ез.literal("warning")
                     .then(
                        Ез.literal("distance")
                           .then(
                              Ез.argument("distance", IntegerArgumentType.integer(0))
                                 .executes(var0x -> setWarningDistance((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "distance")))
                           )
                     ))
                  .then(
                     Ез.literal("time")
                        .then(
                           Ез.argument("time", IntegerArgumentType.integer(0))
                              .executes(var0x -> setWarningTime((Эп)var0x.getSource(), IntegerArgumentType.getInteger(var0x, "time")))
                        )
                  )
            )
      );
   }

   private static int setDamageBuffer(Эп var0, float var1) {
      пг var2 = var0.getWorld().getWorldBorder();
      if (var2.getDamageBuffer() == (double)var1) {
         throw DAMAGE_BUFFER_NO_CHANGE.create();
      } else {
         var2.setDamageBuffer((double)var1);
         var0.sendFeedback(new йа("commands.worldborder.damage.buffer.success", String.format(Locale.ROOT, "%.2f", var1)), true);
         return (int)var1;
      }
   }

   private static int setDamageAmount(Эп var0, float var1) {
      пг var2 = var0.getWorld().getWorldBorder();
      if (var2.getDamagePerBlock() == (double)var1) {
         throw DAMAGE_AMOUNT_NO_CHANGE.create();
      } else {
         var2.setDamagePerBlock((double)var1);
         var0.sendFeedback(new йа("commands.worldborder.damage.amount.success", String.format(Locale.ROOT, "%.2f", var1)), true);
         return (int)var1;
      }
   }

   private static int setCenter(Эп var0, 衣х var1) {
      пг var2 = var0.getWorld().getWorldBorder();
      if (var2.getCenterX() == (double)var1.x && var2.getCenterZ() == (double)var1.y) {
         throw CENTER_NO_CHANGE.create();
      } else {
         var2.setCenter((double)var1.x, (double)var1.y);
         var0.sendFeedback(new йа("commands.worldborder.center.success", String.format(Locale.ROOT, "%.2f", var1.x), String.format("%.2f", var1.y)), true);
         return 0;
      }
   }

   private static int setWarningDistance(Эп var0, int var1) {
      пг var2 = var0.getWorld().getWorldBorder();
      if (var2.getWarningDistance() == var1) {
         throw WARNING_DISTANCE_NO_CHANGE.create();
      } else {
         var2.setWarningDistance(var1);
         var0.sendFeedback(new йа("commands.worldborder.warning.distance.success", var1), true);
         return var1;
      }
   }
}
