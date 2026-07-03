package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public abstract class Бн implements Consumer {
   8у entityRenderer;

   public abstract void render(MatrixStack var1, ЫК var2, int var3, ЪЮ var4, float var5, float var6, float var7, float var8, float var9, float var10);

   public Бн(8у var1) {
      this.entityRenderer = var1;
   }

   protected static void renderCutoutModel(Щ8 var0, до var1, MatrixStack var2, ЫК var3, int var4, ск var5, float var6, float var7, float var8) {
      5г var9 = var3.getBuffer(Аж.getEntityCutoutNoCull(var1));
      var0.render(var2, var9, var4, ци.getPackedOverlay(var5, 0.0F), var6, var7, var8, 1.0F);
   }

   public Щ8 getEntityModel() {
      return this.entityRenderer.getEntityModel();
   }

   protected static void renderCopyCutoutModel(
      Щ8 var0,
      Щ8 var1,
      до var2,
      MatrixStack var3,
      ЫК var4,
      int var5,
      ск var6,
      float var7,
      float var8,
      float var9,
      float var10,
      float var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      if (!var6.isInvisible()) {
         var0.copyModelAttributesTo(var1);
         var1.setLivingAnimations(var6, var7, var8, var12);
         var1.setRotationAngles(var6, var7, var8, var9, var10, var11);
         renderCutoutModel(var1, var2, var3, var4, var5, var6, var13, var14, var15);
      }
   }

   protected до getEntityTexture(ЪЮ var1) {
      return this.entityRenderer.getEntityTexture(var1);
   }
}
