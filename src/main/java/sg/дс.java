package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class дс extends рИ implements Consumer {
   int textureWidth = 32;
   int textureHeight = 32;
   ЭЩ body = new ЭЩ(this, 2, 8);
   ЭЩ tail;
   ЭЩ wingLeft;
   ЭЩ wingRight;
   ЭЩ head;
   ЭЩ head2;
   ЭЩ beak1;
   ЭЩ beak2;
   ЭЩ feather;
   ЭЩ legLeft;
   ЭЩ legRight;

   private static Дщ getParrotState(юБ var0) {
      if (var0.isPartying()) {
         return Дщ.PARTY;
      } else if (var0.isSleeping()) {
         return Дщ.SITTING;
      } else {
         return var0.isFlying() ? Дщ.FLYING : Дщ.STANDING;
      }
   }

   public void renderOnShoulder(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8, int var9) {
      this.setLivingAnimations(Дщ.ON_SHOULDER);
      this.setRotationAngles(Дщ.ON_SHOULDER, var9, var5, var6, 0.0F, var7, var8);
      this.getParts().forEach(var4x -> var4x.render(var1, var2, var3, var4));
   }

   public дс() {
      this.body.addBox(-1.5F, 0.0F, -1.5F, 3.0F, 6.0F, 3.0F);
      this.body.setRotationPoint(0.0F, 16.5F, -3.0F);
      this.tail = new ЭЩ(this, 22, 1);
      this.tail.addBox(-1.5F, -1.0F, -1.0F, 3.0F, 4.0F, 1.0F);
      this.tail.setRotationPoint(0.0F, 21.07F, 1.16F);
      this.wingLeft = new ЭЩ(this, 19, 8);
      this.wingLeft.addBox(-0.5F, 0.0F, -1.5F, 1.0F, 5.0F, 3.0F);
      this.wingLeft.setRotationPoint(1.5F, 16.94F, -2.76F);
      this.wingRight = new ЭЩ(this, 19, 8);
      this.wingRight.addBox(-0.5F, 0.0F, -1.5F, 1.0F, 5.0F, 3.0F);
      this.wingRight.setRotationPoint(-1.5F, 16.94F, -2.76F);
      this.head = new ЭЩ(this, 2, 2);
      this.head.addBox(-1.0F, -1.5F, -1.0F, 2.0F, 3.0F, 2.0F);
      this.head.setRotationPoint(0.0F, 15.69F, -2.76F);
      this.head2 = new ЭЩ(this, 10, 0);
      this.head2.addBox(-1.0F, -0.5F, -2.0F, 2.0F, 1.0F, 4.0F);
      this.head2.setRotationPoint(0.0F, -2.0F, -1.0F);
      this.head.addChild(this.head2);
      this.beak1 = new ЭЩ(this, 11, 7);
      this.beak1.addBox(-0.5F, -1.0F, -0.5F, 1.0F, 2.0F, 1.0F);
      this.beak1.setRotationPoint(0.0F, -0.5F, -1.5F);
      this.head.addChild(this.beak1);
      this.beak2 = new ЭЩ(this, 16, 7);
      this.beak2.addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F);
      this.beak2.setRotationPoint(0.0F, -1.75F, -2.45F);
      this.head.addChild(this.beak2);
      this.feather = new ЭЩ(this, 2, 18);
      this.feather.addBox(0.0F, -4.0F, -2.0F, 0.0F, 5.0F, 4.0F);
      this.feather.setRotationPoint(0.0F, -2.15F, 0.15F);
      this.head.addChild(this.feather);
      this.legLeft = new ЭЩ(this, 14, 18);
      this.legLeft.addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F);
      this.legLeft.setRotationPoint(1.0F, 22.0F, -1.05F);
      this.legRight = new ЭЩ(this, 14, 18);
      this.legRight.addBox(-0.5F, 0.0F, -0.5F, 1.0F, 2.0F, 1.0F);
      this.legRight.setRotationPoint(-1.0F, 22.0F, -1.05F);
   }

   public void setRotationAngles(юБ var1, float var2, float var3, float var4, float var5, float var6) {
      this.setRotationAngles(getParrotState(var1), var1.ticksExisted, var2, var3, var4, var5, var6);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void setRotationAngles(Дщ var1, int var2, float var3, float var4, float var5, float var6, float var7) {
      this.head.rotateAngleX = var7 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleZ = 0.0F;
      this.head.rotationPointX = 0.0F;
      this.body.rotationPointX = 0.0F;
      this.tail.rotationPointX = 0.0F;
      this.wingRight.rotationPointX = -1.5F;
      this.wingLeft.rotationPointX = 1.5F;
      switch (Ьв.$SwitchMap$net$minecraft$client$renderer$entity$model$ParrotModel$State[var1.ordinal()]) {
         case 1:
            break;
         case 2:
            float var8 = УХ.cos((float)var2);
            float var9 = УХ.sin((float)var2);
            this.head.rotationPointX = var8;
            this.head.rotationPointY = 15.69F + var9;
            this.head.rotateAngleX = 0.0F;
            this.head.rotateAngleY = 0.0F;
            this.head.rotateAngleZ = УХ.sin((float)var2) * 0.4F;
            this.body.rotationPointX = var8;
            this.body.rotationPointY = 16.5F + var9;
            this.wingLeft.rotateAngleZ = -0.0873F - var5;
            this.wingLeft.rotationPointX = 1.5F + var8;
            this.wingLeft.rotationPointY = 16.94F + var9;
            this.wingRight.rotateAngleZ = 0.0873F + var5;
            this.wingRight.rotationPointX = -1.5F + var8;
            this.wingRight.rotationPointY = 16.94F + var9;
            this.tail.rotationPointX = var8;
            this.tail.rotationPointY = 21.07F + var9;
            break;
         case 3:
            this.legLeft.rotateAngleX = this.legLeft.rotateAngleX + УХ.cos(var3 * 0.6662F) * 1.4F * var4;
            this.legRight.rotateAngleX = this.legRight.rotateAngleX + УХ.cos(var3 * 0.6662F + (float) Math.PI) * 1.4F * var4;
         case 4:
         case 5:
         default:
            float var10 = var5 * 0.3F;
            this.head.rotationPointY = 15.69F + var10;
            this.tail.rotateAngleX = 1.015F + УХ.cos(var3 * 0.6662F) * 0.3F * var4;
            this.tail.rotationPointY = 21.07F + var10;
            this.body.rotationPointY = 16.5F + var10;
            this.wingLeft.rotateAngleZ = -0.0873F - var5;
            this.wingLeft.rotationPointY = 16.94F + var10;
            this.wingRight.rotateAngleZ = 0.0873F + var5;
            this.wingRight.rotationPointY = 16.94F + var10;
            this.legLeft.rotationPointY = 22.0F + var10;
            this.legRight.rotationPointY = 22.0F + var10;
      }
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.body, this.wingLeft, this.wingRight, this.tail, this.head, this.legLeft, this.legRight);
   }

   public void setLivingAnimations(юБ var1, float var2, float var3, float var4) {
      this.setLivingAnimations(getParrotState(var1));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void setLivingAnimations(Дщ var1) {
      this.feather.rotateAngleX = -0.2214F;
      this.body.rotateAngleX = 0.4937F;
      this.wingLeft.rotateAngleX = (float) -Math.PI * 2.0F / 9.0F;
      this.wingLeft.rotateAngleY = (float) -Math.PI;
      this.wingRight.rotateAngleX = (float) -Math.PI * 2.0F / 9.0F;
      this.wingRight.rotateAngleY = (float) -Math.PI;
      this.legLeft.rotateAngleX = -0.0299F;
      this.legRight.rotateAngleX = -0.0299F;
      this.legLeft.rotationPointY = 22.0F;
      this.legRight.rotationPointY = 22.0F;
      this.legLeft.rotateAngleZ = 0.0F;
      this.legRight.rotateAngleZ = 0.0F;
      switch (Ьв.$SwitchMap$net$minecraft$client$renderer$entity$model$ParrotModel$State[var1.ordinal()]) {
         case 1:
            float var2 = 1.9F;
            this.head.rotationPointY = 17.59F;
            this.tail.rotateAngleX = 1.5388988F;
            this.tail.rotationPointY = 22.97F;
            this.body.rotationPointY = 18.4F;
            this.wingLeft.rotateAngleZ = -0.0873F;
            this.wingLeft.rotationPointY = 18.84F;
            this.wingRight.rotateAngleZ = 0.0873F;
            this.wingRight.rotationPointY = 18.84F;
            this.legLeft.rotationPointY++;
            this.legRight.rotationPointY++;
            this.legLeft.rotateAngleX++;
            this.legRight.rotateAngleX++;
            break;
         case 2:
            this.legLeft.rotateAngleZ = (float) (-Math.PI / 9);
            this.legRight.rotateAngleZ = (float) (Math.PI / 9);
         case 3:
         case 5:
         default:
            break;
         case 4:
            this.legLeft.rotateAngleX += (float) Math.PI * 2.0F / 9.0F;
            this.legRight.rotateAngleX += (float) Math.PI * 2.0F / 9.0F;
      }
   }
}
