package sg;

import java.util.function.Consumer;

public class Ь2 extends ШС implements Consumer, Гг, зЙ, ОЖ {
   ЭЩ bipedHead;
   ЭЩ bipedHeadwear;
   ЭЩ field_217150_a;
   ЭЩ bipedBody;
   ЭЩ bipedRightLeg;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftArm;
   float swingProgress;

   @Override
   public void func_217146_a(boolean var1) {
      this.bipedHead.showModel = var1;
      this.bipedHeadwear.showModel = var1;
      this.field_217150_a.showModel = var1;
   }

   public Ь2(float var1, boolean var2) {
      super(var1, 0.0F, 64, var2 ? 32 : 64);
      if (var2) {
         this.bipedHead = new ЭЩ(this, 0, 0);
         this.bipedHead.addBox(-4.0F, -10.0F, -4.0F, 8.0F, 8.0F, 8.0F, var1);
         this.bipedBody = new ЭЩ(this, 16, 16);
         this.bipedBody.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, var1 + 0.1F);
         this.bipedRightLeg = new ЭЩ(this, 0, 16);
         this.bipedRightLeg.setRotationPoint(-2.0F, 12.0F, 0.0F);
         this.bipedRightLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.1F);
         this.bipedLeftLeg = new ЭЩ(this, 0, 16);
         this.bipedLeftLeg.mirror = true;
         this.bipedLeftLeg.setRotationPoint(2.0F, 12.0F, 0.0F);
         this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1 + 0.1F);
      } else {
         this.bipedHead = new ЭЩ(this, 0, 0);
         this.bipedHead.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1);
         this.bipedHead.setTextureOffset(24, 0).addBox(-1.0F, -3.0F, -6.0F, 2.0F, 4.0F, 2.0F, var1);
         this.bipedHeadwear = new ЭЩ(this, 32, 0);
         this.bipedHeadwear.addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1 + 0.5F);
         this.field_217150_a = new ЭЩ(this);
         this.field_217150_a.setTextureOffset(30, 47).addBox(-8.0F, -8.0F, -6.0F, 16.0F, 16.0F, 1.0F, var1);
         this.field_217150_a.rotateAngleX = (float) (-Math.PI / 2);
         this.bipedHeadwear.addChild(this.field_217150_a);
         this.bipedBody = new ЭЩ(this, 16, 20);
         this.bipedBody.addBox(-4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F, var1);
         this.bipedBody.setTextureOffset(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 18.0F, 6.0F, var1 + 0.05F);
         this.bipedRightArm = new ЭЩ(this, 44, 22);
         this.bipedRightArm.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
         this.bipedRightArm.setRotationPoint(-5.0F, 2.0F, 0.0F);
         this.bipedLeftArm = new ЭЩ(this, 44, 22);
         this.bipedLeftArm.mirror = true;
         this.bipedLeftArm.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
         this.bipedLeftArm.setRotationPoint(5.0F, 2.0F, 0.0F);
         this.bipedRightLeg = new ЭЩ(this, 0, 22);
         this.bipedRightLeg.setRotationPoint(-2.0F, 12.0F, 0.0F);
         this.bipedRightLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
         this.bipedLeftLeg = new ЭЩ(this, 0, 22);
         this.bipedLeftLeg.mirror = true;
         this.bipedLeftLeg.setRotationPoint(2.0F, 12.0F, 0.0F);
         this.bipedLeftLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      }
   }

   public void setRotationAngles(ЭД var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles((ск)var1, var2, var3, var4, var5, var6);
      Цд.func_239105_a_(this.bipedLeftArm, this.bipedRightArm, var1.isAggressive(), this.swingProgress, var4);
   }
}
