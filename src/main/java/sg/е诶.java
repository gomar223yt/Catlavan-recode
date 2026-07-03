package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class е诶 extends рИ implements Consumer {
   ЭЩ body;
   ЭЩ tail;
   ЭЩ tailFin;
   int textureWidth = 64;
   int textureHeight = 64;

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.body.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.body.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      if (ЪЮ.horizontalMag(var1.getMotion()) > 1.0E-7) {
         this.body.rotateAngleX = this.body.rotateAngleX + -0.05F + -0.05F * УХ.cos(var4 * 0.3F);
         this.tail.rotateAngleX = -0.1F * УХ.cos(var4 * 0.3F);
         this.tailFin.rotateAngleX = -0.2F * УХ.cos(var4 * 0.3F);
      }
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body);
   }

   public е诶() {
      float var1 = 18.0F;
      float var2 = -8.0F;
      this.body = new ЭЩ(this, 22, 0);
      this.body.addBox(-4.0F, -7.0F, 0.0F, 8.0F, 7.0F, 13.0F);
      this.body.setRotationPoint(0.0F, 22.0F, -5.0F);
      ЭЩ var3 = new ЭЩ(this, 51, 0);
      var3.addBox(-0.5F, 0.0F, 8.0F, 1.0F, 4.0F, 5.0F);
      var3.rotateAngleX = (float) (Math.PI / 3);
      this.body.addChild(var3);
      ЭЩ var4 = new ЭЩ(this, 48, 20);
      var4.mirror = true;
      var4.addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 7.0F);
      var4.setRotationPoint(2.0F, -2.0F, 4.0F);
      var4.rotateAngleX = (float) (Math.PI / 3);
      var4.rotateAngleZ = (float) (Math.PI * 2.0 / 3.0);
      this.body.addChild(var4);
      ЭЩ var5 = new ЭЩ(this, 48, 20);
      var5.addBox(-0.5F, -4.0F, 0.0F, 1.0F, 4.0F, 7.0F);
      var5.setRotationPoint(-2.0F, -2.0F, 4.0F);
      var5.rotateAngleX = (float) (Math.PI / 3);
      var5.rotateAngleZ = (float) (-Math.PI * 2.0 / 3.0);
      this.body.addChild(var5);
      this.tail = new ЭЩ(this, 0, 19);
      this.tail.addBox(-2.0F, -2.5F, 0.0F, 4.0F, 5.0F, 11.0F);
      this.tail.setRotationPoint(0.0F, -2.5F, 11.0F);
      this.tail.rotateAngleX = -0.10471976F;
      this.body.addChild(this.tail);
      this.tailFin = new ЭЩ(this, 19, 20);
      this.tailFin.addBox(-5.0F, -0.5F, 0.0F, 10.0F, 1.0F, 6.0F);
      this.tailFin.setRotationPoint(0.0F, 0.0F, 9.0F);
      this.tailFin.rotateAngleX = 0.0F;
      this.tail.addChild(this.tailFin);
      ЭЩ var6 = new ЭЩ(this, 0, 0);
      var6.addBox(-4.0F, -3.0F, -3.0F, 8.0F, 7.0F, 6.0F);
      var6.setRotationPoint(0.0F, -4.0F, -3.0F);
      ЭЩ var7 = new ЭЩ(this, 0, 13);
      var7.addBox(-1.0F, 2.0F, -7.0F, 2.0F, 2.0F, 4.0F);
      var6.addChild(var7);
      this.body.addChild(var6);
   }
}
