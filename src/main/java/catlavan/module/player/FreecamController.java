package catlavan.module.player;

import catlavan.config.DoubleRangeSetting;
import catlavan.config.FloatRangeSetting;
import catlavan.event.Event;
import catlavan.event.RotationData;
import catlavan.util.McContextHolder;
import catlavan.util.Vec3f;
import sg.УХ;
import sg.西ж;

public class FreecamController implements McContextHolder {
   static boolean enabled = false;
   static float cameraYaw = 1475145.2F;
   static float yawOffset = 180.0F;
   static float cameraPitch = 90.0F;
   static 西ж mc;
   FreecamController instance;
   static double pitchSensitivity = 0.15;
   static double yawSensitivity = 0.15;
   static float minPitch = -90.0F;
   static float maxPitch = 90.0F;

   private void handleMovePacket(RotationData var1) {
      if (enabled) {
         var1.setYaw(cameraYaw + yawOffset);
         var1.setPitch(cameraPitch);
      }
   }

   public static void setYaw(float var0) {
      cameraYaw = var0;
   }

   private void handlePositionPacket(FloatRangeSetting var1) {
   }

   public void onEvent(Event var1) {
      if (var1 instanceof DoubleRangeSetting) {
         DoubleRangeSetting var5 = (DoubleRangeSetting)var1;
         this.handleRotationPacket(var5);
      } else if (var1 instanceof Vec3f) {
         Vec3f var4 = (Vec3f)var1;
         this.handlePlayerPacket(var4);
      } else if (var1 instanceof RotationData) {
         RotationData var3 = (RotationData)var1;
         this.handleMovePacket(var3);
      } else {
         if (var1 instanceof FloatRangeSetting) {
            FloatRangeSetting var2 = (FloatRangeSetting)var1;
            this.handlePositionPacket(var2);
         }
      }
   }

   private static void applyRotation() {
      if (mc.player != null) {
         mc.player.rotationYaw = mc.player.rotationYaw + УХ.wrapDegrees(cameraYaw - mc.player.rotationYaw);
         mc.player.rotationPitch = cameraPitch;
      }
   }

   public static float getPitch() {
      return cameraPitch;
   }

   private void handleRotationPacket(DoubleRangeSetting var1) {
      if (enabled) {
         this.updateRotation(var1.method6601(), var1.getValue());
         var1.setCancelled(true);
      }
   }

   public static void setEnabled(boolean var0) {
      if (enabled != var0) {
         enabled = var0;
         applyRotation();
      }
   }

   public static boolean isEnabled() {
      return enabled;
   }

   private void handlePlayerPacket(Vec3f var1) {
      if (enabled) {
         var1.setX(cameraYaw);
         var1.setY(cameraPitch);
      } else {
         cameraYaw = var1.getX();
         cameraPitch = var1.getY();
      }
   }

   public static void init() {
      instance = new FreecamController();
   }

   public static void setPitch(float var0) {
      cameraPitch = var0;
   }

   public void updateRotation(double var1, double var3) {
      cameraPitch = (float)((double)cameraPitch + var3 * pitchSensitivity);
      cameraYaw = (float)((double)cameraYaw + var1 * yawSensitivity);
      cameraPitch = УХ.clamp(cameraPitch, minPitch, maxPitch);
   }

   public static float getYaw() {
      return cameraYaw;
   }
}
