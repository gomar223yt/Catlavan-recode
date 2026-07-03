package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.Map;
import sg.АЗ;
import sg.БТ;
import sg.З3;
import sg.ХИ;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.ьЕ;
import sg.衣Б;

public class DragonHeadEntityModel extends EntityModelFactory {
   public DragonHeadEntityModel() {
      super(ЮЮ.SKULL, "head_dragon", 0.0F);
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"head", "jaw"};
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
            var5.put(ьЕ.DRAGON, var1);
            return (уъ)var4;
         }
      }
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ХИ)) {
         return null;
      } else {
         ХИ var3 = (ХИ)var1;
         if (var2.equals("head")) {
            return (ЭЩ)Reflector.getField(var3, Reflector.lightUtil2ItemConsumer);
         } else {
            return var2.equals("jaw") ? (ЭЩ)Reflector.getField(var3, Reflector.lightUtil2Tessellator) : null;
         }
      }
   }

   @Override
   public З3 createModel() {
      return new ХИ(0.0F);
   }
}
