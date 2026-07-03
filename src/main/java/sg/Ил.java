package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class Ил extends гы implements Consumer {
   ЭЩ head = new ЭЩ(this, 32, 0);
   ЭЩ field_217105_a;

   public Ил() {
      super(0, 0, 64, 64);
      this.head.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.25F);
      this.head.setRotationPoint(0.0F, 0.0F, 0.0F);
   }

   @Override
   public void func_225603_a_(float var1, float var2, float var3) {
      super.func_225603_a_(var1, var2, var3);
      this.head.rotateAngleY = this.field_217105_a.rotateAngleY;
      this.head.rotateAngleX = this.field_217105_a.rotateAngleX;
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      super.render(var1, var2, var3, var4, var5, var6, var7, var8);
      this.head.render(var1, var2, var3, var4, var5, var6, var7, var8);
   }
}
