package catlavan.module.movement;

import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.RateLimiter;
import catlavan.util.ValueConsumerHolder;
import sg.57;
import sg.Ды;
import sg.ЛУ;
import sg.УХ;
import sg.ЪЮ;
import sg.дР;
import sg.кЕ;
import sg.西ж;

public class ElytraFlightModule extends Module implements McContextHolder {
   static float FIREWORK_BOOST_SPEED = 10.0F;
   int fireworkBoostTicks;
   boolean justLanded;
   西ж mc;
   double GRAVITY;
   double SLOW_FALL_GRAVITY;
   float DEG_TO_RAD;
   double LOOK_SPEED_THRESHOLD;
   double PITCH_LIFT_BASE;
   double PITCH_LIFT_BOOST;
   double DIVE_SPEED_MULT;
   double DIVE_HORIZONTAL_FACTOR;
   double DIVE_VERTICAL_FACTOR;
   double HORIZONTAL_CORRECTION;
   double LATERAL_CORRECTION;
   double BOOST_STRAFE_SPEED;
   double BOOST_MOTION_X;
   double BOOST_MOTION_Y;
   double BOOST_MOTION_Z;
   double BOOST_VERTICAL_OFFSET;
   double NORMAL_MOTION_X;
   double NORMAL_MOTION_Y;
   double NORMAL_MOTION_Z;

   @Override
   public void onEnable() {
      super.onEnable();
      RateLimiter.active = BiConsumerImpl.й.module18.enabled;
      RateLimiter.currentRate = FIREWORK_BOOST_SPEED;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.isReceive() && var2.getPacket() instanceof ЛУ) {
            this.fireworkBoostTicks = 2;
            this.justLanded = true;
         }

         if (var2.method8538() && var2.getPacket() instanceof дР) {
            if (mc.player.isElytraFlying() && this.fireworkBoostTicks == 0 && !this.justLanded) {
               mc.player.connection.sendPacketWithoutEvent(new дР(true));
               var2.setCancelled(true);
            }

            this.justLanded = false;
         }
      }

      if (var1 instanceof 57 && this.fireworkBoostTicks > 0) {
         this.fireworkBoostTicks--;
      }

      if (var1 instanceof ValueConsumerHolder) {
         ValueConsumerHolder var24 = (ValueConsumerHolder)var1;
         Ды var3 = mc.player.getMotion();
         Ды var4 = mc.player.getLookVec();
         double var5 = GRAVITY;
         boolean var7 = mc.player.getMotion().y <= 0.0;
         if (var7 && mc.player.isPotionActive(кЕ.SLOW_FALLING)) {
            var5 = SLOW_FALL_GRAVITY;
         }

         float var8 = mc.player.rotationPitch * DEG_TO_RAD;
         double var9 = Math.sqrt(var4.x * var4.x + var4.z * var4.z);
         double var11 = Math.sqrt(ЪЮ.horizontalMag(var3));
         double var13 = var4.length();
         float var15 = УХ.cos(var8);
         var15 = (float)((double)var15 * (double)var15 * Math.min(1.0, var13 / LOOK_SPEED_THRESHOLD));
         var3 = mc.player.getMotion().add(0.0, var5 * (PITCH_LIFT_BASE + (double)var15 * PITCH_LIFT_BOOST), 0.0);
         if (var3.y < 0.0 && var9 > 0.0) {
            double var16 = var3.y * DIVE_SPEED_MULT * (double)var15;
            var3 = var3.add(var4.x * var16 / var9, var16, var4.z * var16 / var9);
         }

         if (var8 < 0.0F && var9 > 0.0) {
            double var27 = var11 * (double)(-УХ.sin(var8)) * DIVE_HORIZONTAL_FACTOR;
            var3 = var3.add(-var4.x * var27 / var9, var27 * DIVE_VERTICAL_FACTOR, -var4.z * var27 / var9);
         }

         if (var9 > 0.0) {
            var3 = var3.add((var4.x / var9 * var11 - var3.x) * HORIZONTAL_CORRECTION, 0.0, (var4.z / var9 * var11 - var3.z) * LATERAL_CORRECTION);
         }

         double var28 = Math.toRadians((double)mc.player.rotationYaw);
         double var18 = -Math.sin(var28);
         double var20 = Math.cos(var28);
         if (this.fireworkBoostTicks >= 1) {
            double var22 = BOOST_STRAFE_SPEED;
            var24.setValue(var3.mul(BOOST_MOTION_X, BOOST_MOTION_Y, BOOST_MOTION_Z).add(var18 * var22, BOOST_VERTICAL_OFFSET, var20 * var22));
         } else {
            var24.setValue(var3.mul(NORMAL_MOTION_X, NORMAL_MOTION_Y, NORMAL_MOTION_Z));
         }
      }
   }

   @Override
   public void onDisable() {
      RateLimiter.active = false;
      super.onDisable();
   }
}
