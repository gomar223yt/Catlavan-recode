package sg;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import java.util.function.Predicate;

public class ХЬ implements Predicate {
   SimpleCommandExceptionType field_241077_a_;

   public static void ЯИ() {
      field_241077_a_ = new SimpleCommandExceptionType(new йа("commands.teleport.invalidPosition"));
   }

   private static void teleport(Эп var0, ЪЮ var1, Oм var2, double var3, double var5, double var7, Set var9, float var10, float var11, ВЫ var12) {
      цМ var13 = new цМ(var3, var5, var7);
      if (!Вг.isInvalidPosition(var13)) {
         throw field_241077_a_.create();
      } else {
         if (var1 instanceof ГЕ) {
            ъС var14 = new ъС(new цМ(var3, var5, var7));
            var2.getChunkProvider().registerTicket(бв.POST_TELEPORT, var14, 1, var1.getEntityId());
            var1.stopRiding();
            if (((ГЕ)var1).isSleeping()) {
               ((ГЕ)var1).stopSleepInBed(true, true);
            }

            if (var2 == var1.world) {
               ((ГЕ)var1).connection.setPlayerLocation(var3, var5, var7, var10, var11, var9);
            } else {
               ((ГЕ)var1).teleport(var2, var3, var5, var7, var10, var11);
            }

            var1.setRotationYawHead(var10);
         } else {
            float var17 = УХ.wrapDegrees(var10);
            float var15 = УХ.wrapDegrees(var11);
            var15 = УХ.clamp(var15, -90.0F, 90.0F);
            if (var2 == var1.world) {
               var1.setLocationAndAngles(var3, var5, var7, var17, var15);
               var1.setRotationYawHead(var17);
            } else {
               var1.detach();
               ЪЮ var16 = var1;
               var1 = var1.getType().create(var2);
               if (var1 == null) {
                  return;
               }

               var1.copyDataFromOld(var16);
               var1.setLocationAndAngles(var3, var5, var7, var17, var15);
               var1.setRotationYawHead(var17);
               var2.addFromAnotherDimension(var1);
               var16.removed = true;
            }
         }

         if (var12 != null) {
            var12.updateLook(var0, var1);
         }

         if (!(var1 instanceof ск) || !((ск)var1).isElytraFlying()) {
            var1.setMotion(var1.getMotion().mul(1.0, 0.0, 1.0));
            var1.setOnGround(true);
         }

         if (var1 instanceof Гл) {
            ((Гл)var1).getNavigator().clearPath();
         }
      }
   }

   private static int teleportToEntity(Эп var0, Collection var1, ЪЮ var2) {
      for (ЪЮ var4 : var1) {
         teleport(
            var0,
            var4,
            (Oм)var2.world,
            var2.getPosX(),
            var2.getPosY(),
            var2.getPosZ(),
            EnumSet.noneOf(а0.class),
            var2.rotationYaw,
            var2.rotationPitch,
            (ВЫ)null
         );
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.teleport.success.entity.single", ((ЪЮ)var1.iterator().next()).getDisplayName(), var2.getDisplayName()), true);
      } else {
         var0.sendFeedback(new йа("commands.teleport.success.entity.multiple", var1.size(), var2.getDisplayName()), true);
      }

      return var1.size();
   }

   private static int teleportToPos(Эп var0, Collection var1, Oм var2, и2 var3, и2 var4, ВЫ var5) {
      Ды var6 = var3.getPosition(var0);
      衣х var7 = var4 == null ? null : var4.getRotation(var0);
      EnumSet var8 = EnumSet.noneOf(а0.class);
      if (var3.isXRelative()) {
         var8.add(а0.X);
      }

      if (var3.isYRelative()) {
         var8.add(а0.Y);
      }

      if (var3.isZRelative()) {
         var8.add(а0.Z);
      }

      if (var4 == null) {
         var8.add(а0.X_ROT);
         var8.add(а0.Y_ROT);
      } else {
         if (var4.isXRelative()) {
            var8.add(а0.X_ROT);
         }

         if (var4.isYRelative()) {
            var8.add(а0.Y_ROT);
         }
      }

      for (ЪЮ var10 : var1) {
         if (var4 == null) {
            teleport(var0, var10, var2, var6.x, var6.y, var6.z, var8, var10.rotationYaw, var10.rotationPitch, var5);
         } else {
            teleport(var0, var10, var2, var6.x, var6.y, var6.z, var8, var7.y, var7.x, var5);
         }
      }

      if (var1.size() == 1) {
         var0.sendFeedback(new йа("commands.teleport.success.location.single", ((ЪЮ)var1.iterator().next()).getDisplayName(), var6.x, var6.y, var6.z), true);
      } else {
         var0.sendFeedback(new йа("commands.teleport.success.location.multiple", var1.size(), var6.x, var6.y, var6.z), true);
      }

      return var1.size();
   }

