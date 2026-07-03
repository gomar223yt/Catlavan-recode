package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.5г;
import sg.АЗ;
import sg.Аж;
import sg.З3;
import sg.Н弟;
import sg.ЭЩ;
import sg.衣Б;

public class ConduitModelPatcher extends З3 implements Consumer {
   ЭЩ renderer0;
   ЭЩ renderer1;
   ЭЩ renderer2;
   ЭЩ renderer3;

   public 衣Б patchModelRenderers(衣Б var1) {
      if (!Reflector.gameRendererEnumGroup.isFullyResolved()) {
         Config.warn("Field not found: TileEntityConduitRenderer.modelRenderers");
         return null;
      } else {
         Reflector.gameRendererEnumGroup.setElement(var1, 0, this.renderer0);
         Reflector.gameRendererEnumGroup.setElement(var1, 1, this.renderer1);
         Reflector.gameRendererEnumGroup.setElement(var1, 2, this.renderer2);
         Reflector.gameRendererEnumGroup.setElement(var1, 3, this.renderer3);
         return var1;
      }
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }

   public ConduitModelPatcher() {
      super(Аж::getEntityCutout);
      АЗ var1 = АЗ.instance;
      Н弟 var2 = new Н弟(var1);
      this.renderer0 = (ЭЩ)Reflector.gameRendererEnumGroup.getElement(var2, 0);
      this.renderer1 = (ЭЩ)Reflector.gameRendererEnumGroup.getElement(var2, 1);
      this.renderer2 = (ЭЩ)Reflector.gameRendererEnumGroup.getElement(var2, 2);
      this.renderer3 = (ЭЩ)Reflector.gameRendererEnumGroup.getElement(var2, 3);
   }
}
