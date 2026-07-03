package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.function.Consumer;
import sg.АЗ;
import sg.З3;
import sg.Н弟;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.衣Б;

public class ConduitModelHandler extends EntityModelFactory implements Consumer {
   public ConduitModelHandler() {
      super(ЮЮ.CONDUIT, "conduit", 0.0F);
   }

   @Override
   public З3 createModel() {
      return new ConduitModelPatcher();
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.CONDUIT);
      if (!(var4 instanceof Н弟)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new Н弟(var3);
         }

         if (!(var1 instanceof ConduitModelPatcher)) {
            Config.warn("Not a conduit model: " + var1);
            return null;
         } else {
            ConduitModelPatcher var5 = (ConduitModelPatcher)var1;
            return var5.patchModelRenderers((衣Б)var4);
         }
      }
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ConduitModelPatcher)) {
         return null;
      } else {
         ConduitModelPatcher var3 = (ConduitModelPatcher)var1;
         if (var2.equals("eye")) {
            return var3.renderer0;
         } else if (var2.equals("wind")) {
            return var3.renderer1;
         } else if (var2.equals("base")) {
            return var3.renderer2;
         } else {
            return var2.equals("cage") ? var3.renderer3 : null;
         }
      }
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"eye", "wind", "base", "cage"};
   }
}
