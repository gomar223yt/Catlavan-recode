package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ЬМ extends 西ы implements Consumer {
   float bodyPitch;
   ЭЩ stinger;
   int textureWidth = 64;
   int textureHeight = 64;
   ЭЩ body = new ЭЩ(this);
   ЭЩ torso;
   ЭЩ leftAntenna;
   ЭЩ rightAntenna;
   ЭЩ rightWing;
   ЭЩ leftWing;
   ЭЩ frontLegs;
   ЭЩ middleLegs;
   ЭЩ backLegs;

   public void setLivingAnimations(7З var1, float var2, float var3, float var4) {
      super.setLivingAnimations(var1, var2, var3, var4);
      this.bodyPitch = var1.getBodyPitch(var4);
      this.stinger.showModel = !var1.hasStung();
   }

   public ЬМ() {
      super(false, 24.0F, 0.0F);
      this.body.setRotationPoint(0.0F, 19.0F, 0.0F);
      this.torso = new ЭЩ(this, 0, 0);
      this.torso.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.body.addChild(this.torso);
      this.torso.addBox(-3.5F, -4.0F, -5.0F, 7.0F, 7.0F, 10.0F, 0.0F);
      this.stinger = new ЭЩ(this, 26, 7);
      this.stinger.addBox(0.0F, -1.0F, 5.0F, 0.0F, 1.0F, 2.0F, 0.0F);
      this.torso.addChild(this.stinger);
      this.leftAntenna = new ЭЩ(this, 2, 0);
      this.leftAntenna.setRotationPoint(0.0F, -2.0F, -5.0F);
      this.leftAntenna.addBox(1.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F, 0.0F);
      this.rightAntenna = new ЭЩ(this, 2, 3);
      this.rightAntenna.setRotationPoint(0.0F, -2.0F, -5.0F);
      this.rightAntenna.addBox(-2.5F, -2.0F, -3.0F, 1.0F, 2.0F, 3.0F, 0.0F);
      this.torso.addChild(this.leftAntenna);
      this.torso.addChild(this.rightAntenna);
      this.rightWing = new ЭЩ(this, 0, 18);
      this.rightWing.setRotationPoint(-1.5F, -4.0F, -3.0F);
      this.rightWing.rotateAngleX = 0.0F;
      this.rightWing.rotateAngleY = -0.2618F;
      this.rightWing.rotateAngleZ = 0.0F;
      this.body.addChild(this.rightWing);
      this.rightWing.addBox(-9.0F, 0.0F, 0.0F, 9.0F, 0.0F, 6.0F, 0.001F);
      this.leftWing = new ЭЩ(this, 0, 18);
      this.leftWing.setRotationPoint(1.5F, -4.0F, -3.0F);
      this.leftWing.rotateAngleX = 0.0F;
      this.leftWing.rotateAngleY = 0.2618F;
      this.leftWing.rotateAngleZ = 0.0F;
      this.leftWing.mirror = true;
      this.body.addChild(this.leftWing);
      this.leftWing.addBox(0.0F, 0.0F, 0.0F, 9.0F, 0.0F, 6.0F, 0.001F);
      this.frontLegs = new ЭЩ(this);
      this.frontLegs.setRotationPoint(1.5F, 3.0F, -2.0F);
      this.body.addChild(this.frontLegs);
      this.frontLegs.addBox("frontLegBox", -5.0F, 0.0F, 0.0F, 7, 2, 0, 0.0F, 26, 1);
      this.middleLegs = new ЭЩ(this);
      this.middleLegs.setRotationPoint(1.5F, 3.0F, 0.0F);
      this.body.addChild(this.middleLegs);
      this.middleLegs.addBox("midLegBox", -5.0F, 0.0F, 0.0F, 7, 2, 0, 0.0F, 26, 3);
      this.backLegs = new ЭЩ(this);
      this.backLegs.setRotationPoint(1.5F, 3.0F, 2.0F);
      this.body.addChild(this.backLegs);
      this.backLegs.addBox("backLegBox", -5.0F, 0.0F, 0.0F, 7, 2, 0, 0.0F, 26, 5);
   }

   public void setRotationAngles(7З var1, float var2, float var3, float var4, float var5, float var6) {
      this.rightWing.rotateAngleX = 0.0F;
      this.leftAntenna.rotateAngleX = 0.0F;
      this.rightAntenna.rotateAngleX = 0.0F;
      this.body.rotateAngleX = 0.0F;
      this.body.rotationPointY = 19.0F;
      boolean var7 = var1.isOnGround() && var1.getMotion().lengthSquared() < 1.0E-7;
      if (var7) {
         this.rightWing.rotateAngleY = -0.2618F;
         this.rightWing.rotateAngleZ = 0.0F;
         this.leftWing.rotateAngleX = 0.0F;
         this.leftWing.rotateAngleY = 0.2618F;
         this.leftWing.rotateAngleZ = 0.0F;
         this.frontLegs.rotateAngleX = 0.0F;
         this.middleLegs.rotateAngleX = 0.0F;
         this.backLegs.rotateAngleX = 0.0F;
      } else {
         float var8 = var4 * 2.1F;
         this.rightWing.rotateAngleY = 0.0F;
         this.rightWing.rotateAngleZ = УХ.cos(var8) * (float) Math.PI * 0.15F;
         this.leftWing.rotateAngleX = this.rightWing.rotateAngleX;
         this.leftWing.rotateAngleY = this.rightWing.rotateAngleY;
         this.leftWing.rotateAngleZ = -this.rightWing.rotateAngleZ;
         this.frontLegs.rotateAngleX = (float) (Math.PI / 4);
         this.middleLegs.rotateAngleX = (float) (Math.PI / 4);
         this.backLegs.rotateAngleX = (float) (Math.PI / 4);
         this.body.rotateAngleX = 0.0F;
         this.body.rotateAngleY = 0.0F;
         this.body.rotateAngleZ = 0.0F;
      }

      if (!var1.func_233678_J__()) {
         this.body.rotateAngleX = 0.0F;
         this.body.rotateAngleY = 0.0F;
         this.body.rotateAngleZ = 0.0F;
         if (!var7) {
            float var9 = УХ.cos(var4 * 0.18F);
            this.body.rotateAngleX = 0.1F + var9 * (float) Math.PI * 0.025F;
            this.leftAntenna.rotateAngleX = var9 * (float) Math.PI * 0.03F;
            this.rightAntenna.rotateAngleX = var9 * (float) Math.PI * 0.03F;
            this.frontLegs.rotateAngleX = -var9 * (float) Math.PI * 0.1F + (float) (Math.PI / 8);
            this.backLegs.rotateAngleX = -var9 * (float) Math.PI * 0.05F + (float) (Math.PI / 4);
            this.body.rotationPointY = 19.0F - УХ.cos(var4 * 0.18F) * 0.9F;
         }
      }

      if (this.bodyPitch > 0.0F) {
         this.body.rotateAngleX = 1Ш.func_228283_a_(this.body.rotateAngleX, 3.0915928F, this.bodyPitch);
      }
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of();
   }

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.body);
   }
}
