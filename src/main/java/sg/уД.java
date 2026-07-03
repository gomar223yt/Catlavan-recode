package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class уД extends рИ implements Consumer {
   ЭЩ head;
   ЭЩ rightHand;
   ЭЩ leftHand;
   ЭЩ body;
   ЭЩ bottomBody;

   public уД() {
      float var1 = 4.0F;
      float var2 = 0.0F;
      this.head = new ЭЩ(this, 0, 0).setTextureSize(64, 64);
      this.head.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, -0.5F);
      this.head.setRotationPoint(0.0F, 4.0F, 0.0F);
      this.rightHand = new ЭЩ(this, 32, 0).setTextureSize(64, 64);
      this.rightHand.addBox(-1.0F, 0.0F, -1.0F, 12.0F, 2.0F, 2.0F, -0.5F);
      this.rightHand.setRotationPoint(0.0F, 6.0F, 0.0F);
      this.leftHand = new ЭЩ(this, 32, 0).setTextureSize(64, 64);
      this.leftHand.addBox(-1.0F, 0.0F, -1.0F, 12.0F, 2.0F, 2.0F, -0.5F);
      this.leftHand.setRotationPoint(0.0F, 6.0F, 0.0F);
      this.body = new ЭЩ(this, 0, 16).setTextureSize(64, 64);
      this.body.addBox(-5.0F, -10.0F, -5.0F, 10.0F, 10.0F, 10.0F, -0.5F);
      this.body.setRotationPoint(0.0F, 13.0F, 0.0F);
      this.bottomBody = new ЭЩ(this, 0, 36).setTextureSize(64, 64);
      this.bottomBody.addBox(-6.0F, -12.0F, -6.0F, 12.0F, 12.0F, 12.0F, -0.5F);
      this.bottomBody.setRotationPoint(0.0F, 24.0F, 0.0F);
   }

   public ЭЩ func_205070_a() {
      return this.head;
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body, this.bottomBody, this.head, this.rightHand, this.leftHand);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.body.rotateAngleY = var5 * (float) (Math.PI / 180.0) * 0.25F;
      float var7 = УХ.sin(this.body.rotateAngleY);
      float var8 = УХ.cos(this.body.rotateAngleY);
      this.rightHand.rotateAngleZ = 1.0F;
      this.leftHand.rotateAngleZ = -1.0F;
      this.rightHand.rotateAngleY = 0.0F + this.body.rotateAngleY;
      this.leftHand.rotateAngleY = (float) Math.PI + this.body.rotateAngleY;
      this.rightHand.rotationPointX = var8 * 5.0F;
      this.rightHand.rotationPointZ = -var7 * 5.0F;
      this.leftHand.rotationPointX = -var8 * 5.0F;
      this.leftHand.rotationPointZ = var7 * 5.0F;
   }
}
