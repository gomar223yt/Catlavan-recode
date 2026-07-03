package sg;

import java.util.function.Consumer;

public class 8O extends ФК implements Consumer {
   ЭЩ field_199057_c = new ЭЩ(this, 26, 21);
   ЭЩ field_199058_d;
   ЭЩ body;

   public void setRotationAngles(衣0 var1, float var2, float var3, float var4, float var5, float var6) {
      super.setRotationAngles((У6)var1, var2, var3, var4, var5, var6);
      if (var1.hasChest()) {
         this.field_199057_c.showModel = true;
         this.field_199058_d.showModel = true;
      } else {
         this.field_199057_c.showModel = false;
         this.field_199058_d.showModel = false;
      }
   }

   public _O/* $VF was: 8O*/(float var1) {
      super(var1);
      this.field_199057_c.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 8.0F, 3.0F);
      this.field_199058_d = new ЭЩ(this, 26, 21);
      this.field_199058_d.addBox(-4.0F, 0.0F, -2.0F, 8.0F, 8.0F, 3.0F);
      this.field_199057_c.rotateAngleY = (float) (-Math.PI / 2);
      this.field_199058_d.rotateAngleY = (float) (Math.PI / 2);
      this.field_199057_c.setRotationPoint(6.0F, -8.0F, 0.0F);
      this.field_199058_d.setRotationPoint(-6.0F, -8.0F, 0.0F);
      this.body.addChild(this.field_199057_c);
      this.body.addChild(this.field_199058_d);
   }

   @Override
   protected void func_199047_a(ЭЩ var1) {
      ЭЩ var2 = new ЭЩ(this, 0, 12);
      var2.addBox(-1.0F, -7.0F, 0.0F, 2.0F, 7.0F, 1.0F);
      var2.setRotationPoint(1.25F, -10.0F, 4.0F);
      ЭЩ var3 = new ЭЩ(this, 0, 12);
      var3.addBox(-1.0F, -7.0F, 0.0F, 2.0F, 7.0F, 1.0F);
      var3.setRotationPoint(-1.25F, -10.0F, 4.0F);
      var2.rotateAngleX = (float) (Math.PI / 12);
      var2.rotateAngleZ = (float) (Math.PI / 12);
      var3.rotateAngleX = (float) (Math.PI / 12);
      var3.rotateAngleZ = (float) (-Math.PI / 12);
      var1.addChild(var2);
      var1.addChild(var3);
   }
}
