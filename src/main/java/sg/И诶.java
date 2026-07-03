package sg;

import com.mojang.authlib.GameProfile;
import java.util.UUID;

public class И诶 extends Иц {
   float stepHeight = 1.0F;
   boolean noClip = true;
   int newPosRotationIncrements;
   double interpTargetX;
   double interpTargetY;
   double interpTargetZ;
   float rotationYaw;
   double interpTargetYaw;
   float rotationPitch;
   double interpTargetPitch;
   int interpTicksHead;
   float rotationYawHead;
   double interpTargetHeadYaw;
   float cameraYaw;
   float prevCameraYaw;
   boolean onGround;
   Вг world;
   double backUpY;
   double backUpX;
   double backUpZ;
   double prevServerX;
   double prevServerY;
   double prevServerZ;
   double serverX;
   double serverY;
   double serverZ;

   public И诶(Э诶 var1, GameProfile var2) {
      super(var1, var2);
   }

   @Override
   public void tick() {
      super.tick();
      this.func_233629_a_(this, false);
   }

   @Override
   protected void updatePose() {
   }

   @Override
   public void livingTick() {
      if (this.newPosRotationIncrements > 0) {
         double var1 = this.getPosX() + (this.interpTargetX - this.getPosX()) / (double)this.newPosRotationIncrements;
         double var3 = this.getPosY() + (this.interpTargetY - this.getPosY()) / (double)this.newPosRotationIncrements;
         double var5 = this.getPosZ() + (this.interpTargetZ - this.getPosZ()) / (double)this.newPosRotationIncrements;
         this.rotationYaw = (float)(
            (double)this.rotationYaw + УХ.wrapDegrees(this.interpTargetYaw - (double)this.rotationYaw) / (double)this.newPosRotationIncrements
         );
         this.rotationPitch = (float)(
            (double)this.rotationPitch + (this.interpTargetPitch - (double)this.rotationPitch) / (double)this.newPosRotationIncrements
         );
         this.newPosRotationIncrements--;
         this.setPosition(var1, var3, var5);
         this.setRotation(this.rotationYaw, this.rotationPitch);
      }

      if (this.interpTicksHead > 0) {
         this.rotationYawHead = (float)(
            (double)this.rotationYawHead + УХ.wrapDegrees(this.interpTargetHeadYaw - (double)this.rotationYawHead) / (double)this.interpTicksHead
         );
         this.interpTicksHead--;
      }

      this.prevCameraYaw = this.cameraYaw;
      this.updateArmSwingProgress();
      float var7;
      if (this.onGround && !this.getShouldBeDead()) {
         var7 = Math.min(0.1F, УХ.sqrt(horizontalMag(this.getMotion())));
      } else {
         var7 = 0.0F;
      }

      if (!this.onGround && !this.getShouldBeDead()) {
         float var8 = (float)Math.atan(-this.getMotion().y * 0.2F) * 15.0F;
      } else {
         float var2 = 0.0F;
      }

      this.cameraYaw = this.cameraYaw + (var7 - this.cameraYaw) * 0.4F;
      this.world.getProfiler().startSection("push");
      this.collideWithNearbyEntities();
      this.world.getProfiler().endSection();
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      double var3 = this.getBoundingBox().getAverageEdgeLength() * 10.0;
      if (Double.isNaN(var3)) {
         var3 = 1.0;
      }

      var3 = var3 * 64.0 * getRenderDistanceWeight();
      return var1 < var3 * var3;
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      return true;
   }

   public void releaseResolver() {
      if (this.backUpY != -999.0) {
         this.setPosition(this.backUpX, this.backUpY, this.backUpZ);
         this.backUpY = -999.0;
      }
   }

   @Override
   public void sendMessage(щЖ var1, UUID var2) {
      西ж var3 = 西ж.getInstance();
      if (!var3.cannotSendChatMessages(var2)) {
         var3.ingameGUI.getChatGUI().printChatMessage(var1);
      }
   }

   public void resolve() {
      this.backUpX = this.getPosX();
      this.backUpY = this.getPosY();
      this.backUpZ = this.getPosZ();
      Ды var1 = this.getPositionVec();
      Ды var3 = new Ды(this.prevServerX, this.prevServerY, this.prevServerZ);
      Ды var4 = new Ды(this.serverX, this.serverY, this.serverZ);
      Ды var2;
      if (var1.distanceTo(var3) > var1.distanceTo(var4)) {
         var2 = var4;
      } else {
         var2 = var3;
      }

      this.setPosition(var2.x, var2.y, var2.z);
   }
}
