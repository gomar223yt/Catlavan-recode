package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class гы extends З3 implements Consumer {
   ЭЩ field_217105_a;
   int textureWidth;
   int textureHeight;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      this.field_217105_a.render(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public гы(int var1, int var2, int var3, int var4) {
      super(Аж::getEntityTranslucent);
      this.textureWidth = var3;
      this.textureHeight = var4;
      this.field_217105_a = new ЭЩ(this, var1, var2);
      this.field_217105_a.addBox(-4.0F, -8.0F, -4.0F, 8.0F, 8.0F, 8.0F, 0.0F);
      this.field_217105_a.setRotationPoint(0.0F, 0.0F, 0.0F);
   }

   public void func_225603_a_(float var1, float var2, float var3) {
      this.field_217105_a.rotateAngleY = var2 * (float) (Math.PI / 180.0);
      this.field_217105_a.rotateAngleX = var3 * (float) (Math.PI / 180.0);
   }

   public гы() {
      this(0, 35, 64, 64);
   }
}
