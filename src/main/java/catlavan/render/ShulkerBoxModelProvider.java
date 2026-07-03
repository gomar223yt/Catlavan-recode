package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import sg.АЖ;
import sg.АЗ;
import sg.З3;
import sg.ОВ;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.衣Б;

public class ShulkerBoxModelProvider extends EntityModelFactory implements Runnable {
   @Override
   public З3 createModel() {
      return new ОВ();
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"base", "lid", "head"};
   }

   public ShulkerBoxModelProvider() {
      super(ЮЮ.SHULKER_BOX, "shulker_box", 0.0F);
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ОВ)) {
         return null;
      } else {
         ОВ var3 = (ОВ)var1;
         if (var2.equals("base")) {
            return (ЭЩ)Reflector.blockEntityRenderDispatcherEnumGroup.getElement(var3, 0);
         } else if (var2.equals("lid")) {
            return (ЭЩ)Reflector.blockEntityRenderDispatcherEnumGroup.getElement(var3, 1);
         } else {
            return var2.equals("head") ? (ЭЩ)Reflector.blockEntityRenderDispatcherEnumGroup.getElement(var3, 2) : null;
         }
      }
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.SHULKER_BOX);
      if (!(var4 instanceof АЖ)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new АЖ((ОВ)var1, var3);
         }

         if (!Reflector.forgeMinecraftEventBusFreeField.ь必()) {
            Config.warn("Field not found: TileEntityShulkerBoxRenderer.model");
            return null;
         } else {
            Reflector.setField(var4, Reflector.forgeMinecraftEventBusFreeField, var1);
            return (уъ)var4;
         }
      }
   }
}
