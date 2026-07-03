package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.Arrays;
import java.util.function.Consumer;

public class СШ extends рИ implements Consumer {
   int textureWidth = 64;
   int textureHeight = 64;
   ЭЩ[] upperBodyParts = new ЭЩ[3];
   ЭЩ[] heads;
   ImmutableList field_228297_f_;

   public СШ(float var1) {
      this.upperBodyParts[0] = new ЭЩ(this, 0, 16);
      this.upperBodyParts[0].addBox(-10.0F, 3.9F, -0.5F, 20.0F, 3.0F, 3.0F, var1);
      this.upperBodyParts[1] = new ЭЩ(this).setTextureSize(this.textureWidth, this.textureHeight);
      this.upperBodyParts[1].setRotationPoint(-2.0F, 6.9F, -0.5F);
      this.upperBodyParts[1].setTextureOffset(0, 22).addBox(0.0F, 0.0F, 0.0F, 3.0F, 10.0F, 3.0F, var1);
      this.upperBodyParts[1].setTextureOffset(24, 22).addBox(-4.0F, 1.5F, 0.5F, 11.0F, 2.0F, 2.0F, var1);
      this.upperBodyParts[1].setTextureOffset(24, 22).addBox(-4.0F, 4.0F, 0.5F, 11.0F, 2.0F, 2.0F, var1);
      this.upperBodyParts[1].setTextureOffset(24, 22).addBox(-4.0F, 6.5F, 0.5F, 11.0F, 2.0F, 2.0F, var1);
      this.upperBodyParts[2] = new ЭЩ(this, 12, 22);
      this.upperBodyParts[2].addBox(0.0F, 0.0F, 0.0F, 3.0F, 6.0F, 3.0F, var1);
      this.heads = new ЭЩ[3];
      this.heads[0] = new ЭЩ(this, 0, 0);
      this.heads[0].addBox(-4.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, var1);
      this.heads[1] = new ЭЩ(this, 32, 0);
      this.heads[1].addBox(-4.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, var1);
      this.heads[1].rotationPointX = -8.0F;
      this.heads[1].rotationPointY = 4.0F;
      this.heads[2] = new ЭЩ(this, 32, 0);
      this.heads[2].addBox(-4.0F, -4.0F, -4.0F, 6.0F, 6.0F, 6.0F, var1);
      this.heads[2].rotationPointX = 10.0F;
      this.heads[2].rotationPointY = 4.0F;
      Builder var2 = ImmutableList.builder();
      var2.addAll(Arrays.asList(this.heads));
      var2.addAll(Arrays.asList(this.upperBodyParts));
      this.field_228297_f_ = var2.build();
   }

   public void setLivingAnimations(Вэ var1, float var2, float var3, float var4) {
      for (int var5 = 1; var5 < 3; var5++) {
         this.heads[var5].rotateAngleY = (var1.getHeadYRotation(var5 - 1) - var1.renderYawOffset) * (float) (Math.PI / 180.0);
         this.heads[var5].rotateAngleX = var1.getHeadXRotation(var5 - 1) * (float) (Math.PI / 180.0);
      }
   }

   public void setRotationAngles(Вэ var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = УХ.cos(var4 * 0.1F);
      this.upperBodyParts[1].rotateAngleX = (0.065F + 0.05F * var7) * (float) Math.PI;
      this.upperBodyParts[2]
         .setRotationPoint(-2.0F, 6.9F + УХ.cos(this.upperBodyParts[1].rotateAngleX) * 10.0F, -0.5F + УХ.sin(this.upperBodyParts[1].rotateAngleX) * 10.0F);
      this.upperBodyParts[2].rotateAngleX = (0.265F + 0.1F * var7) * (float) Math.PI;
      this.heads[0].rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.heads[0].rotateAngleX = var6 * (float) (Math.PI / 180.0);
   }

   public ImmutableList getParts() {
      return this.field_228297_f_;
   }
}
