package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Юк extends рИ implements Consumer {
   ЭЩ ironGolemHead;
   ЭЩ ironGolemLeftLeg;
   ЭЩ ironGolemRightLeg;
   ЭЩ ironGolemRightArm;
   ЭЩ ironGolemLeftArm;
   ЭЩ ironGolemBody;

   public void setRotationAngles(ПП var1, float var2, float var3, float var4, float var5, float var6) {
      this.ironGolemHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.ironGolemHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.ironGolemLeftLeg.rotateAngleX = -1.5F * УХ.func_233021_e_(var2, 13.0F) * var3;
      this.ironGolemRightLeg.rotateAngleX = 1.5F * УХ.func_233021_e_(var2, 13.0F) * var3;
      this.ironGolemLeftLeg.rotateAngleY = 0.0F;
      this.ironGolemRightLeg.rotateAngleY = 0.0F;
   }

   public ЭЩ getArmHoldingRose() {
      return this.ironGolemRightArm;
   }

   public void setLivingAnimations(ПП var1, float var2, float var3, float var4) {
      int var5 = var1.getAttackTimer();
      if (var5 > 0) {
         this.ironGolemRightArm.rotateAngleX = -2.0F + 1.5F * УХ.func_233021_e_((float)var5 - var4, 10.0F);
         this.ironGolemLeftArm.rotateAngleX = -2.0F + 1.5F * УХ.func_233021_e_((float)var5 - var4, 10.0F);
      } else {
         int var6 = var1.getHoldRoseTick();
         if (var6 > 0) {
            this.ironGolemRightArm.rotateAngleX = -0.8F + 0.025F * УХ.func_233021_e_((float)var6, 70.0F);
            this.ironGolemLeftArm.rotateAngleX = 0.0F;
         } else {
            this.ironGolemRightArm.rotateAngleX = (-0.2F + 1.5F * УХ.func_233021_e_(var2, 13.0F)) * var3;
            this.ironGolemLeftArm.rotateAngleX = (-0.2F - 1.5F * УХ.func_233021_e_(var2, 13.0F)) * var3;
         }
      }
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(
         this.ironGolemHead, this.ironGolemBody, this.ironGolemLeftLeg, this.ironGolemRightLeg, this.ironGolemRightArm, this.ironGolemLeftArm
      );
   }

   public Юк() {
      short var1 = 128;
      short var2 = 128;
      this.ironGolemHead = new ЭЩ(this).setTextureSize(128, 128);
      this.ironGolemHead.setRotationPoint(0.0F, -7.0F, -2.0F);
      this.ironGolemHead.setTextureOffset(0, 0).addBox(-4.0F, -12.0F, -5.5F, 8.0F, 10.0F, 8.0F, 0.0F);
      this.ironGolemHead.setTextureOffset(24, 0).addBox(-1.0F, -5.0F, -7.5F, 2.0F, 4.0F, 2.0F, 0.0F);
      this.ironGolemBody = new ЭЩ(this).setTextureSize(128, 128);
      this.ironGolemBody.setRotationPoint(0.0F, -7.0F, 0.0F);
      this.ironGolemBody.setTextureOffset(0, 40).addBox(-9.0F, -2.0F, -6.0F, 18.0F, 12.0F, 11.0F, 0.0F);
      this.ironGolemBody.setTextureOffset(0, 70).addBox(-4.5F, 10.0F, -3.0F, 9.0F, 5.0F, 6.0F, 0.5F);
      this.ironGolemRightArm = new ЭЩ(this).setTextureSize(128, 128);
      this.ironGolemRightArm.setRotationPoint(0.0F, -7.0F, 0.0F);
      this.ironGolemRightArm.setTextureOffset(60, 21).addBox(-13.0F, -2.5F, -3.0F, 4.0F, 30.0F, 6.0F, 0.0F);
      this.ironGolemLeftArm = new ЭЩ(this).setTextureSize(128, 128);
      this.ironGolemLeftArm.setRotationPoint(0.0F, -7.0F, 0.0F);
      this.ironGolemLeftArm.setTextureOffset(60, 58).addBox(9.0F, -2.5F, -3.0F, 4.0F, 30.0F, 6.0F, 0.0F);
      this.ironGolemLeftLeg = new ЭЩ(this, 0, 22).setTextureSize(128, 128);
      this.ironGolemLeftLeg.setRotationPoint(-4.0F, 11.0F, 0.0F);
      this.ironGolemLeftLeg.setTextureOffset(37, 0).addBox(-3.5F, -3.0F, -3.0F, 6.0F, 16.0F, 5.0F, 0.0F);
      this.ironGolemRightLeg = new ЭЩ(this, 0, 22).setTextureSize(128, 128);
      this.ironGolemRightLeg.mirror = true;
      this.ironGolemRightLeg.setTextureOffset(60, 0).setRotationPoint(5.0F, 11.0F, 0.0F);
      this.ironGolemRightLeg.addBox(-3.5F, -3.0F, -3.0F, 6.0F, 16.0F, 5.0F, 0.0F);
   }
}
