package sg;

import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ИЫ implements Consumer {
   ЪЮ trackedEntity;
   long encodedPosX;
   long encodedPosY;
   long encodedPosZ;
   Logger LOGGER;
   int encodedRotationYawHead;
   boolean sendVelocityUpdates;
   Ды velocity = Ды.ZERO;
   List passengers = Collections.emptyList();
   Consumer packetConsumer;
   int updateCounter;
   Oм world;
   int updateFrequency;
   int encodedRotationYaw;
   int encodedRotationPitch;
   boolean riding;
   int ticksSinceAbsoluteTeleport;
   boolean onGround;

   public void untrack(ГЕ var1) {
      this.trackedEntity.removeTrackingPlayer(var1);
      var1.removeEntity(this.trackedEntity);
   }

   public Ды getDecodedPosition() {
      return МК.func_218744_a(this.encodedPosX, this.encodedPosY, this.encodedPosZ);
   }

   public void sendSpawnPackets(Consumer var1) {
      if (this.trackedEntity.removed) {
         LOGGER.warn("Fetching packet for removed entity " + this.trackedEntity);
      }

      Вя var2 = this.trackedEntity.createSpawnPacket();
      this.encodedRotationYawHead = УХ.floor(this.trackedEntity.getRotationYawHead() * 256.0F / 360.0F);
      var1.accept(var2);
      if (!this.trackedEntity.getDataManager().isEmpty()) {
         var1.accept(new ЯХ(this.trackedEntity.getEntityId(), this.trackedEntity.getDataManager(), true));
      }

      boolean var3 = this.sendVelocityUpdates;
      if (this.trackedEntity instanceof ск) {
         Collection var4 = ((ск)this.trackedEntity).getAttributeManager().getWatchedInstances();
         if (!var4.isEmpty()) {
            var1.accept(new Iд(this.trackedEntity.getEntityId(), var4));
         }

         if (((ск)this.trackedEntity).isElytraFlying()) {
            var3 = true;
         }
      }

      this.velocity = this.trackedEntity.getMotion();
      if (var3 && !(var2 instanceof ЮР)) {
         var1.accept(new 44(this.trackedEntity.getEntityId(), this.velocity));
      }

      if (this.trackedEntity instanceof ск) {
         ArrayList var10 = Lists.newArrayList();

         for (м2 var8 : м2.values()) {
            мЕ var9 = ((ск)this.trackedEntity).getItemStackFromSlot(var8);
            if (!var9.isEmpty()) {
               var10.add(Pair.of(var8, var9.copy()));
            }
         }

         if (!var10.isEmpty()) {
            var1.accept(new Ще(this.trackedEntity.getEntityId(), var10));
         }
      }

      if (this.trackedEntity instanceof ск) {
         ск var11 = (ск)this.trackedEntity;

         for (хЛ var14 : var11.getActivePotionEffects()) {
            var1.accept(new Ва(this.trackedEntity.getEntityId(), var14));
         }
      }

      if (!this.trackedEntity.getPassengers().isEmpty()) {
         var1.accept(new 36(this.trackedEntity));
      }

      if (this.trackedEntity.isPassenger()) {
         var1.accept(new 36(this.trackedEntity.getRidingEntity()));
      }

      if (this.trackedEntity instanceof 0Ф) {
         0Ф var12 = (0Ф)this.trackedEntity;
         if (var12.getLeashed()) {
            var1.accept(new Iь(var12, var12.getLeashHolder()));
         }
      }
   }

   public void track(ГЕ var1) {
      this.sendSpawnPackets(var1.connection::sendPacket);
      this.trackedEntity.addTrackingPlayer(var1);
      var1.addEntity(this.trackedEntity);
   }

   public void tick() {
      List var1 = this.trackedEntity.getPassengers();
      if (!var1.equals(this.passengers)) {
         this.passengers = var1;
         this.packetConsumer.accept(new 36(this.trackedEntity));
      }

      if (this.trackedEntity instanceof 必п && this.updateCounter % 10 == 0) {
         必п var2 = (必п)this.trackedEntity;
         мЕ var3 = var2.getDisplayedItem();
         if (var3.getItem() instanceof OД) {
            м4 var4 = OД.getMapData(var3, this.world);

            for (ГЕ var6 : this.world.getPlayers()) {
               var4.updateVisiblePlayers(var6, var3);
               Вя var7 = ((OД)var3.getItem()).getUpdatePacket(var3, this.world, var6);
               if (var7 != null) {
                  var6.connection.sendPacket(var7);
               }
            }
         }

         this.sendMetadata();
      }

      if (this.updateCounter % this.updateFrequency == 0 || this.trackedEntity.isAirBorne || this.trackedEntity.getDataManager().isDirty()) {
         if (this.trackedEntity.isPassenger()) {
            int var17 = УХ.floor(this.trackedEntity.rotationYaw * 256.0F / 360.0F);
            int var20 = УХ.floor(this.trackedEntity.rotationPitch * 256.0F / 360.0F);
            boolean var22 = Math.abs(var17 - this.encodedRotationYaw) >= 1 || Math.abs(var20 - this.encodedRotationPitch) >= 1;
            if (var22) {
               this.packetConsumer.accept(new СЩ(this.trackedEntity.getEntityId(), (byte)var17, (byte)var20, this.trackedEntity.isOnGround()));
               this.encodedRotationYaw = var17;
               this.encodedRotationPitch = var20;
            }

            this.updateEncodedPosition();
            this.sendMetadata();
            this.riding = true;
         } else {
            this.ticksSinceAbsoluteTeleport++;
            int var16 = УХ.floor(this.trackedEntity.rotationYaw * 256.0F / 360.0F);
            int var19 = УХ.floor(this.trackedEntity.rotationPitch * 256.0F / 360.0F);
            Ды var21 = this.trackedEntity.getPositionVec().subtract(МК.func_218744_a(this.encodedPosX, this.encodedPosY, this.encodedPosZ));
            boolean var23 = var21.lengthSquared() >= 7.6293945E-6F;
            Object var24 = null;
            boolean var25 = var23 || this.updateCounter % 60 == 0;
            boolean var8 = Math.abs(var16 - this.encodedRotationYaw) >= 1 || Math.abs(var19 - this.encodedRotationPitch) >= 1;
            if (this.updateCounter > 0 || this.trackedEntity instanceof жг) {
               long var9 = МК.func_218743_a(var21.x);
               long var11 = МК.func_218743_a(var21.y);
               long var13 = МК.func_218743_a(var21.z);
               boolean var15 = var9 < -32768L || var9 > 32767L || var11 < -32768L || var11 > 32767L || var13 < -32768L || var13 > 32767L;
               if (var15 || this.ticksSinceAbsoluteTeleport > 400 || this.riding || this.onGround != this.trackedEntity.isOnGround()) {
                  this.onGround = this.trackedEntity.isOnGround();
                  this.ticksSinceAbsoluteTeleport = 0;
                  var24 = new о3(this.trackedEntity);
               } else if ((!var25 || !var8) && !(this.trackedEntity instanceof жг)) {
                  if (var25) {
                     var24 = new фэ(
                        this.trackedEntity.getEntityId(), (short)((int)var9), (short)((int)var11), (short)((int)var13), this.trackedEntity.isOnGround()
                     );
                  } else if (var8) {
                     var24 = new СЩ(this.trackedEntity.getEntityId(), (byte)var16, (byte)var19, this.trackedEntity.isOnGround());
                  }
               } else {
                  var24 = new НО(
                     this.trackedEntity.getEntityId(),
                     (short)((int)var9),
                     (short)((int)var11),
                     (short)((int)var13),
                     (byte)var16,
                     (byte)var19,
                     this.trackedEntity.isOnGround()
                  );
               }
            }

            if ((this.sendVelocityUpdates || this.trackedEntity.isAirBorne || this.trackedEntity instanceof ск && ((ск)this.trackedEntity).isElytraFlying())
               && this.updateCounter > 0) {
               Ды var26 = this.trackedEntity.getMotion();
               double var10 = var26.squareDistanceTo(this.velocity);
               if (var10 > 1.0E-7 || var10 > 0.0 && var26.lengthSquared() == 0.0) {
                  this.velocity = var26;
                  this.packetConsumer.accept(new 44(this.trackedEntity.getEntityId(), this.velocity));
               }
            }

            if (var24 != null) {
               this.packetConsumer.accept(var24);
            }

            this.sendMetadata();
            if (var25) {
               this.updateEncodedPosition();
            }

            if (var8) {
               this.encodedRotationYaw = var16;
               this.encodedRotationPitch = var19;
            }

            this.riding = false;
         }

         int var18 = УХ.floor(this.trackedEntity.getRotationYawHead() * 256.0F / 360.0F);
         if (Math.abs(var18 - this.encodedRotationYawHead) >= 1) {
            this.packetConsumer.accept(new Юч(this.trackedEntity, (byte)var18));
            this.encodedRotationYawHead = var18;
         }

         this.trackedEntity.isAirBorne = false;
      }

      this.updateCounter++;
      if (this.trackedEntity.velocityChanged) {
         this.sendPacket(new 44(this.trackedEntity));
         this.trackedEntity.velocityChanged = false;
      }
   }

   private void sendMetadata() {
      lЦ var1 = this.trackedEntity.getDataManager();
      if (var1.isDirty()) {
         this.sendPacket(new ЯХ(this.trackedEntity.getEntityId(), var1, false));
      }

      if (this.trackedEntity instanceof ск) {
         Set var2 = ((ск)this.trackedEntity).getAttributeManager().getInstances();
         if (!var2.isEmpty()) {
            this.sendPacket(new Iд(this.trackedEntity.getEntityId(), var2));
         }

         var2.clear();
      }
   }

   private void updateEncodedPosition() {
      this.encodedPosX = МК.func_218743_a(this.trackedEntity.getPosX());
      this.encodedPosY = МК.func_218743_a(this.trackedEntity.getPosY());
      this.encodedPosZ = МК.func_218743_a(this.trackedEntity.getPosZ());
   }

   public static void яо() {
      LOGGER = LogManager.getLogger();
   }

   public ИЫ(Oм var1, ЪЮ var2, int var3, boolean var4, Consumer var5) {
      this.world = var1;
      this.packetConsumer = var5;
      this.trackedEntity = var2;
      this.updateFrequency = var3;
      this.sendVelocityUpdates = var4;
      this.updateEncodedPosition();
      this.encodedRotationYaw = УХ.floor(var2.rotationYaw * 256.0F / 360.0F);
      this.encodedRotationPitch = УХ.floor(var2.rotationPitch * 256.0F / 360.0F);
      this.encodedRotationYawHead = УХ.floor(var2.getRotationYawHead() * 256.0F / 360.0F);
      this.onGround = var2.isOnGround();
   }

   private void sendPacket(Вя var1) {
      this.packetConsumer.accept(var1);
      if (this.trackedEntity instanceof ГЕ) {
         ((ГЕ)this.trackedEntity).connection.sendPacket(var1);
      }
   }
}
