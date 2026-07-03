package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import java.util.List;

public class Зи implements уЗ {
   List recipes = Lists.newArrayList();
   boolean hasNewOutputs;
   static щЖ field_243272_c;
   static щЖ field_243273_d;
   long firstDrawTime;
   static до TEXTURE_TOASTS;
   static Object NO_TOKEN;

   private void addRecipe(иЙ var1) {
      this.recipes.add(var1);
      this.hasNewOutputs = true;
   }

   public static void _ь_() {
      field_243272_c = new йа("recipe.toast.title");
      field_243273_d = new йа("recipe.toast.description");
   }

   public Зи(иЙ var1) {
      this.recipes.add(var1);
   }

   @Override
   public ГЛ func_230444_a_(MatrixStack var1, э0 var2, long var3) {
      if (this.hasNewOutputs) {
         this.firstDrawTime = var3;
         this.hasNewOutputs = false;
      }

      if (this.recipes.isEmpty()) {
         return ГЛ.HIDE;
      } else {
         var2.getMinecraft().getTextureManager().bindTexture(TEXTURE_TOASTS);
         RenderSystem.color3f(1.0F, 1.0F, 1.0F);
         var2.blit(var1, 0, 0, 0, 32, this.func_230445_a_(), this.func_238540_d_());
         var2.getMinecraft().fontRenderer.func_243248_b(var1, field_243272_c, 30.0F, 7.0F, -11534256);
         var2.getMinecraft().fontRenderer.func_243248_b(var1, field_243273_d, 30.0F, 18.0F, -16777216);
         иЙ var5 = (иЙ)this.recipes.get((int)(var3 / Math.max(1L, 5000L / (long)this.recipes.size()) % (long)this.recipes.size()));
         мЕ var6 = var5.getIcon();
         RenderSystem.disableDepthMask();
         RenderSystem.scale3f(0.6F, 0.6F, 1.0F);
         var2.getMinecraft().getItemRenderer().renderItemAndEffectIntoGuiWithoutEntity(var6, 3, 3);
         RenderSystem.disablePolygonOffset();
         var2.getMinecraft().getItemRenderer().renderItemAndEffectIntoGuiWithoutEntity(var5.getRecipeOutput(), 8, 8);
         return var3 - this.firstDrawTime >= 5000L ? ГЛ.HIDE : ГЛ.SHOW;
      }
   }

   public static void addOrUpdate(э0 var0, иЙ var1) {
      Зи var2 = (Зи)var0.getToast(Зи.class, NO_TOKEN);
      if (var2 == null) {
         var0.add(new Зи(var1));
      } else {
         var2.addRecipe(var1);
      }
   }
}