   public static void register(CommandDispatcher var0) {
      LiteralCommandNode var1 = var0.register(
         (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("teleport")
                     .requires(var0x -> var0x.hasPermissionLevel(2)))
                  .then(
                     ((RequiredArgumentBuilder)Ез.argument("targets", 弟O.entities())
                           .then(
                              ((RequiredArgumentBuilder)((RequiredArgumentBuilder)Ез.argument("location", РЖ.vec3())
                                       .executes(
                                          var0x -> teleportToPos(
                                                (Эп)var0x.getSource(),
                                                弟O.getEntities(var0x, "targets"),
                                                ((Эп)var0x.getSource()).getWorld(),
                                                РЖ.getLocation(var0x, "location"),
                                                (и2)null,
                                                (ВЫ)null
                                             )
                                       ))
                                    .then(
                                       Ез.argument("rotation", йк.rotation())
                                          .executes(
                                             var0x -> teleportToPos(
                                                   (Эп)var0x.getSource(),
                                                   弟O.getEntities(var0x, "targets"),
                                                   ((Эп)var0x.getSource()).getWorld(),
                                                   РЖ.getLocation(var0x, "location"),
                                                   йк.getRotation(var0x, "rotation"),
                                                   (ВЫ)null
                                                )
                                          )
                                    ))
                                 .then(
                                    ((LiteralArgumentBuilder)Ез.literal("facing")
                                          .then(
                                             Ез.literal("entity")
                                                .then(
                                                   ((RequiredArgumentBuilder)Ез.argument("facingEntity", 弟O.entity())
                                                         .executes(
                                                            var0x -> teleportToPos(
                                                                  (Эп)var0x.getSource(),
                                                                  弟O.getEntities(var0x, "targets"),
                                                                  ((Эп)var0x.getSource()).getWorld(),
                                                                  РЖ.getLocation(var0x, "location"),
                                                                  (и2)null,
                                                                  new ВЫ(弟O.getEntity(var0x, "facingEntity"), Су$西.FEET)
                                                               )
                                                         ))
                                                      .then(
                                                         Ез.argument("facingAnchor", Су.entityAnchor())
                                                            .executes(
                                                               var0x -> teleportToPos(
                                                                     (Эп)var0x.getSource(),
                                                                     弟O.getEntities(var0x, "targets"),
                                                                     ((Эп)var0x.getSource()).getWorld(),
                                                                     РЖ.getLocation(var0x, "location"),
                                                                     (и2)null,
                                                                     new ВЫ(弟O.getEntity(var0x, "facingEntity"), Су.getEntityAnchor(var0x, "facingAnchor"))
                                                                  )
                                                            )
                                                      )
                                                )
                                          ))
                                       .then(
                                          Ез.argument("facingLocation", РЖ.vec3())
                                             .executes(
                                                var0x -> teleportToPos(
                                                      (Эп)var0x.getSource(),
                                                      弟O.getEntities(var0x, "targets"),
                                                      ((Эп)var0x.getSource()).getWorld(),
                                                      РЖ.getLocation(var0x, "location"),
                                                      (и2)null,
                                                      new ВЫ(РЖ.getVec3(var0x, "facingLocation"))
                                                   )
                                             )
                                       )
                                 )
                           ))
                        .then(
                           Ез.argument("destination", 弟O.entity())
                              .executes(var0x -> teleportToEntity((Эп)var0x.getSource(), 弟O.getEntities(var0x, "targets"), 弟O.getEntity(var0x, "destination")))
                        )
                  ))
               .then(
                  Ез.argument("location", РЖ.vec3())
                     .executes(
                        var0x -> teleportToPos(
                              (Эп)var0x.getSource(),
                              Collections.singleton(((Эп)var0x.getSource()).assertIsEntity()),
                              ((Эп)var0x.getSource()).getWorld(),
                              РЖ.getLocation(var0x, "location"),
                              西А.current(),
                              (ВЫ)null
                           )
                     )
               ))
            .then(
               Ез.argument("destination", 弟O.entity())
                  .executes(
                     var0x -> teleportToEntity(
                           (Эп)var0x.getSource(), Collections.singleton(((Эп)var0x.getSource()).assertIsEntity()), 弟O.getEntity(var0x, "destination")
                        )
                  )
            )
      );
      var0.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)Ез.literal("tp").requires(var0x -> var0x.hasPermissionLevel(2))).redirect(var1));
   }
}
