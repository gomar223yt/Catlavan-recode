package sg;

import java.util.function.Consumer;

public class ыЯ extends Яд implements Consumer, ОЖ, зЙ {
   ЭЩ villagerNose;
   boolean holdingItem;
   ЭЩ mole = new ЭЩ(this).setTextureSize(64, 128);
   ЭЩ villagerHead;
   ЭЩ hat;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles(var1, var2, var3, var4, var5, var6);
      this.villagerNose.setRotationPoint(0.0F, -2.0F, 0.0F);
      float var7 = 0.01F * (float)(var1.getEntityId() % 10);
      this.villagerNose.rotateAngleX = УХ.sin((float)var1.ticksExisted * var7) * 4.5F * (float) (Math.PI / 180.0);
      this.villagerNose.rotateAngleY = 0.0F;
      this.villagerNose.rotateAngleZ = УХ.cos((float)var1.ticksExisted * var7) * 2.5F * (float) (Math.PI / 180.0);
      if (this.holdingItem) {
         this.villagerNose.setRotationPoint(0.0F, 1.0F, -1.5F);
         this.villagerNose.rotateAngleX = -0.9F;
      }
   }

   public ыЯ(float var1) {
      super(var1, 64, 128);
      this.mole.setRotationPoint(0.0F, -2.0F, 0.0F);
      this.mole.setTextureOffset(0, 0).addBox(0.0F, 3.0F, -6.75F, 1.0F, 1.0F, 1.0F, -0.25F);
      this.villagerNose.addChild(this.mole);
      this.villagerHead = new ЭЩ(this).setTextureSize(64, 128);
      this.villagerHead.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.villagerHead.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1);
      this.hat = new ЭЩ(this).setTextureSize(64, 128);
      this.hat.setRotationPoint(-5.0F, -10.03125F, -5.0F);
      this.hat.setTextureOffset(0, 64).addBox(0.0F, 0.0F, 0.0F, 10.0F, 2.0F, 10.0F);
      this.villagerHead.addChild(this.hat);
      this.villagerHead.addChild(this.villagerNose);
      ЭЩ var2 = new ЭЩ(this).setTextureSize(64, 128);
      var2.setRotationPoint(1.75F, -4.0F, 2.0F);
      var2.setTextureOffset(0, 76).addBox(0.0F, 0.0F, 0.0F, 7.0F, 4.0F, 7.0F);
      var2.rotateAngleX = -0.05235988F;
      var2.rotateAngleZ = 0.02617994F;
      this.hat.addChild(var2);
      ЭЩ var3 = new ЭЩ(this).setTextureSize(64, 128);
      var3.setRotationPoint(1.75F, -4.0F, 2.0F);
      var3.setTextureOffset(0, 87).addBox(0.0F, 0.0F, 0.0F, 4.0F, 4.0F, 4.0F);
      var3.rotateAngleX = -0.10471976F;
      var3.rotateAngleZ = 0.05235988F;
      var2.addChild(var3);
      ЭЩ var4 = new ЭЩ(this).setTextureSize(64, 128);
      var4.setRotationPoint(1.75F, -2.0F, 2.0F);
      var4.setTextureOffset(0, 95).addBox(0.0F, 0.0F, 0.0F, 1.0F, 2.0F, 1.0F, 0.25F);
      var4.rotateAngleX = (float) (-Math.PI / 15);
      var4.rotateAngleZ = 0.10471976F;
      var3.addChild(var4);
   }

   public ЭЩ func_205073_b() {
      return this.villagerNose;
   }

   public void func_205074_a(boolean var1) {
      this.holdingItem = var1;
   }
}
