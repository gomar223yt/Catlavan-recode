package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.manager.PlayerModelManager;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import sg.Бн;
import sg.Гу;
import sg.Иц;
import sg.Ощ;
import sg.ШС;
import sg.ЪЮ;
import sg.ЫК;

public class PlayerItemsRenderLayer extends Бн implements Function {
   Гу parentRenderer = null;

   public PlayerItemsRenderLayer(Гу var1) {
      super(var1);
      this.parentRenderer = var1;
   }

   public static void registerOnRenderers(Map var0) {
      Set var1 = var0.keySet();
      boolean var2 = false;

      for (Object var4 : var1) {
         Object var5 = var0.get(var4);
         if (var5 instanceof Гу) {
            Гу var6 = (Гу)var5;
            var6.addLayer(new PlayerItemsRenderLayer(var6));
            var2 = true;
         }
      }

      if (!var2) {
         Config.warn("PlayerItemsLayer not registered");
      }
   }

   protected void renderLayer(ЪЮ var1, MatrixStack var2, ЫК var3, int var4, int var5) {
      if (Config.isShowCapes() && !var1.isInvisible() && var1 instanceof Иц) {
         Иц var6 = (Иц)var1;
         ШС var7 = (ШС)this.parentRenderer.getEntityModel();
         PlayerModelManager.applyModel(var7, var6, var2, var3, var4, var5);
      }
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, int var3, ЪЮ var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      this.renderLayer(var4, var1, var2, var3, Ощ.NO_OVERLAY);
   }
}
