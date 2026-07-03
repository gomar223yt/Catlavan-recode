package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class Бъ extends Щ8 implements Consumer {
   БЬ dragonInstance;
   float partialTicks;
   int textureWidth = 256;
   int textureHeight = 256;
   ЭЩ head;
   ЭЩ jaw;
   ЭЩ spine;
   ЭЩ body;
   ЭЩ leftProximalWing;
   ЭЩ leftDistalWing;
   ЭЩ leftForeThigh;
   ЭЩ leftForeLeg;
   ЭЩ leftForeFoot;
   ЭЩ leftHindThigh;
   ЭЩ leftHindLeg;
   ЭЩ leftHindFoot;
   ЭЩ rightProximalWing;
   ЭЩ rightDistalWing;
   ЭЩ rightForeThigh;
   ЭЩ rightForeLeg;
   ЭЩ rightForeFoot;
   ЭЩ rightHindThigh;
   ЭЩ rightHindLeg;
   ЭЩ rightHindFoot;

   public void setRotationAngles(БЬ var1, float var2, float var3, float var4, float var5, float var6) {
   }

   public void setLivingAnimations(БЬ var1, float var2, float var3, float var4) {
      this.dragonInstance = var1;
      this.partialTicks = var4;
   }

   public Бъ() {
      float var1 = -16.0F;
      this.head = new ЭЩ(this);
      this.head.addBox("upperlip", -6.0F, -1.0F, -24.0F, 12, 5, 16, 0.0F, 176, 44);
      this.head.addBox("upperhead", -8.0F, -8.0F, -10.0F, 16, 16, 16, 0.0F, 112, 30);
      this.head.mirror = true;
      this.head.addBox("scale", -5.0F, -12.0F, -4.0F, 2, 4, 6, 0.0F, 0, 0);
      this.head.addBox("nostril", -5.0F, -3.0F, -22.0F, 2, 2, 4, 0.0F, 112, 0);
      this.head.mirror = false;
      this.head.addBox("scale", 3.0F, -12.0F, -4.0F, 2, 4, 6, 0.0F, 0, 0);
      this.head.addBox("nostril", 3.0F, -3.0F, -22.0F, 2, 2, 4, 0.0F, 112, 0);
      this.jaw = new ЭЩ(this);
      this.jaw.setRotationPoint(0.0F, 4.0F, -8.0F);
      this.jaw.addBox("jaw", -6.0F, 0.0F, -16.0F, 12, 4, 16, 0.0F, 176, 65);
      this.head.addChild(this.jaw);
      this.spine = new ЭЩ(this);
      this.spine.addBox("box", -5.0F, -5.0F, -5.0F, 10, 10, 10, 0.0F, 192, 104);
      this.spine.addBox("scale", -1.0F, -9.0F, -3.0F, 2, 4, 6, 0.0F, 48, 0);
      this.body = new ЭЩ(this);
      this.body.setRotationPoint(0.0F, 4.0F, 8.0F);
      this.body.addBox("body", -12.0F, 0.0F, -16.0F, 24, 24, 64, 0.0F, 0, 0);
      this.body.addBox("scale", -1.0F, -6.0F, -10.0F, 2, 6, 12, 0.0F, 220, 53);
      this.body.addBox("scale", -1.0F, -6.0F, 10.0F, 2, 6, 12, 0.0F, 220, 53);
      this.body.addBox("scale", -1.0F, -6.0F, 30.0F, 2, 6, 12, 0.0F, 220, 53);
      this.leftProximalWing = new ЭЩ(this);
      this.leftProximalWing.mirror = true;
      this.leftProximalWing.setRotationPoint(12.0F, 5.0F, 2.0F);
      this.leftProximalWing.addBox("bone", 0.0F, -4.0F, -4.0F, 56, 8, 8, 0.0F, 112, 88);
      this.leftProximalWing.addBox("skin", 0.0F, 0.0F, 2.0F, 56, 0, 56, 0.0F, -56, 88);
      this.leftDistalWing = new ЭЩ(this);
      this.leftDistalWing.mirror = true;
      this.leftDistalWing.setRotationPoint(56.0F, 0.0F, 0.0F);
      this.leftDistalWing.addBox("bone", 0.0F, -2.0F, -2.0F, 56, 4, 4, 0.0F, 112, 136);
      this.leftDistalWing.addBox("skin", 0.0F, 0.0F, 2.0F, 56, 0, 56, 0.0F, -56, 144);
      this.leftProximalWing.addChild(this.leftDistalWing);
      this.leftForeThigh = new ЭЩ(this);
      this.leftForeThigh.setRotationPoint(12.0F, 20.0F, 2.0F);
      this.leftForeThigh.addBox("main", -4.0F, -4.0F, -4.0F, 8, 24, 8, 0.0F, 112, 104);
      this.leftForeLeg = new ЭЩ(this);
      this.leftForeLeg.setRotationPoint(0.0F, 20.0F, -1.0F);
      this.leftForeLeg.addBox("main", -3.0F, -1.0F, -3.0F, 6, 24, 6, 0.0F, 226, 138);
      this.leftForeThigh.addChild(this.leftForeLeg);
      this.leftForeFoot = new ЭЩ(this);
      this.leftForeFoot.setRotationPoint(0.0F, 23.0F, 0.0F);
      this.leftForeFoot.addBox("main", -4.0F, 0.0F, -12.0F, 8, 4, 16, 0.0F, 144, 104);
      this.leftForeLeg.addChild(this.leftForeFoot);
      this.leftHindThigh = new ЭЩ(this);
      this.leftHindThigh.setRotationPoint(16.0F, 16.0F, 42.0F);
      this.leftHindThigh.addBox("main", -8.0F, -4.0F, -8.0F, 16, 32, 16, 0.0F, 0, 0);
      this.leftHindLeg = new ЭЩ(this);
      this.leftHindLeg.setRotationPoint(0.0F, 32.0F, -4.0F);
      this.leftHindLeg.addBox("main", -6.0F, -2.0F, 0.0F, 12, 32, 12, 0.0F, 196, 0);
      this.leftHindThigh.addChild(this.leftHindLeg);
      this.leftHindFoot = new ЭЩ(this);
      this.leftHindFoot.setRotationPoint(0.0F, 31.0F, 4.0F);
      this.leftHindFoot.addBox("main", -9.0F, 0.0F, -20.0F, 18, 6, 24, 0.0F, 112, 0);
      this.leftHindLeg.addChild(this.leftHindFoot);
      this.rightProximalWing = new ЭЩ(this);
      this.rightProximalWing.setRotationPoint(-12.0F, 5.0F, 2.0F);
      this.rightProximalWing.addBox("bone", -56.0F, -4.0F, -4.0F, 56, 8, 8, 0.0F, 112, 88);
      this.rightProximalWing.addBox("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56, 0.0F, -56, 88);
      this.rightDistalWing = new ЭЩ(this);
      this.rightDistalWing.setRotationPoint(-56.0F, 0.0F, 0.0F);
      this.rightDistalWing.addBox("bone", -56.0F, -2.0F, -2.0F, 56, 4, 4, 0.0F, 112, 136);
      this.rightDistalWing.addBox("skin", -56.0F, 0.0F, 2.0F, 56, 0, 56, 0.0F, -56, 144);
      this.rightProximalWing.addChild(this.rightDistalWing);
      this.rightForeThigh = new ЭЩ(this);
      this.rightForeThigh.setRotationPoint(-12.0F, 20.0F, 2.0F);
      this.rightForeThigh.addBox("main", -4.0F, -4.0F, -4.0F, 8, 24, 8, 0.0F, 112, 104);
      this.rightForeLeg = new ЭЩ(this);
      this.rightForeLeg.setRotationPoint(0.0F, 20.0F, -1.0F);
      this.rightForeLeg.addBox("main", -3.0F, -1.0F, -3.0F, 6, 24, 6, 0.0F, 226, 138);
      this.rightForeThigh.addChild(this.rightForeLeg);
      this.rightForeFoot = new ЭЩ(this);
      this.rightForeFoot.setRotationPoint(0.0F, 23.0F, 0.0F);
      this.rightForeFoot.addBox("main", -4.0F, 0.0F, -12.0F, 8, 4, 16, 0.0F, 144, 104);
      this.rightForeLeg.addChild(this.rightForeFoot);
      this.rightHindThigh = new ЭЩ(this);
      this.rightHindThigh.setRotationPoint(-16.0F, 16.0F, 42.0F);
      this.rightHindThigh.addBox("main", -8.0F, -4.0F, -8.0F, 16, 32, 16, 0.0F, 0, 0);
      this.rightHindLeg = new ЭЩ(this);
      this.rightHindLeg.setRotationPoint(0.0F, 32.0F, -4.0F);
      this.rightHindLeg.addBox("main", -6.0F, -2.0F, 0.0F, 12, 32, 12, 0.0F, 196, 0);
      this.rightHindThigh.addChild(this.rightHindLeg);
      this.rightHindFoot = new ЭЩ(this);
      this.rightHindFoot.setRotationPoint(0.0F, 31.0F, 4.0F);
      this.rightHindFoot.addBox("main", -9.0F, 0.0F, -20.0F, 18, 6, 24, 0.0F, 112, 0);
      this.rightHindLeg.addChild(this.rightHindFoot);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      var1.push();
      float var9 = УХ.lerp(this.partialTicks, this.dragonInstance.prevAnimTime, this.dragonInstance.animTime);
      this.jaw.rotateAngleX = (float)(Math.sin((double)(var9 * (float) (Math.PI * 2))) + 1.0) * 0.2F;
      float var10 = (float)(Math.sin((double)(var9 * (float) (Math.PI * 2) - 1.0F)) + 1.0);
      var10 = (var10 * var10 + var10 * 2.0F) * 0.05F;
      var1.translate(0.0, (double)(var10 - 2.0F), -3.0);
      var1.multiply(0с.XP.rotationDegrees(var10 * 2.0F));
      float var11 = 0.0F;
      float var12 = 20.0F;
      float var13 = -12.0F;
      float var14 = 1.5F;
      double[] var15 = this.dragonInstance.getMovementOffsets(6, this.partialTicks);
      float var16 = УХ.rotWrap(
         this.dragonInstance.getMovementOffsets(5, this.partialTicks)[0] - this.dragonInstance.getMovementOffsets(10, this.partialTicks)[0]
      );
      float var17 = УХ.rotWrap(this.dragonInstance.getMovementOffsets(5, this.partialTicks)[0] + (double)(var16 / 2.0F));
      float var18 = var9 * (float) (Math.PI * 2);

      for (int var19 = 0; var19 < 5; var19++) {
         double[] var20 = this.dragonInstance.getMovementOffsets(5 - var19, this.partialTicks);
         float var21 = (float)Math.cos((double)((float)var19 * 0.45F + var18)) * 0.15F;
         this.spine.rotateAngleY = УХ.rotWrap(var20[0] - var15[0]) * (float) (Math.PI / 180.0) * 1.5F;
         this.spine.rotateAngleX = var21 + this.dragonInstance.getHeadPartYOffset(var19, var15, var20) * (float) (Math.PI / 180.0) * 1.5F * 5.0F;
         this.spine.rotateAngleZ = -УХ.rotWrap(var20[0] - (double)var17) * (float) (Math.PI / 180.0) * 1.5F;
         this.spine.rotationPointY = var12;
         this.spine.rotationPointZ = var13;
         this.spine.rotationPointX = var11;
         var12 = (float)((double)var12 + Math.sin((double)this.spine.rotateAngleX) * 10.0);
         var13 = (float)((double)var13 - Math.cos((double)this.spine.rotateAngleY) * Math.cos((double)this.spine.rotateAngleX) * 10.0);
         var11 = (float)((double)var11 - Math.sin((double)this.spine.rotateAngleY) * Math.cos((double)this.spine.rotateAngleX) * 10.0);
         this.spine.render(var1, var2, var3, var4);
      }

      this.head.rotationPointY = var12;
      this.head.rotationPointZ = var13;
      this.head.rotationPointX = var11;
      double[] var29 = this.dragonInstance.getMovementOffsets(0, this.partialTicks);
      this.head.rotateAngleY = УХ.rotWrap(var29[0] - var15[0]) * (float) (Math.PI / 180.0);
      this.head.rotateAngleX = УХ.rotWrap((double)this.dragonInstance.getHeadPartYOffset(6, var15, var29)) * (float) (Math.PI / 180.0) * 1.5F * 5.0F;
      this.head.rotateAngleZ = -УХ.rotWrap(var29[0] - (double)var17) * (float) (Math.PI / 180.0);
      this.head.render(var1, var2, var3, var4);
      var1.push();
      var1.translate(0.0, 1.0, 0.0);
      var1.multiply(0с.ZP.rotationDegrees(-var16 * 1.5F));
      var1.translate(0.0, -1.0, 0.0);
      this.body.rotateAngleZ = 0.0F;
      this.body.render(var1, var2, var3, var4);
      float var31 = var9 * (float) (Math.PI * 2);
      this.leftProximalWing.rotateAngleX = 0.125F - (float)Math.cos((double)var31) * 0.2F;
      this.leftProximalWing.rotateAngleY = -0.25F;
      this.leftProximalWing.rotateAngleZ = -((float)(Math.sin((double)var31) + 0.125)) * 0.8F;
      this.leftDistalWing.rotateAngleZ = (float)(Math.sin((double)(var31 + 2.0F)) + 0.5) * 0.75F;
      this.rightProximalWing.rotateAngleX = this.leftProximalWing.rotateAngleX;
      this.rightProximalWing.rotateAngleY = -this.leftProximalWing.rotateAngleY;
      this.rightProximalWing.rotateAngleZ = -this.leftProximalWing.rotateAngleZ;
      this.rightDistalWing.rotateAngleZ = -this.leftDistalWing.rotateAngleZ;
      this.func_229081_a_(
         var1,
         var2,
         var3,
         var4,
         var10,
         this.leftProximalWing,
         this.leftForeThigh,
         this.leftForeLeg,
         this.leftForeFoot,
         this.leftHindThigh,
         this.leftHindLeg,
         this.leftHindFoot
      );
      this.func_229081_a_(
         var1,
         var2,
         var3,
         var4,
         var10,
         this.rightProximalWing,
         this.rightForeThigh,
         this.rightForeLeg,
         this.rightForeFoot,
         this.rightHindThigh,
         this.rightHindLeg,
         this.rightHindFoot
      );
      var1.pop();
      float var32 = -((float)Math.sin((double)(var9 * (float) (Math.PI * 2)))) * 0.0F;
      var18 = var9 * (float) (Math.PI * 2);
      var12 = 10.0F;
      var13 = 60.0F;
      var11 = 0.0F;
      var15 = this.dragonInstance.getMovementOffsets(11, this.partialTicks);

      for (int var22 = 0; var22 < 12; var22++) {
         var29 = this.dragonInstance.getMovementOffsets(12 + var22, this.partialTicks);
         var32 = (float)((double)var32 + Math.sin((double)((float)var22 * 0.45F + var18)) * 0.05F);
         this.spine.rotateAngleY = (УХ.rotWrap(var29[0] - var15[0]) * 1.5F + 180.0F) * (float) (Math.PI / 180.0);
         this.spine.rotateAngleX = var32 + (float)(var29[1] - var15[1]) * (float) (Math.PI / 180.0) * 1.5F * 5.0F;
         this.spine.rotateAngleZ = УХ.rotWrap(var29[0] - (double)var17) * (float) (Math.PI / 180.0) * 1.5F;
         this.spine.rotationPointY = var12;
         this.spine.rotationPointZ = var13;
         this.spine.rotationPointX = var11;
         var12 = (float)((double)var12 + Math.sin((double)this.spine.rotateAngleX) * 10.0);
         var13 = (float)((double)var13 - Math.cos((double)this.spine.rotateAngleY) * Math.cos((double)this.spine.rotateAngleX) * 10.0);
         var11 = (float)((double)var11 - Math.sin((double)this.spine.rotateAngleY) * Math.cos((double)this.spine.rotateAngleX) * 10.0);
         this.spine.render(var1, var2, var3, var4);
      }

      var1.pop();
   }

   private void func_229081_a_(MatrixStack var1, 5г var2, int var3, int var4, float var5, ЭЩ var6, ЭЩ var7, ЭЩ var8, ЭЩ var9, ЭЩ var10, ЭЩ var11, ЭЩ var12) {
      var10.rotateAngleX = 1.0F + var5 * 0.1F;
      var11.rotateAngleX = 0.5F + var5 * 0.1F;
      var12.rotateAngleX = 0.75F + var5 * 0.1F;
      var7.rotateAngleX = 1.3F + var5 * 0.1F;
      var8.rotateAngleX = -0.5F - var5 * 0.1F;
      var9.rotateAngleX = 0.75F + var5 * 0.1F;
      var6.render(var1, var2, var3, var4);
      var7.render(var1, var2, var3, var4);
      var10.render(var1, var2, var3, var4);
   }
}
