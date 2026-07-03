package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class ТХ extends рИ implements Consumer {
   ЭЩ batHead;
   ЭЩ batRightWing;
   ЭЩ batLeftWing;
   ЭЩ batBody;
   ЭЩ batOuterRightWing;
   ЭЩ batOuterLeftWing;
   int textureWidth = 64;
   int textureHeight = 64;

   public void setRotationAngles(чх var1, float var2, float var3, float var4, float var5, float var6) {
      if (var1.getIsBatHanging()) {
         this.batHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
         this.batHead.rotateAngleY = (float) Math.PI - var5 * (float) (Math.PI / 180.0);
         this.batHead.rotateAngleZ = (float) Math.PI;
         this.batHead.setRotationPoint(0.0F, -2.0F, 0.0F);
         this.batRightWing.setRotationPoint(-3.0F, 0.0F, 3.0F);
         this.batLeftWing.setRotationPoint(3.0F, 0.0F, 3.0F);
         this.batBody.rotateAngleX = (float) Math.PI;
         this.batRightWing.rotateAngleX = (float) (-Math.PI / 20);
         this.batRightWing.rotateAngleY = (float) (-Math.PI * 2.0 / 5.0);
         this.batOuterRightWing.rotateAngleY = -1.7278761F;
         this.batLeftWing.rotateAngleX = this.batRightWing.rotateAngleX;
         this.batLeftWing.rotateAngleY = -this.batRightWing.rotateAngleY;
         this.batOuterLeftWing.rotateAngleY = -this.batOuterRightWing.rotateAngleY;
      } else {
         this.batHead.rotateAngleX = var6 * (float) (Math.PI / 180.0);
         this.batHead.rotateAngleY = var5 * (float) (Math.PI / 180.0);
         this.batHead.rotateAngleZ = 0.0F;
         this.batHead.setRotationPoint(0.0F, 0.0F, 0.0F);
         this.batRightWing.setRotationPoint(0.0F, 0.0F, 0.0F);
         this.batLeftWing.setRotationPoint(0.0F, 0.0F, 0.0F);
         this.batBody.rotateAngleX = (float) (Math.PI / 4) + УХ.cos(var4 * 0.1F) * 0.15F;
         this.batBody.rotateAngleY = 0.0F;
         this.batRightWing.rotateAngleY = УХ.cos(var4 * 1.3F) * (float) Math.PI * 0.25F;
         this.batLeftWing.rotateAngleY = -this.batRightWing.rotateAngleY;
         this.batOuterRightWing.rotateAngleY = this.batRightWing.rotateAngleY * 0.5F;
         this.batOuterLeftWing.rotateAngleY = -this.batRightWing.rotateAngleY * 0.5F;
      }
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.batHead, this.batBody);
   }

   public ТХ() {
      this.batHead = new ЭЩ(this, 0, 0);
      this.batHead.addBox(-3.0F, -3.0F, -3.0F, 6.0F, 6.0F, 6.0F);
      ЭЩ var1 = new ЭЩ(this, 24, 0);
      var1.addBox(-4.0F, -6.0F, -2.0F, 3.0F, 4.0F, 1.0F);
      this.batHead.addChild(var1);
      ЭЩ var2 = new ЭЩ(this, 24, 0);
      var2.mirror = true;
      var2.addBox(1.0F, -6.0F, -2.0F, 3.0F, 4.0F, 1.0F);
      this.batHead.addChild(var2);
      this.batBody = new ЭЩ(this, 0, 16);
      this.batBody.addBox(-3.0F, 4.0F, -3.0F, 6.0F, 12.0F, 6.0F);
      this.batBody.setTextureOffset(0, 34).addBox(-5.0F, 16.0F, 0.0F, 10.0F, 6.0F, 1.0F);
      this.batRightWing = new ЭЩ(this, 42, 0);
      this.batRightWing.addBox(-12.0F, 1.0F, 1.5F, 10.0F, 16.0F, 1.0F);
      this.batOuterRightWing = new ЭЩ(this, 24, 16);
      this.batOuterRightWing.setRotationPoint(-12.0F, 1.0F, 1.5F);
      this.batOuterRightWing.addBox(-8.0F, 1.0F, 0.0F, 8.0F, 12.0F, 1.0F);
      this.batLeftWing = new ЭЩ(this, 42, 0);
      this.batLeftWing.mirror = true;
      this.batLeftWing.addBox(2.0F, 1.0F, 1.5F, 10.0F, 16.0F, 1.0F);
      this.batOuterLeftWing = new ЭЩ(this, 24, 16);
      this.batOuterLeftWing.mirror = true;
      this.batOuterLeftWing.setRotationPoint(12.0F, 1.0F, 1.5F);
      this.batOuterLeftWing.addBox(0.0F, 1.0F, 0.0F, 8.0F, 12.0F, 1.0F);
      this.batBody.addChild(this.batRightWing);
      this.batBody.addChild(this.batLeftWing);
      this.batRightWing.addChild(this.batOuterRightWing);
      this.batLeftWing.addChild(this.batOuterLeftWing);
   }
}
