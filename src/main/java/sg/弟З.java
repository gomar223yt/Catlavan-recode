package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import java.util.function.Consumer;

public class 弟З extends ШС implements Consumer, Гг, зЙ {
   ЭЩ rightWing;
   ЭЩ leftWing;
   ЭЩ bipedRightArm;
   ЭЩ bipedLeftArm;
   ЭЩ bipedRightLeg;
   ЭЩ bipedLeftLeg;
   ЭЩ bipedHeadwear;

   @Override
   protected Iterable getBodyParts() {
      return Iterables.concat(super.getBodyParts(), ImmutableList.of(this.rightWing, this.leftWing));
   }

   public void setRotationAngles(кш var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles((ск)var1, var2, var3, var4, var5, var6);
      if (var1.isCharging()) {
         if (var1.getHeldItemMainhand().isEmpty()) {
            this.bipedRightArm.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
            this.bipedLeftArm.rotateAngleX = (float) (Math.PI * 3.0 / 2.0);
         } else if (var1.getPrimaryHand() == аь.RIGHT) {
            this.bipedRightArm.rotateAngleX = 3.7699115F;
         } else {
            this.bipedLeftArm.rotateAngleX = 3.7699115F;
         }
      }

      this.bipedRightLeg.rotateAngleX += (float) (Math.PI / 5);
      this.rightWing.rotationPointZ = 2.0F;
      this.leftWing.rotationPointZ = 2.0F;
      this.rightWing.rotationPointY = 1.0F;
      this.leftWing.rotationPointY = 1.0F;
      this.rightWing.rotateAngleY = 0.47123894F + УХ.cos(var4 * 0.8F) * (float) Math.PI * 0.05F;
      this.leftWing.rotateAngleY = -this.rightWing.rotateAngleY;
      this.leftWing.rotateAngleZ = -0.47123894F;
      this.leftWing.rotateAngleX = 0.47123894F;
      this.rightWing.rotateAngleX = 0.47123894F;
      this.rightWing.rotateAngleZ = 0.47123894F;
   }

   public 弟З() {
      super(0.0F, 0.0F, 64, 64);
      this.bipedLeftLeg.showModel = false;
      this.bipedHeadwear.showModel = false;
      this.bipedRightLeg = new ЭЩ(this, 32, 0);
      this.bipedRightLeg.addBox(-1.0F, -1.0F, -2.0F, 6.0F, 10.0F, 4.0F, 0.0F);
      this.bipedRightLeg.setRotationPoint(-1.9F, 12.0F, 0.0F);
      this.rightWing = new ЭЩ(this, 0, 32);
      this.rightWing.addBox(-20.0F, 0.0F, 0.0F, 20.0F, 12.0F, 1.0F);
      this.leftWing = new ЭЩ(this, 0, 32);
      this.leftWing.mirror = true;
      this.leftWing.addBox(0.0F, 0.0F, 0.0F, 20.0F, 12.0F, 1.0F);
   }
}
