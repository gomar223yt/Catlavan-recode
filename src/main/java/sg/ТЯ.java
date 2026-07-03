package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ТЯ extends рИ implements Consumer {
   int textureWidth = 64;
   int textureHeight = 64;
   ЭЩ body = new ЭЩ(this, 0, 8);
   ЭЩ tail1;
   ЭЩ tail2;
   ЭЩ leftWingBody;
   ЭЩ leftWing;
   ЭЩ rightWingBody;
   ЭЩ rightWing;

   public ТЯ() {
      this.body.addBox(-3.0F, -2.0F, -8.0F, 5.0F, 3.0F, 9.0F);
      this.tail1 = new ЭЩ(this, 3, 20);
      this.tail1.addBox(-2.0F, 0.0F, 0.0F, 3.0F, 2.0F, 6.0F);
      this.tail1.setRotationPoint(0.0F, -2.0F, 1.0F);
      this.body.addChild(this.tail1);
      this.tail2 = new ЭЩ(this, 4, 29);
      this.tail2.addBox(-1.0F, 0.0F, 0.0F, 1.0F, 1.0F, 6.0F);
      this.tail2.setRotationPoint(0.0F, 0.5F, 6.0F);
      this.tail1.addChild(this.tail2);
      this.leftWingBody = new ЭЩ(this, 23, 12);
      this.leftWingBody.addBox(0.0F, 0.0F, 0.0F, 6.0F, 2.0F, 9.0F);
      this.leftWingBody.setRotationPoint(2.0F, -2.0F, -8.0F);
      this.leftWing = new ЭЩ(this, 16, 24);
      this.leftWing.addBox(0.0F, 0.0F, 0.0F, 13.0F, 1.0F, 9.0F);
      this.leftWing.setRotationPoint(6.0F, 0.0F, 0.0F);
      this.leftWingBody.addChild(this.leftWing);
      this.rightWingBody = new ЭЩ(this, 23, 12);
      this.rightWingBody.mirror = true;
      this.rightWingBody.addBox(-6.0F, 0.0F, 0.0F, 6.0F, 2.0F, 9.0F);
      this.rightWingBody.setRotationPoint(-3.0F, -2.0F, -8.0F);
      this.rightWing = new ЭЩ(this, 16, 24);
      this.rightWing.mirror = true;
      this.rightWing.addBox(-13.0F, 0.0F, 0.0F, 13.0F, 1.0F, 9.0F);
      this.rightWing.setRotationPoint(-6.0F, 0.0F, 0.0F);
      this.rightWingBody.addChild(this.rightWing);
      this.leftWingBody.rotateAngleZ = 0.1F;
      this.leftWing.rotateAngleZ = 0.1F;
      this.rightWingBody.rotateAngleZ = -0.1F;
      this.rightWing.rotateAngleZ = -0.1F;
      this.body.rotateAngleX = -0.1F;
      ЭЩ var1 = new ЭЩ(this, 0, 0);
      var1.addBox(-4.0F, -2.0F, -5.0F, 7.0F, 3.0F, 5.0F);
      var1.setRotationPoint(0.0F, 1.0F, -7.0F);
      var1.rotateAngleX = 0.2F;
      this.body.addChild(var1);
      this.body.addChild(this.leftWingBody);
      this.body.addChild(this.rightWingBody);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = ((float)(var1.getEntityId() * 3) + var4) * 0.13F;
      float var8 = 16.0F;
      this.leftWingBody.rotateAngleZ = УХ.cos(var7) * 16.0F * (float) (Math.PI / 180.0);
      this.leftWing.rotateAngleZ = УХ.cos(var7) * 16.0F * (float) (Math.PI / 180.0);
      this.rightWingBody.rotateAngleZ = -this.leftWingBody.rotateAngleZ;
      this.rightWing.rotateAngleZ = -this.leftWing.rotateAngleZ;
      this.tail1.rotateAngleX = -(5.0F + УХ.cos(var7 * 2.0F) * 5.0F) * (float) (Math.PI / 180.0);
      this.tail2.rotateAngleX = -(5.0F + УХ.cos(var7 * 2.0F) * 5.0F) * (float) (Math.PI / 180.0);
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body);
   }
}
