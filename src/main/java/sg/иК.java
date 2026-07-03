package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class иК extends рИ implements Consumer {
   ЭЩ body;
   ЭЩ rightFin;
   ЭЩ leftFin;
   ЭЩ frontTopSpines;
   ЭЩ backTopSpines;
   ЭЩ frontRightSpines;
   ЭЩ backRightSpines;
   ЭЩ backLeftSpines;
   ЭЩ frontLeftSpines;
   ЭЩ backBottomSpine;
   ЭЩ frontBottomSpines;
   int textureWidth = 32;
   int textureHeight = 32;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(
         this.body,
         this.rightFin,
         this.leftFin,
         this.frontTopSpines,
         this.backTopSpines,
         this.frontRightSpines,
         this.backRightSpines,
         this.backLeftSpines,
         this.frontLeftSpines,
         this.backBottomSpine,
         this.frontBottomSpines
      );
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.rightFin.rotateAngleZ = -0.2F + 0.4F * УХ.sin(var4 * 0.2F);
      this.leftFin.rotateAngleZ = 0.2F - 0.4F * УХ.sin(var4 * 0.2F);
   }

   public иК() {
      byte var1 = 22;
      this.body = new ЭЩ(this, 12, 22);
      this.body.addBox(-2.5F, -5.0F, -2.5F, 5.0F, 5.0F, 5.0F);
      this.body.setRotationPoint(0.0F, 22.0F, 0.0F);
      this.rightFin = new ЭЩ(this, 24, 0);
      this.rightFin.addBox(-2.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F);
      this.rightFin.setRotationPoint(-2.5F, 17.0F, -1.5F);
      this.leftFin = new ЭЩ(this, 24, 3);
      this.leftFin.addBox(0.0F, 0.0F, 0.0F, 2.0F, 0.0F, 2.0F);
      this.leftFin.setRotationPoint(2.5F, 17.0F, -1.5F);
      this.frontTopSpines = new ЭЩ(this, 15, 16);
      this.frontTopSpines.addBox(-2.5F, -1.0F, 0.0F, 5.0F, 1.0F, 1.0F);
      this.frontTopSpines.setRotationPoint(0.0F, 17.0F, -2.5F);
      this.frontTopSpines.rotateAngleX = (float) (Math.PI / 4);
      this.backTopSpines = new ЭЩ(this, 10, 16);
      this.backTopSpines.addBox(-2.5F, -1.0F, -1.0F, 5.0F, 1.0F, 1.0F);
      this.backTopSpines.setRotationPoint(0.0F, 17.0F, 2.5F);
      this.backTopSpines.rotateAngleX = (float) (-Math.PI / 4);
      this.frontRightSpines = new ЭЩ(this, 8, 16);
      this.frontRightSpines.addBox(-1.0F, -5.0F, 0.0F, 1.0F, 5.0F, 1.0F);
      this.frontRightSpines.setRotationPoint(-2.5F, 22.0F, -2.5F);
      this.frontRightSpines.rotateAngleY = (float) (-Math.PI / 4);
      this.backRightSpines = new ЭЩ(this, 8, 16);
      this.backRightSpines.addBox(-1.0F, -5.0F, 0.0F, 1.0F, 5.0F, 1.0F);
      this.backRightSpines.setRotationPoint(-2.5F, 22.0F, 2.5F);
      this.backRightSpines.rotateAngleY = (float) (Math.PI / 4);
      this.backLeftSpines = new ЭЩ(this, 4, 16);
      this.backLeftSpines.addBox(0.0F, -5.0F, 0.0F, 1.0F, 5.0F, 1.0F);
      this.backLeftSpines.setRotationPoint(2.5F, 22.0F, 2.5F);
      this.backLeftSpines.rotateAngleY = (float) (-Math.PI / 4);
      this.frontLeftSpines = new ЭЩ(this, 0, 16);
      this.frontLeftSpines.addBox(0.0F, -5.0F, 0.0F, 1.0F, 5.0F, 1.0F);
      this.frontLeftSpines.setRotationPoint(2.5F, 22.0F, -2.5F);
      this.frontLeftSpines.rotateAngleY = (float) (Math.PI / 4);
      this.backBottomSpine = new ЭЩ(this, 8, 22);
      this.backBottomSpine.addBox(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.backBottomSpine.setRotationPoint(0.5F, 22.0F, 2.5F);
      this.backBottomSpine.rotateAngleX = (float) (Math.PI / 4);
      this.frontBottomSpines = new ЭЩ(this, 17, 21);
      this.frontBottomSpines.addBox(-2.5F, 0.0F, 0.0F, 5.0F, 1.0F, 1.0F);
      this.frontBottomSpines.setRotationPoint(0.0F, 22.0F, -2.5F);
      this.frontBottomSpines.rotateAngleX = (float) (-Math.PI / 4);
   }
}
