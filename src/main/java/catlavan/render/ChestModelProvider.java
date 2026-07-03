package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.function.Consumer;
import sg.АЗ;
import sg.З3;
import sg.Фы;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.衣Б;

public class ChestModelProvider extends EntityModelFactory implements Consumer {
   @Override
   public String[] getPartNames() {
      return new String[]{"lid", "base", "knob"};
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ChestEntityLayerModel)) {
         return null;
      } else {
         ChestEntityLayerModel var3 = (ChestEntityLayerModel)var1;
         if (var2.equals("lid")) {
            return var3.lidRenderer;
         } else if (var2.equals("base")) {
            return var3.bodyRenderer;
         } else {
            return var2.equals("knob") ? var3.knobRenderer : null;
         }
      }
   }

   @Override
   public З3 createModel() {
      return new ChestEntityLayerModel();
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.CHEST);
      if (!(var4 instanceof Фы)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new Фы(var3);
         }

         if (!(var1 instanceof ChestEntityLayerModel)) {
            Config.warn("Not a chest model: " + var1);
            return null;
         } else {
            ChestEntityLayerModel var5 = (ChestEntityLayerModel)var1;
            return var5.applyToChestRenderer((衣Б)var4);
         }
      }
   }

   public ChestModelProvider() {
      super(ЮЮ.CHEST, "chest", 0.0F);
   }
}
