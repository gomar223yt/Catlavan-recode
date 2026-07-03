package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.5г;
import sg.АЗ;
import sg.Аж;
import sg.З3;
import sg.Фы;
import sg.ЭЩ;
import sg.衣Б;

public class ChestEntityLayerModel extends З3 implements Consumer {
   ЭЩ lidRenderer;
   ЭЩ bodyRenderer;
   ЭЩ knobRenderer;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }

   public 衣Б applyToChestRenderer(衣Б var1) {
      if (!Reflector.tickingTracker2EnumGroup.isFullyResolved()) {
         Config.warn("Field not found: TileEntityChestRenderer.modelRenderers");
         return null;
      } else {
         Reflector.tickingTracker2EnumGroup.setElement(var1, 0, this.lidRenderer);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 1, this.bodyRenderer);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 2, this.knobRenderer);
         return var1;
      }
   }

   public ChestEntityLayerModel() {
      super(Аж::getEntityCutout);
      АЗ var1 = АЗ.instance;
      Фы var2 = new Фы(var1);
      this.lidRenderer = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 0);
      this.bodyRenderer = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 1);
      this.knobRenderer = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 2);
   }
}
