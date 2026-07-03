package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.Collection;
import java.util.function.Predicate;

public class 衣в implements Predicate {
   SimpleCommandExceptionType GIVE_FAILED_EXCEPTION;
   SimpleCommandExceptionType CLEAR_EVERYTHING_FAILED_EXCEPTION;
   SimpleCommandExceptionType CLEAR_SPECIFIC_FAILED_EXCEPTION;

   private static int addEffect(Эп var0, Collection var1, lЭ var2, Integer var3, int var4, boolean var5) {
      int var6 = 0;
      int var7;
      if (var3 != null) {
         if (var2.isInstant()) {
            var7 = var3;
         } else {
            var7 = var3 * 20;
         }
      } else if (var2.isInstant()) {
         var7 = 1;
      } else {
         var7 = 600;
      }

      for (ЪЮ var9 : var1) {
         if (var9 instanceof ск) {
            хЛ var10 = new хЛ(var2, var7, var4, false, var5);
            if (((ск)var9).addPotionEffect(var10)) {
               var6++;
            }
         }
      }

      if (var6 == 0) {
         throw GIVE_FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(
               new йа("commands.effect.give.success.single", var2.getDisplayName(), ((ЪЮ)var1.iterator().next()).getDisplayName(), var7 / 20), true
            );
         } else {
            var0.sendFeedback(new йа("commands.effect.give.success.multiple", var2.getDisplayName(), var1.size(), var7 / 20), true);
         }

         return var6;
      }
   }

   public static void register(CommandDispatcher var0) {
      var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("effect").requires(var0x -> var0x.hasPermissionLevel(2)))
               .then(
                  ((LiteralArgumentBuilder)Ез.literal("clear")
                        .executes(var0x -> clearAllEffects((Эп)var0x.getSource(), ImmutableList.of(((Эп)var0x.getSource()).assertIsEntity()))))
                     .then(
                        ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.entities())
                              .executes(var0x -> clearAllEffects((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"))))
                           .then(
                              Ез.argument("effect", иЕ.mobEffect())
                                 .executes(var0x -> clearEffect((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), иЕ.getMobEffect(var0x, "effect")))
                           )
                     )
               ))
            .then(
               Ез.literal("give")
                  .then(
                     Ез.argument("targets", 弟O.entities())
                        .then(
                           ((RequiredArgumentBuilder)Ез.argument("effect", иЕ.mobEffect())
                                 .executes(
                                    var0x -> addEffect(
                                          (Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), иЕ.getMobEffect(var0x, "effect"), (Integer)null, 0, true
                                       )
                                 ))
                              .then(
                                 ((RequiredArgumentBuilder)Ез.argument("seconds", IntegerArgumentType.integer(1, 1000000))
                                       .executes(
                                          var0x -> addEffect(
                                                (Эп)var0x.getSource(),
                                                弟O.getEntities(var0x, "targets"),
                                                иЕ.getMobEffect(var0x, "effect"),
                                                IntegerArgumentType.getInteger(var0x, "seconds"),
                                                0,
                                                true
                                             )
                                       ))
                                    .then(
                                       ((RequiredArgumentBuilder)Ез.argument("amplifier", IntegerArgumentType.integer(0, 255))
                                             .executes(
                                                var0x -> addEffect(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getEntities(var0x, "targets"),
                                                      иЕ.getMobEffect(var0x, "effect"),
                                                      IntegerArgumentType.getInteger(var0x, "seconds"),
                                                      IntegerArgumentType.getInteger(var0x, "amplifier"),
                                                      true
                                                   )
                                             ))
                                          .then(
                                             Ез.argument("hideParticles", BoolArgumentType.bool())
                                                .executes(
                                                   var0x -> addEffect(
                                                         (Эп)var0x.getSource(),
                                                         弟O.getEntities(var0x, "targets"),
                                                         иЕ.getMobEffect(var0x, "effect"),
                                                         IntegerArgumentType.getInteger(var0x, "seconds"),
                                                         IntegerArgumentType.getInteger(var0x, "amplifier"),
                                                         !BoolArgumentType.getBool(var0x, "hideParticles")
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

   public static void эБ() {
      GIVE_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.effect.give.failed"));
      CLEAR_EVERYTHING_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.effect.clear.everything.failed"));
      CLEAR_SPECIFIC_FAILED_EXCEPTION = new SimpleCommandExceptionType(new йа("commands.effect.clear.specific.failed"));
   }

   private static int clearEffect(Эп var0, Collection var1, lЭ var2) {
      int var3 = 0;

      for (ЪЮ var5 : var1) {
         if (var5 instanceof ск && ((ск)var5).removePotionEffect(var2)) {
            var3++;
         }
      }

      if (var3 == 0) {
         throw CLEAR_SPECIFIC_FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(
               new йа("commands.effect.clear.specific.success.single", var2.getDisplayName(), ((ЪЮ)var1.iterator().next()).getDisplayName()), true
            );
         } else {
            var0.sendFeedback(new йа("commands.effect.clear.specific.success.multiple", var2.getDisplayName(), var1.size()), true);
         }

         return var3;
      }
   }

   private static int clearAllEffects(Эп var0, Collection var1) {
      int var2 = 0;

      for (ЪЮ var4 : var1) {
         if (var4 instanceof ск && ((ск)var4).clearActivePotions()) {
            var2++;
         }
      }

      if (var2 == 0) {
         throw CLEAR_EVERYTHING_FAILED_EXCEPTION.create();
      } else {
         if (var1.size() == 1) {
            var0.sendFeedback(new йа("commands.effect.clear.everything.success.single", ((ЪЮ)var1.iterator().next()).getDisplayName()), true);
         } else {
            var0.sendFeedback(new йа("commands.effect.clear.everything.success.multiple", var1.size()), true);
         }

         return var2;
      }
   }
}
