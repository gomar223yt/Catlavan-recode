package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.5г;
import sg.Аж;
import sg.З3;
import sg.ЭЩ;
import sg.иъ;
import sg.西ж;

public class EnderCrystalLayerModel extends З3 implements Consumer {
   ЭЩ cubeRenderer;
   ЭЩ glassRenderer;
   ЭЩ baseRenderer;

   public иъ applyToEnderCrystalRenderer(иъ var1) {
      if (!Reflector.iEntityEnumGroup.isFullyResolved()) {
         Config.warn("Field not found: RenderEnderCrystal.modelEnderCrystal");
         return null;
      } else {
         Reflector.iEntityEnumGroup.setElement(var1, 0, this.cubeRenderer);
         Reflector.iEntityEnumGroup.setElement(var1, 1, this.glassRenderer);
         Reflector.iEntityEnumGroup.setElement(var1, 2, this.baseRenderer);
         return var1;
      }
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }

   public EnderCrystalLayerModel() {
      super(Аж::getEntityCutoutNoCull);
      иъ var1 = new иъ(西ж.getInstance().getRenderManager());
      this.cubeRenderer = (ЭЩ)Reflector.iEntityEnumGroup.getElement(var1, 0);
      this.glassRenderer = (ЭЩ)Reflector.iEntityEnumGroup.getElement(var1, 1);
      this.baseRenderer = (ЭЩ)Reflector.iEntityEnumGroup.getElement(var1, 2);
   }
}
