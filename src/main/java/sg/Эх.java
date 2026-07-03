package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Эх extends рИ implements Consumer {
   ЭЩ rightFin;
   ЭЩ leftFin;
   ЭЩ body;
   ЭЩ frontTopSpines;
   ЭЩ topMidSpines;
   ЭЩ backTopSpines;
   ЭЩ frontRightSpines;
   ЭЩ frontLeftSpines;
   ЭЩ frontBottomSpines;
   ЭЩ bottomMidSpines;
   ЭЩ bottomBackSpines;
   ЭЩ backRightSpines;
   ЭЩ backLeftSpines;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.rightFin.rotateAngleZ = -0.2F + 0.4F * УХ.sin(var4 * 0.2F);
      this.leftFin.rotateAngleZ = 0.2F - 0.4F * УХ.sin(var4 * 0.2F);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(
         this.body,
         this.rightFin,
         this.leftFin,
         this.frontTopSpines,
         this.topMidSpines,
         this.backTopSpines,
         this.frontRightSpines,
         this.frontLeftSpines,
         this.frontBottomSpines,
         this.bottomMidSpines,
         this.bottomBackSpines,
         this.backRightSpines,
         new ЭЩ[]{this.backLeftSpines}
      );
   }

   public Эх() {
      byte var1 = 22;
      this.body = new ЭЩ(this, 0, 0);
      this.body.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F);
      this.body.setRotationPoint(0.0F, 22.0F, 0.0F);
      this.rightFin = new ЭЩ(this, 24, 0);
      this.rightFin.addBox(-2.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F);
      this.rightFin.setRotationPoint(-4.0F, 15.0F, -2.0F);
      this.leftFin = new ЭЩ(this, 24, 3);
      this.leftFin.addBox(0.0F, 0.0F, -1.0F, 2.0F, 1.0F, 2.0F);
      this.leftFin.setRotationPoint(4.0F, 15.0F, -2.0F);
      this.frontTopSpines = new ЭЩ(this, 15, 17);
      this.frontTopSpines.addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 0.0F);
      this.frontTopSpines.setRotationPoint(0.0F, 14.0F, -4.0F);
      this.frontTopSpines.rotateAngleX = (float) (Math.PI / 4);
      this.topMidSpines = new ЭЩ(this, 14, 16);
      this.topMidSpines.addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 1.0F);
      this.topMidSpines.setRotationPoint(0.0F, 14.0F, 0.0F);
      this.backTopSpines = new ЭЩ(this, 23, 18);
      this.backTopSpines.addBox(-4.0F, -1.0F, 0.0F, 8.0F, 1.0F, 0.0F);
      this.backTopSpines.setRotationPoint(0.0F, 14.0F, 4.0F);
      this.backTopSpines.rotateAngleX = (float) (-Math.PI / 4);
      this.frontRightSpines = new ЭЩ(this, 5, 17);
      this.frontRightSpines.addBox(-1.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F);
      this.frontRightSpines.setRotationPoint(-4.0F, 22.0F, -4.0F);
      this.frontRightSpines.rotateAngleY = (float) (-Math.PI / 4);
      this.frontLeftSpines = new ЭЩ(this, 1, 17);
      this.frontLeftSpines.addBox(0.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F);
      this.frontLeftSpines.setRotationPoint(4.0F, 22.0F, -4.0F);
      this.frontLeftSpines.rotateAngleY = (float) (Math.PI / 4);
      this.frontBottomSpines = new ЭЩ(this, 15, 20);
      this.frontBottomSpines.addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F);
      this.frontBottomSpines.setRotationPoint(0.0F, 22.0F, -4.0F);
      this.frontBottomSpines.rotateAngleX = (float) (-Math.PI / 4);
      this.bottomMidSpines = new ЭЩ(this, 15, 20);
      this.bottomMidSpines.addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F);
      this.bottomMidSpines.setRotationPoint(0.0F, 22.0F, 0.0F);
      this.bottomBackSpines = new ЭЩ(this, 15, 20);
      this.bottomBackSpines.addBox(-4.0F, 0.0F, 0.0F, 8.0F, 1.0F, 0.0F);
      this.bottomBackSpines.setRotationPoint(0.0F, 22.0F, 4.0F);
      this.bottomBackSpines.rotateAngleX = (float) (Math.PI / 4);
      this.backRightSpines = new ЭЩ(this, 9, 17);
      this.backRightSpines.addBox(-1.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F);
      this.backRightSpines.setRotationPoint(-4.0F, 22.0F, 4.0F);
      this.backRightSpines.rotateAngleY = (float) (Math.PI / 4);
      this.backLeftSpines = new ЭЩ(this, 9, 17);
      this.backLeftSpines.addBox(0.0F, -8.0F, 0.0F, 1.0F, 8.0F, 0.0F);
      this.backLeftSpines.setRotationPoint(4.0F, 22.0F, 4.0F);
      this.backLeftSpines.rotateAngleY = (float) (-Math.PI / 4);
   }
}
