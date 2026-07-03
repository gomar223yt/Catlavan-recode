package sg;

import catlavan.render.MatrixStack;
import java.util.function.Consumer;

public class 1O extends Бн implements Consumer {
   до[] LLAMA_DECOR_TEXTURES;
   до TRADER_LLAMA;
   гь model = new гь(0.5F);

   public static void I7() {
      LLAMA_DECOR_TEXTURES = new до[]{
         new до("textures/entity/llama/decor/white.png"),
         new до("textures/entity/llama/decor/orange.png"),
         new до("textures/entity/llama/decor/magenta.png"),
         new до("textures/entity/llama/decor/light_blue.png"),
         new до("textures/entity/llama/decor/yellow.png"),
         new до("textures/entity/llama/decor/lime.png"),
         new до("textures/entity/llama/decor/pink.png"),
         new до("textures/entity/llama/decor/gray.png"),
         new до("textures/entity/llama/decor/light_gray.png"),
         new до("textures/entity/llama/decor/cyan.png"),
         new до("textures/entity/llama/decor/purple.png"),
         new до("textures/entity/llama/decor/blue.png"),
         new до("textures/entity/llama/decor/brown.png"),
         new до("textures/entity/llama/decor/green.png"),
         new до("textures/entity/llama/decor/red.png"),
         new до("textures/entity/llama/decor/black.png")
      };
      TRADER_LLAMA = new до("textures/entity/llama/decor/trader_llama.png");
   }

   public _O/* $VF was: 1O*/(8у var1) {
      super(var1);
   }

   public void render(MatrixStack var1, ЫК var2, int var3, Щг var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      лЗ var11 = var4.getColor();
      до var12;
      if (var11 != null) {
         var12 = LLAMA_DECOR_TEXTURES[var11.getId()];
      } else {
         if (!var4.isTraderLlama()) {
            return;
         }

         var12 = TRADER_LLAMA;
      }

      ((гь)this.getEntityModel()).copyModelAttributesTo(this.model);
      this.model.setRotationAngles((衣0)var4, var5, var6, var8, var9, var10);
      5г var13 = var2.getBuffer(Аж.getEntityCutoutNoCull(var12));
      this.model.render(var1, var13, var3, Ощ.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
   }
}
