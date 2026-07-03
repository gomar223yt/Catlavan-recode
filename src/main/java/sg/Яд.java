package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Яд extends рИ implements Consumer, ОЖ, зЙ {
   ЭЩ villagerHead;
   ЭЩ hat;
   ЭЩ hatBrim;
   ЭЩ villagerNose;
   ЭЩ villagerBody;
   ЭЩ clothing;
   ЭЩ villagerArms;
   ЭЩ rightVillagerLeg;
   ЭЩ leftVillagerLeg;

   public Яд(float var1, int var2, int var3) {
      float var4 = 0.5F;
      this.villagerHead = new ЭЩ(this).setTextureSize(var2, var3);
      this.villagerHead.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.villagerHead.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1);
      this.hat = new ЭЩ(this).setTextureSize(var2, var3);
      this.hat.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.hat.setTextureOffset(32, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1 + 0.5F);
      this.villagerHead.addChild(this.hat);
      this.hatBrim = new ЭЩ(this).setTextureSize(var2, var3);
      this.hatBrim.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.hatBrim.setTextureOffset(30, 47).addBox(-8.0F, -8.0F, -6.0F, 16.0F, 16.0F, 1.0F, var1);
      this.hatBrim.rotateAngleX = (float) (-Math.PI / 2);
      this.hat.addChild(this.hatBrim);
      this.villagerNose = new ЭЩ(this).setTextureSize(var2, var3);
      this.villagerNose.setRotationPoint(0.0F, -2.0F, 0.0F);
      this.villagerNose.setTextureOffset(24, 0).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F, var1);
      this.villagerHead.addChild(this.villagerNose);
      this.villagerBody = new ЭЩ(this).setTextureSize(var2, var3);
      this.villagerBody.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.villagerBody.setTextureOffset(16, 20).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F, var1);
      this.clothing = new ЭЩ(this).setTextureSize(var2, var3);
      this.clothing.setRotationPoint(0.0F, 0.0F, 0.0F);
      this.clothing.setTextureOffset(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 18.0F, 6.0F, var1 + 0.5F);
      this.villagerBody.addChild(this.clothing);
      this.villagerArms = new ЭЩ(this).setTextureSize(var2, var3);
      this.villagerArms.setRotationPoint(0.0F, 2.0F, 0.0F);
      this.villagerArms.setTextureOffset(44, 22).addBox(-8.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, var1);
      this.villagerArms.setTextureOffset(44, 22).addBox(4.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, var1, true);
      this.villagerArms.setTextureOffset(40, 38).addBox(-4.0F, 2.0F, -2.0F, 8.0F, 4.0F, 4.0F, var1);
      this.rightVillagerLeg = new ЭЩ(this, 0, 22).setTextureSize(var2, var3);
      this.rightVillagerLeg.setRotationPoint(-2.0F, 12.0F, 0.0F);
      this.rightVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.leftVillagerLeg = new ЭЩ(this, 0, 22).setTextureSize(var2, var3);
      this.leftVillagerLeg.mirror = true;
      this.leftVillagerLeg.setRotationPoint(2.0F, 12.0F, 0.0F);
      this.leftVillagerLeg.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      boolean var7 = false;
      if (var1 instanceof ЭЧ) {
         var7 = ((ЭЧ)var1).getShakeHeadTicks() > 0;
      }

      this.villagerHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.villagerHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      if (var7) {
         this.villagerHead.rotateAngleZ = 0.3F * УХ.sin(0.45F * var4);
         this.villagerHead.rotateAngleX = 0.4F;
      } else {
         this.villagerHead.rotateAngleZ = 0.0F;
      }

      this.villagerArms.rotationPointY = 3.0F;
      this.villagerArms.rotationPointZ = -1.0F;
      this.villagerArms.rotateAngleX = -0.75F;
      this.rightVillagerLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3 * 0.5F;
      this.leftVillagerLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3 * 0.5F;
      this.rightVillagerLeg.rotateAngleY = 0.0F;
      this.leftVillagerLeg.rotateAngleY = 0.0F;
   }

   @Override
   public void func_217146_a(boolean var1) {
      this.villagerHead.showModel = var1;
      this.hat.showModel = var1;
      this.hatBrim.showModel = var1;
   }

   public Яд(float var1) {
      this(var1, 64, 64);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.villagerHead, this.villagerBody, this.rightVillagerLeg, this.leftVillagerLeg, this.villagerArms);
   }

   @Override
   public ЭЩ getModelHead() {
      return this.villagerHead;
   }
}
