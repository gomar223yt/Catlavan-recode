package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class оЕ extends 西ы implements Consumer {
   ЭЩ body;
   ЭЩ rightLeg;
   ЭЩ leftLeg;
   ЭЩ rightWing;
   ЭЩ leftWing;
   ЭЩ head;
   ЭЩ bill;
   ЭЩ chin;

   @Override
   protected Iterable getBodyParts() {
      return ImmutableList.of(this.body, this.rightLeg, this.leftLeg, this.rightWing, this.leftWing);
   }

   public оЕ() {
      byte var1 = 16;
      this.head = new ЭЩ(this, 0, 0);
      this.head.addBox(-2.0F, -6.0F, -2.0F, 4.0F, 6.0F, 3.0F, 0.0F);
      this.head.setRotationPoint(0.0F, 15.0F, -4.0F);
      this.bill = new ЭЩ(this, 14, 0);
      this.bill.addBox(-2.0F, -4.0F, -4.0F, 4.0F, 2.0F, 2.0F, 0.0F);
      this.bill.setRotationPoint(0.0F, 15.0F, -4.0F);
      this.chin = new ЭЩ(this, 14, 4);
      this.chin.addBox(-1.0F, -2.0F, -3.0F, 2.0F, 2.0F, 2.0F, 0.0F);
      this.chin.setRotationPoint(0.0F, 15.0F, -4.0F);
      this.body = new ЭЩ(this, 0, 9);
      this.body.addBox(-3.0F, -4.0F, -3.0F, 6.0F, 8.0F, 6.0F, 0.0F);
      this.body.setRotationPoint(0.0F, 16.0F, 0.0F);
      this.rightLeg = new ЭЩ(this, 26, 0);
      this.rightLeg.addBox(-1.0F, 0.0F, -3.0F, 3.0F, 5.0F, 3.0F);
      this.rightLeg.setRotationPoint(-2.0F, 19.0F, 1.0F);
      this.leftLeg = new ЭЩ(this, 26, 0);
      this.leftLeg.addBox(-1.0F, 0.0F, -3.0F, 3.0F, 5.0F, 3.0F);
      this.leftLeg.setRotationPoint(1.0F, 19.0F, 1.0F);
      this.rightWing = new ЭЩ(this, 24, 13);
      this.rightWing.addBox(0.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F);
      this.rightWing.setRotationPoint(-4.0F, 13.0F, 0.0F);
      this.leftWing = new ЭЩ(this, 24, 13);
      this.leftWing.addBox(-1.0F, 0.0F, -3.0F, 1.0F, 4.0F, 6.0F);
      this.leftWing.setRotationPoint(4.0F, 13.0F, 0.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.bill.rotateAngleX = this.head.rotateAngleX;
      this.bill.rotateAngleY = this.head.rotateAngleY;
      this.chin.rotateAngleX = this.head.rotateAngleX;
      this.chin.rotateAngleY = this.head.rotateAngleY;
      this.body.rotateAngleX = (float) (Math.PI / 2);
      this.rightLeg.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.leftLeg.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.rightWing.rotateAngleZ = var4;
      this.leftWing.rotateAngleZ = -var4;
   }

   @Override
   protected Iterable getHeadParts() {
      return ImmutableList.of(this.head, this.bill, this.chin);
   }
}
