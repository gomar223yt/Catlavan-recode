package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class я_ extends рИ implements Consumer, зЙ, Гг {
   ЭЩ head;
   ЭЩ arms;
   boolean isSitting;
   ЭЩ rightArm;
   ЭЩ leftArm;
   ЭЩ field_217143_g;
   ЭЩ field_217144_h;
   float swingProgress;
   ЭЩ hat;
   ЭЩ body;

   public void setRotationAngles(Е9 var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.arms.rotationPointY = 3.0F;
      this.arms.rotationPointZ = -1.0F;
      this.arms.rotateAngleX = -0.75F;
      if (this.isSitting) {
         this.rightArm.rotateAngleX = (float) (-Math.PI / 5);
         this.rightArm.rotateAngleY = 0.0F;
         this.rightArm.rotateAngleZ = 0.0F;
         this.leftArm.rotateAngleX = (float) (-Math.PI / 5);
         this.leftArm.rotateAngleY = 0.0F;
         this.leftArm.rotateAngleZ = 0.0F;
         this.field_217143_g.rotateAngleX = -1.4137167F;
         this.field_217143_g.rotateAngleY = (float) (Math.PI / 10);
         this.field_217143_g.rotateAngleZ = 0.07853982F;
         this.field_217144_h.rotateAngleX = -1.4137167F;
         this.field_217144_h.rotateAngleY = (float) (-Math.PI / 10);
         this.field_217144_h.rotateAngleZ = -0.07853982F;
      } else {
         this.rightArm.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 2.0F * var3 * 0.5F;
         this.rightArm.rotateAngleY = 0.0F;
         this.rightArm.rotateAngleZ = 0.0F;
         this.leftArm.rotateAngleX = УХ.cos(var2 * 0.6662F) * 2.0F * var3 * 0.5F;
         this.leftArm.rotateAngleY = 0.0F;
         this.leftArm.rotateAngleZ = 0.0F;
         this.field_217143_g.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3 * 0.5F;
         this.field_217143_g.rotateAngleY = 0.0F;
         this.field_217143_g.rotateAngleZ = 0.0F;
         this.field_217144_h.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3 * 0.5F;
         this.field_217144_h.rotateAngleY = 0.0F;
         this.field_217144_h.rotateAngleZ = 0.0F;
      }

      Ч衣 var7 = var1.getArmPose();
      if (var7 == Ч衣.ATTACKING) {
         if (var1.getHeldItemMainhand().isEmpty()) {
            Цд.func_239105_a_(this.leftArm, this.rightArm, true, this.swingProgress, var4);
         } else {
            Цд.func_239103_a_(this.rightArm, this.leftArm, var1, this.swingProgress, var4);
         }
      } else if (var7 == Ч衣.SPELLCASTING) {
         this.rightArm.rotationPointZ = 0.0F;
         this.rightArm.rotationPointX = -5.0F;
         this.leftArm.rotationPointZ = 0.0F;
         this.leftArm.rotationPointX = 5.0F;
         this.rightArm.rotateAngleX = УХ.cos(var4 * 0.6662F) * 0.25F;
         this.leftArm.rotateAngleX = УХ.cos(var4 * 0.6662F) * 0.25F;
         this.rightArm.rotateAngleZ = (float) (Math.PI * 3.0 / 4.0);
         this.leftArm.rotateAngleZ = (float) (-Math.PI * 3.0 / 4.0);
         this.rightArm.rotateAngleY = 0.0F;
         this.leftArm.rotateAngleY = 0.0F;
      } else if (var7 == Ч衣.BOW_AND_ARROW) {
         this.rightArm.rotateAngleY = -0.1F + this.head.rotateAngleY;
         this.rightArm.rotateAngleX = (float) (-Math.PI / 2) + this.head.rotateAngleX;
         this.leftArm.rotateAngleX = -0.9424779F + this.head.rotateAngleX;
         this.leftArm.rotateAngleY = this.head.rotateAngleY - 0.4F;
         this.leftArm.rotateAngleZ = (float) (Math.PI / 2);
      } else if (var7 == Ч衣.CROSSBOW_HOLD) {
         Цд.func_239104_a_(this.rightArm, this.leftArm, this.head, true);
      } else if (var7 == Ч衣.CROSSBOW_CHARGE) {
         Цд.func_239102_a_(this.rightArm, this.leftArm, var1, true);
      } else if (var7 == Ч衣.CELEBRATING) {
         this.rightArm.rotationPointZ = 0.0F;
         this.rightArm.rotationPointX = -5.0F;
         this.rightArm.rotateAngleX = УХ.cos(var4 * 0.6662F) * 0.05F;
         this.rightArm.rotateAngleZ = 2.670354F;
         this.rightArm.rotateAngleY = 0.0F;
         this.leftArm.rotationPointZ = 0.0F;
         this.leftArm.rotationPointX = 5.0F;
         this.leftArm.rotateAngleX = УХ.cos(var4 * 0.6662F) * 0.05F;
         this.leftArm.rotateAngleZ = (float) (-Math.PI * 3.0 / 4.0);
         this.leftArm.rotateAngleY = 0.0F;
      }

      boolean var8 = var7 == Ч衣.CROSSED;
      this.arms.showModel = var8;
      this.leftArm.showModel = !var8;
      this.rightArm.showModel = !var8;
   }

   @Override
   public void translateHand(аь var1, MatrixStack var2) {
      this.getArm(var1).translateRotate(var2);
   }

   private ЭЩ getArm(аь var1) {
      return var1 == аь.LEFT ? this.leftArm : this.rightArm;
   }

   public ЭЩ func_205062_a() {
      return this.hat;
   }

   public я_(float var1, float var2, int var3, int var4) {
      this.head = new ЭЩ(this).setTextureSize(var3, var4);
      this.head.setRotationPoint(0.0F, 0.0F + var2, 0.0F);
      this.head.setTextureOffset(0, 0).addBox(-4.0F, -10.0F, -4.0F, 8.0F, 10.0F, 8.0F, var1);
      this.hat = new ЭЩ(this, 32, 0).setTextureSize(var3, var4);
      this.hat.addBox(-4.0F, -10.0F, -4.0F, 8.0F, 12.0F, 8.0F, var1 + 0.45F);
      this.head.addChild(this.hat);
      this.hat.showModel = false;
      ЭЩ var5 = new ЭЩ(this).setTextureSize(var3, var4);
      var5.setRotationPoint(0.0F, var2 - 2.0F, 0.0F);
      var5.setTextureOffset(24, 0).addBox(-1.0F, -1.0F, -6.0F, 2.0F, 4.0F, 2.0F, var1);
      this.head.addChild(var5);
      this.body = new ЭЩ(this).setTextureSize(var3, var4);
      this.body.setRotationPoint(0.0F, 0.0F + var2, 0.0F);
      this.body.setTextureOffset(16, 20).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 12.0F, 6.0F, var1);
      this.body.setTextureOffset(0, 38).addBox(-4.0F, 0.0F, -3.0F, 8.0F, 18.0F, 6.0F, var1 + 0.5F);
      this.arms = new ЭЩ(this).setTextureSize(var3, var4);
      this.arms.setRotationPoint(0.0F, 0.0F + var2 + 2.0F, 0.0F);
      this.arms.setTextureOffset(44, 22).addBox(-8.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, var1);
      ЭЩ var6 = new ЭЩ(this, 44, 22).setTextureSize(var3, var4);
      var6.mirror = true;
      var6.addBox(4.0F, -2.0F, -2.0F, 4.0F, 8.0F, 4.0F, var1);
      this.arms.addChild(var6);
      this.arms.setTextureOffset(40, 38).addBox(-4.0F, 2.0F, -2.0F, 8.0F, 4.0F, 4.0F, var1);
      this.field_217143_g = new ЭЩ(this, 0, 22).setTextureSize(var3, var4);
      this.field_217143_g.setRotationPoint(-2.0F, 12.0F + var2, 0.0F);
      this.field_217143_g.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.field_217144_h = new ЭЩ(this, 0, 22).setTextureSize(var3, var4);
      this.field_217144_h.mirror = true;
      this.field_217144_h.setRotationPoint(2.0F, 12.0F + var2, 0.0F);
      this.field_217144_h.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.rightArm = new ЭЩ(this, 40, 46).setTextureSize(var3, var4);
      this.rightArm.addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.rightArm.setRotationPoint(-5.0F, 2.0F + var2, 0.0F);
      this.leftArm = new ЭЩ(this, 40, 46).setTextureSize(var3, var4);
      this.leftArm.mirror = true;
      this.leftArm.addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, var1);
      this.leftArm.setRotationPoint(5.0F, 2.0F + var2, 0.0F);
   }

   @Override
   public ЭЩ getModelHead() {
      return this.head;
   }

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.head, this.body, this.field_217143_g, this.field_217144_h, this.arms, this.rightArm, this.leftArm);
   }
}
