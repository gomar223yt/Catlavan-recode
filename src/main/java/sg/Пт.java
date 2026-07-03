package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Пт extends рИ implements Consumer {
   int textureWidth = 32;
   int textureHeight = 32;
   ЭЩ body;
   ЭЩ rightEye;
   ЭЩ leftEye;
   ЭЩ tail;
   ЭЩ rightFin;
   ЭЩ leftFin;

   public Пт() {
      byte var1 = 23;
      this.body = new ЭЩ(this, 0, 27);
      this.body.addBox(-1.5F, -2.0F, -1.5F, 3.0F, 2.0F, 3.0F);
      this.body.setRotationPoint(0.0F, 23.0F, 0.0F);
      this.rightEye = new ЭЩ(this, 24, 6);
      this.rightEye.addBox(-1.5F, 0.0F, -1.5F, 1.0F, 1.0F, 1.0F);
      this.rightEye.setRotationPoint(0.0F, 20.0F, 0.0F);
      this.leftEye = new ЭЩ(this, 28, 6);
      this.leftEye.addBox(0.5F, 0.0F, -1.5F, 1.0F, 1.0F, 1.0F);
      this.leftEye.setRotationPoint(0.0F, 20.0F, 0.0F);
      this.tail = new ЭЩ(this, -3, 0);
      this.tail.addBox(-1.5F, 0.0F, 0.0F, 3.0F, 0.0F, 3.0F);
      this.tail.setRotationPoint(0.0F, 22.0F, 1.5F);
      this.rightFin = new ЭЩ(this, 25, 0);
      this.rightFin.addBox(-1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 2.0F);
      this.rightFin.setRotationPoint(-1.5F, 22.0F, -1.5F);
      this.leftFin = new ЭЩ(this, 25, 0);
      this.leftFin.addBox(0.0F, 0.0F, 0.0F, 1.0F, 0.0F, 2.0F);
      this.leftFin.setRotationPoint(1.5F, 22.0F, -1.5F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.rightFin.rotateAngleZ = -0.2F + 0.4F * УХ.sin(var4 * 0.2F);
      this.leftFin.rotateAngleZ = 0.2F - 0.4F * УХ.sin(var4 * 0.2F);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body, this.rightEye, this.leftEye, this.tail, this.rightFin, this.leftFin);
   }
}
