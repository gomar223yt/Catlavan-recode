package sg;

import java.util.function.Consumer;

public class ъя implements Consumer {
   int rotationTickCounter;
   0Ф mob;
   float prevRenderYawHead;

   private void func_220665_d() {
      int var1 = this.rotationTickCounter - 10;
      float var2 = УХ.clamp((float)var1 / 10.0F, 0.0F, 1.0F);
      float var3 = (float)this.mob.getHorizontalFaceSpeed() * (1.0F - var2);
      this.mob.renderYawOffset = УХ.func_219800_b(this.mob.renderYawOffset, this.mob.rotationYawHead, var3);
   }

   private void func_220663_b() {
      this.mob.renderYawOffset = УХ.func_219800_b(this.mob.renderYawOffset, this.mob.rotationYawHead, (float)this.mob.getHorizontalFaceSpeed());
   }

   public ъя(0Ф var1) {
      this.mob = var1;
   }

   private boolean func_220661_e() {
      return this.mob.getPassengers().isEmpty() || !(this.mob.getPassengers().get(0) instanceof 0Ф);
   }

   private boolean func_220662_f() {
      double var1 = this.mob.getPosX() - this.mob.prevPosX;
      double var3 = this.mob.getPosZ() - this.mob.prevPosZ;
      return var1 * var1 + var3 * var3 > 2.5000003E-7F;
   }

   private void func_220664_c() {
      this.mob.rotationYawHead = УХ.func_219800_b(this.mob.rotationYawHead, this.mob.renderYawOffset, (float)this.mob.getHorizontalFaceSpeed());
   }

   public void updateRenderAngles() {
      if (this.func_220662_f()) {
         this.mob.renderYawOffset = this.mob.rotationYaw;
         this.func_220664_c();
         this.prevRenderYawHead = this.mob.rotationYawHead;
         this.rotationTickCounter = 0;
      } else if (this.func_220661_e()) {
         if (Math.abs(this.mob.rotationYawHead - this.prevRenderYawHead) > 15.0F) {
            this.rotationTickCounter = 0;
            this.prevRenderYawHead = this.mob.rotationYawHead;
            this.func_220663_b();
         } else {
            this.rotationTickCounter++;
            if (this.rotationTickCounter > 10) {
               this.func_220665_d();
            }
         }
      }
   }
}
