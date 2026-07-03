package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class OН extends рИ implements Consumer {
   ЭЩ spiderHead;
   ЭЩ spiderNeck;
   ЭЩ spiderBody;
   ЭЩ spiderLeg1;
   ЭЩ spiderLeg2;
   ЭЩ spiderLeg3;
   ЭЩ spiderLeg4;
   ЭЩ spiderLeg5;
   ЭЩ spiderLeg6;
   ЭЩ spiderLeg7;
   ЭЩ spiderLeg8;

   public OН() {
      float var1 = 0.0F;
      byte var2 = 15;
      this.spiderHead = new ЭЩ(this, 32, 4);
      this.spiderHead.addBox(-4.0F, -4.0F, -8.0F, 8.0F, 8.0F, 8.0F, 0.0F);
      this.spiderHead.setRotationPoint(0.0F, 15.0F, -3.0F);
      this.spiderNeck = new ЭЩ(this, 0, 0);
      this.spiderNeck.addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F, 0.0F);
      this.spiderNeck.setRotationPoint(0.0F, 15.0F, 0.0F);
      this.spiderBody = new ЭЩ(this, 0, 12);
      this.spiderBody.addBox(-5.0F, -4.0F, -6.0F, 10.0F, 8.0F, 12.0F, 0.0F);
      this.spiderBody.setRotationPoint(0.0F, 15.0F, 9.0F);
      this.spiderLeg1 = new ЭЩ(this, 18, 0);
      this.spiderLeg1.addBox(-15.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg1.setRotationPoint(-4.0F, 15.0F, 2.0F);
      this.spiderLeg2 = new ЭЩ(this, 18, 0);
      this.spiderLeg2.addBox(-1.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg2.setRotationPoint(4.0F, 15.0F, 2.0F);
      this.spiderLeg3 = new ЭЩ(this, 18, 0);
      this.spiderLeg3.addBox(-15.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg3.setRotationPoint(-4.0F, 15.0F, 1.0F);
      this.spiderLeg4 = new ЭЩ(this, 18, 0);
      this.spiderLeg4.addBox(-1.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg4.setRotationPoint(4.0F, 15.0F, 1.0F);
      this.spiderLeg5 = new ЭЩ(this, 18, 0);
      this.spiderLeg5.addBox(-15.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg5.setRotationPoint(-4.0F, 15.0F, 0.0F);
      this.spiderLeg6 = new ЭЩ(this, 18, 0);
      this.spiderLeg6.addBox(-1.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg6.setRotationPoint(4.0F, 15.0F, 0.0F);
      this.spiderLeg7 = new ЭЩ(this, 18, 0);
      this.spiderLeg7.addBox(-15.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg7.setRotationPoint(-4.0F, 15.0F, -1.0F);
      this.spiderLeg8 = new ЭЩ(this, 18, 0);
      this.spiderLeg8.addBox(-1.0F, -1.0F, -1.0F, 16.0F, 2.0F, 2.0F, 0.0F);
      this.spiderLeg8.setRotationPoint(4.0F, 15.0F, -1.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.spiderHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.spiderHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      float var7 = (float) (Math.PI / 4);
      this.spiderLeg1.rotateAngleZ = (float) (-Math.PI / 4);
      this.spiderLeg2.rotateAngleZ = (float) (Math.PI / 4);
      this.spiderLeg3.rotateAngleZ = -0.58119464F;
      this.spiderLeg4.rotateAngleZ = 0.58119464F;
      this.spiderLeg5.rotateAngleZ = -0.58119464F;
      this.spiderLeg6.rotateAngleZ = 0.58119464F;
      this.spiderLeg7.rotateAngleZ = (float) (-Math.PI / 4);
      this.spiderLeg8.rotateAngleZ = (float) (Math.PI / 4);
      float var8 = -0.0F;
      float var9 = (float) (Math.PI / 8);
      this.spiderLeg1.rotateAngleY = (float) (Math.PI / 4);
      this.spiderLeg2.rotateAngleY = (float) (-Math.PI / 4);
      this.spiderLeg3.rotateAngleY = (float) (Math.PI / 8);
      this.spiderLeg4.rotateAngleY = (float) (-Math.PI / 8);
      this.spiderLeg5.rotateAngleY = (float) (-Math.PI / 8);
      this.spiderLeg6.rotateAngleY = (float) (Math.PI / 8);
      this.spiderLeg7.rotateAngleY = (float) (-Math.PI / 4);
      this.spiderLeg8.rotateAngleY = (float) (Math.PI / 4);
      float var10 = -(УХ.cos(var2 * 0.6662F * 2.0F + 0.0F) * 0.4F) * var3;
      float var11 = -(УХ.cos(var2 * 0.6662F * 2.0F + (float) Math.PI) * 0.4F) * var3;
      float var12 = -(УХ.cos(var2 * 0.6662F * 2.0F + (float) (Math.PI / 2)) * 0.4F) * var3;
      float var13 = -(УХ.cos(var2 * 0.6662F * 2.0F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * var3;
      float var14 = Math.abs(УХ.sin(var2 * 0.6662F + 0.0F) * 0.4F) * var3;
      float var15 = Math.abs(УХ.sin(var2 * 0.6662F + (float) Math.PI) * 0.4F) * var3;
      float var16 = Math.abs(УХ.sin(var2 * 0.6662F + (float) (Math.PI / 2)) * 0.4F) * var3;
      float var17 = Math.abs(УХ.sin(var2 * 0.6662F + (float) (Math.PI * 3.0 / 2.0)) * 0.4F) * var3;
      this.spiderLeg1.rotateAngleY += var10;
      this.spiderLeg2.rotateAngleY += -var10;
      this.spiderLeg3.rotateAngleY += var11;
      this.spiderLeg4.rotateAngleY += -var11;
      this.spiderLeg5.rotateAngleY += var12;
      this.spiderLeg6.rotateAngleY += -var12;
      this.spiderLeg7.rotateAngleY += var13;
      this.spiderLeg8.rotateAngleY += -var13;
      this.spiderLeg1.rotateAngleZ += var14;
      this.spiderLeg2.rotateAngleZ += -var14;
      this.spiderLeg3.rotateAngleZ += var15;
      this.spiderLeg4.rotateAngleZ += -var15;
      this.spiderLeg5.rotateAngleZ += var16;
      this.spiderLeg6.rotateAngleZ += -var16;
      this.spiderLeg7.rotateAngleZ += var17;
      this.spiderLeg8.rotateAngleZ += -var17;
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(
         this.spiderHead,
         this.spiderNeck,
         this.spiderBody,
         this.spiderLeg1,
         this.spiderLeg2,
         this.spiderLeg3,
         this.spiderLeg4,
         this.spiderLeg5,
         this.spiderLeg6,
         this.spiderLeg7,
         this.spiderLeg8
      );
   }
}
