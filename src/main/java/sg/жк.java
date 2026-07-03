package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.Dynamic4CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic4CommandExceptionType.Function;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;

public class жк implements Function {
   Dynamic4CommandExceptionType SPREAD_TEAMS_FAILED;
   Dynamic4CommandExceptionType SPREAD_ENTITIES_FAILED;

   public static void O1() {
      SPREAD_TEAMS_FAILED = new Dynamic4CommandExceptionType((var0, var1, var2, var3) -> new йа("commands.spreadplayers.failed.teams", var0, var1, var2, var3));
      SPREAD_ENTITIES_FAILED = new Dynamic4CommandExceptionType(
         (var0, var1, var2, var3) -> new йа("commands.spreadplayers.failed.entities", var0, var1, var2, var3)
      );
   }

   private static double func_241072_a_(Collection var0, Oм var1, Iб[] var2, int var3, boolean var4) {
      double var5 = 0.0;
      int var7 = 0;
      HashMap var8 = Maps.newHashMap();

      for (ЪЮ var10 : var0) {
         Iб var11;
         if (var4) {
            ъА var12 = var10 instanceof М3 ? var10.getTeam() : null;
            if (!var8.containsKey(var12)) {
               var8.put(var12, var2[var7++]);
            }

            var11 = (Iб)var8.get(var12);
         } else {
            var11 = var2[var7++];
         }

         var10.teleportKeepLoaded((double)УХ.floor(var11.x) + 0.5, (double)var11.getHighestNonAirBlock(var1, var3), (double)УХ.floor(var11.z) + 0.5);
         double var20 = Double.MAX_VALUE;

         for (Iб var17 : var2) {
            if (var11 != var17) {
               double var18 = var11.getDistance(var17);
               var20 = Math.min(var18, var20);
            }
         }

         var5 += var20;
      }

      return var0.size() < 2 ? 0.0 : var5 / (double)var0.size();
   }

   private static void func_241071_a_(
      衣х var0, double var1, Oм var3, Random var4, double var5, double var7, double var9, double var11, int var13, Iб[] var14, boolean var15
   ) {
      boolean var16 = true;
      double var17 = Float.MAX_VALUE;

      int var19;
      for (var19 = 0; var19 < 10000 && var16; var19++) {
         var16 = false;
         var17 = Float.MAX_VALUE;

         for (int var20 = 0; var20 < var14.length; var20++) {
            Iб var21 = var14[var20];
            int var22 = 0;
            Iб var23 = new Iб();

            for (int var24 = 0; var24 < var14.length; var24++) {
               if (var20 != var24) {
                  Iб var25 = var14[var24];
                  double var26 = var21.getDistance(var25);
                  var17 = Math.min(var26, var17);
                  if (var26 < var1) {
                     var22++;
                     var23.x = var23.x + (var25.x - var21.x);
                     var23.z = var23.z + (var25.z - var21.z);
                  }
               }
            }

            if (var22 > 0) {
               var23.x /= (double)var22;
               var23.z /= (double)var22;
               double var32 = (double)var23.getMagnitude();
               if (var32 > 0.0) {
                  var23.normalize();
                  var21.subtract(var23);
               } else {
                  var21.computeCoords(var4, var5, var7, var9, var11);
               }

               var16 = true;
            }

            if (var21.clampWithinRange(var5, var7, var9, var11)) {
               var16 = true;
            }
         }

         if (!var16) {
            for (Iб var31 : var14) {
               if (!var31.func_241074_b_(var3, var13)) {
                  var31.computeCoords(var4, var5, var7, var9, var11);
                  var16 = true;
               }
            }
         }
      }

      if (var17 == Float.MAX_VALUE) {
         var17 = 0.0;
      }

      if (var19 >= 10000) {
         if (var15) {
            throw SPREAD_TEAMS_FAILED.create(var14.length, var0.x, var0.y, String.format(Locale.ROOT, "%.2f", var17));
         } else {
            throw SPREAD_ENTITIES_FAILED.create(var14.length, var0.x, var0.y, String.format(Locale.ROOT, "%.2f", var17));
         }
      }
   }

   private static Iб[] getPositions(Random var0, int var1, double var2, double var4, double var6, double var8) {
      Iб[] var10 = new Iб[var1];

      for (int var11 = 0; var11 < var10.length; var11++) {
         Iб var12 = new Iб();
         var12.computeCoords(var0, var2, var4, var6, var8);
         var10[var11] = var12;
      }

      return var10;
   }

   private static int getNumberOfTeams(Collection var0) {
      HashSet var1 = Sets.newHashSet();

      for (ЪЮ var3 : var0) {
         if (var3 instanceof М3) {
            var1.add(var3.getTeam());
         } else {
            var1.add((ъА)null);
         }
      }

      return var1.size();
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("spreadplayers").requires(var0x -> var0x.hasPermissionLevel(2)))
            .then(
               Ез.argument("center", 1Ю.vec2())
                  .then(
                     Ез.argument("spreadDistance", FloatArgumentType.floatArg(0.0F))
                        .then(
                           ((RequiredArgumentBuilder)Ез.argument("maxRange", FloatArgumentType.floatArg(1.0F))
                                 .then(
                                    Ез.argument("respectTeams", BoolArgumentType.bool())
                                       .then(
                                          Ез.argument("targets", 弟O.entities())
                                             .executes(
                                                var0x -> func_241070_a_(
                                                      (Эп)var0x.getSource(),
                                                      1Ю.getVec2f(var0x, "center"),
                                                      FloatArgumentType.getFloat(var0x, "spreadDistance"),
                                                      FloatArgumentType.getFloat(var0x, "maxRange"),
                                                      256,
                                                      BoolArgumentType.getBool(var0x, "respectTeams"),
                                                      弟O.getEntities(var0x, "targets")
                                                   )
                                             )
                                       )
                                 ))
                              .then(
                                 Ез.literal("under")
                                    .then(
                                       Ез.argument("maxHeight", IntegerArgumentType.integer(0))
                                          .then(
                                             Ез.argument("respectTeams", BoolArgumentType.bool())
                                                .then(
                                                   Ез.argument("targets", 弟O.entities())
                                                      .executes(
                                                         var0x -> func_241070_a_(
                                                               (Эп)var0x.getSource(),
                                                               1Ю.getVec2f(var0x, "center"),
                                                               FloatArgumentType.getFloat(var0x, "spreadDistance"),
                                                               FloatArgumentType.getFloat(var0x, "maxRange"),
                                                               IntegerArgumentType.getInteger(var0x, "maxHeight"),
                                                               BoolArgumentType.getBool(var0x, "respectTeams"),
                                                               弟O.getEntities(var0x, "targets")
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

   private static int func_241070_a_(Эп var0, 衣х var1, float var2, float var3, int var4, boolean var5, Collection var6) {
      Random var7 = new Random();
      double var8 = (double)(var1.x - var3);
      double var10 = (double)(var1.y - var3);
      double var12 = (double)(var1.x + var3);
      double var14 = (double)(var1.y + var3);
      Iб[] var16 = getPositions(var7, var5 ? getNumberOfTeams(var6) : var6.size(), var8, var10, var12, var14);
      func_241071_a_(var1, (double)var2, var0.getWorld(), var7, var8, var10, var12, var14, var4, var16, var5);
      double var17 = func_241072_a_(var6, var0.getWorld(), var16, var4, var5);
      var0.sendFeedback(
         new йа("commands.spreadplayers.success." + (var5 ? "teams" : "entities"), var16.length, var1.x, var1.y, String.format(Locale.ROOT, "%.2f", var17)),
         true
      );
      return var16.length;
   }
}
