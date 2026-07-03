package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.function.Consumer;
import sg.АЗ;
import sg.З3;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.кг;
import sg.уъ;
import sg.衣Б;

public class BedEntityModelFactory extends EntityModelFactory implements Consumer {
   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.BED);
      if (!(var4 instanceof кг)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new кг(var3);
         }

         if (!(var1 instanceof BedModelParts)) {
            Config.warn("Not a BedModel: " + var1);
            return null;
         } else {
            BedModelParts var5 = (BedModelParts)var1;
            return var5.injectIntoRenderer((衣Б)var4);
         }
      }
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"head", "foot", "leg1", "leg2", "leg3", "leg4"};
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof BedModelParts)) {
         return null;
      } else {
         BedModelParts var3 = (BedModelParts)var1;
         if (var2.equals("head")) {
            return var3.headModel;
         } else if (var2.equals("foot")) {
            return var3.field_Lsg;
         } else {
            ЭЩ[] var4 = var3.legModels;
            if (var4 != null) {
               if (var2.equals("leg1")) {
                  return var4[0];
               }

               if (var2.equals("leg2")) {
                  return var4[1];
               }

               if (var2.equals("leg3")) {
                  return var4[2];
               }

               if (var2.equals("leg4")) {
                  return var4[3];
               }
            }

            return null;
         }
      }
   }

   @Override
   public З3 createModel() {
      return new BedModelParts();
   }

   public BedEntityModelFactory() {
      super(ЮЮ.BED, "bed", 0.0F);
   }
}
