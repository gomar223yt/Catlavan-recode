package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.Map;
import sg.АЗ;
import sg.БТ;
import sg.З3;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.гы;
import sg.уъ;
import sg.ьЕ;
import sg.衣Б;

public class WitherSkeletonSkullModelProvider extends EntityModelFactory {
   @Override
   public String[] getPartNames() {
      return new String[]{"head"};
   }

   @Override
   public З3 createModel() {
      return new гы(0, 0, 64, 32);
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.SKULL);
      if (!(var4 instanceof БТ)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new БТ(var3);
         }

         Map var5 = (Map)Reflector.tagContainerTagsField.1();
         if (var5 == null) {
            Config.warn("Field not found: TileEntitySkullRenderer.MODELS");
            return null;
         } else {
            var5.put(ьЕ.WITHER_SKELETON, var1);
            return (уъ)var4;
         }
      }
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof гы)) {
         return null;
      } else {
         гы var3 = (гы)var1;
         return var2.equals("head") ? (ЭЩ)Reflector.smoothLightingPipelineEntityDataField.1(var3) : null;
      }
   }

   public WitherSkeletonSkullModelProvider() {
      super(ЮЮ.SKULL, "head_wither_skeleton", 0.0F);
   }
}
