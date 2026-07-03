package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import sg.АЗ;
import sg.З3;
import sg.Ищ;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.弟_;
import sg.衣Б;

public class SignModelProvider extends EntityModelFactory implements Runnable {
   @Override
   public З3 createModel() {
      return new 弟_();
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"board", "stick"};
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof 弟_)) {
         return null;
      } else {
         弟_ var3 = (弟_)var1;
         if (var2.equals("board")) {
            return (ЭЩ)Reflector.blockStateModelEnumGroup.getElement(var3, 0);
         } else {
            return var2.equals("stick") ? (ЭЩ)Reflector.blockStateModelEnumGroup.getElement(var3, 1) : null;
         }
      }
   }

   public SignModelProvider() {
      super(ЮЮ.SIGN, "sign", 0.0F);
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.SIGN);
      if (!(var4 instanceof Ищ)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new Ищ(var3);
         }

         if (!Reflector.levelEntityStorageChunksField.ь必()) {
            Config.warn("Field not found: TileEntitySignRenderer.model");
            return null;
         } else {
            Reflector.setField(var4, Reflector.levelEntityStorageChunksField, var1);
            return (уъ)var4;
         }
      }
   }
}
