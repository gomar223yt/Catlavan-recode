package sg;

import com.google.common.collect.ImmutableList;
import java.util.function.Consumer;

public class Фб extends рИ implements Consumer {
   ЭЩ head;
   ЭЩ body;
   ЭЩ leg1;
   ЭЩ leg2;
   ЭЩ leg3;
   ЭЩ leg4;
   ЭЩ creeperArmor;

   @Override
   public Iterable getParts() {
      return ImmutableList.of(this.head, this.body, this.leg1, this.leg2, this.leg3, this.leg4);
   }

   public Фб(float var1) {
      byte var2 = 6;
      this.head = new ЭЩ(this, 0, 0);
      this.head.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, var1);
      this.head.setRotationPoint(0.0F, 6.0F, 0.0F);
      this.creeperArmor = new ЭЩ(this, 32, 0);
      this.creeperArmor.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, var1 + 0.5F);
      this.creeperArmor.setRotationPoint(0.0F, 6.0F, 0.0F);
      this.body = new ЭЩ(this, 16, 16);
      this.body.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, var1);
      this.body.setRotationPoint(0.0F, 6.0F, 0.0F);
      this.leg1 = new ЭЩ(this, 0, 16);
      this.leg1.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, var1);
      this.leg1.setRotationPoint(-2.0F, 18.0F, 4.0F);
      this.leg2 = new ЭЩ(this, 0, 16);
      this.leg2.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, var1);
      this.leg2.setRotationPoint(2.0F, 18.0F, 4.0F);
      this.leg3 = new ЭЩ(this, 0, 16);
      this.leg3.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, var1);
      this.leg3.setRotationPoint(-2.0F, 18.0F, -4.0F);
      this.leg4 = new ЭЩ(this, 0, 16);
      this.leg4.addBox(-2.0F, 0.0F, -2.0F, 4.0F, 6.0F, 4.0F, var1);
      this.leg4.setRotationPoint(2.0F, 18.0F, -4.0F);
   }

   @Override
   public void setRotationAngles(ЪЮ var1, float var2, float var3, float var4, float var5, float var6) {
      this.head.rotateAngleY = var5 * (float) (Math.PI / 180.0);
      this.head.rotateAngleX = var6 * (float) (Math.PI / 180.0);
      this.leg1.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
      this.leg2.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.leg3.rotateAngleX = УХ.cos(var2 * 0.6662F + (float) Math.PI) * 1.4F * var3;
      this.leg4.rotateAngleX = УХ.cos(var2 * 0.6662F) * 1.4F * var3;
   }

   public Фб() {
      this(0.0F);
   }
}
