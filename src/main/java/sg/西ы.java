package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;
import java.util.function.Function;

public abstract class 西ы extends Щ8 implements Consumer {
   boolean isChildHeadScaled;
   float childHeadOffsetY;
   float childHeadOffsetZ;
   float childHeadScale;
   float childBodyScale;
   float childBodyOffsetY;
   boolean isChild;

   protected 西ы(Function var1, boolean var2, float var3, float var4, float var5, float var6, float var7) {
      super(var1);
      this.isChildHeadScaled = var2;
      this.childHeadOffsetY = var3;
      this.childHeadOffsetZ = var4;
      this.childHeadScale = var5;
      this.childBodyScale = var6;
      this.childBodyOffsetY = var7;
   }

   protected 西ы() {
      this(false, 5.0F, 2.0F);
   }

   protected 西ы(boolean var1, float var2, float var3) {
      this(var1, var2, var3, 2.0F, 2.0F, 24.0F);
   }

   protected 西ы(boolean var1, float var2, float var3, float var4, float var5, float var6) {
      this(Аж::getEntityCutoutNoCull, var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
      if (this.isChild) {
         var1.push();
         if (this.isChildHeadScaled) {
            float var9 = 1.5F / this.childHeadScale;
            var1.scale(var9, var9, var9);
         }

         var1.translate(0.0, (double)(this.childHeadOffsetY / 16.0F), (double)(this.childHeadOffsetZ / 16.0F));
         this.getHeadParts().forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
         var1.push();
         float var10 = 1.0F / this.childBodyScale;
         var1.scale(var10, var10, var10);
         var1.translate(0.0, (double)(this.childBodyOffsetY / 16.0F), 0.0);
         this.getBodyParts().forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         var1.pop();
      } else {
         this.getHeadParts().forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
         this.getBodyParts().forEach(var8x -> var8x.render(var1, var2, var3, var4, var5, var6, var7, var8));
      }
   }

   protected abstract Iterable getHeadParts();

   protected abstract Iterable getBodyParts();
}
