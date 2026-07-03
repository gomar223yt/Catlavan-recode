package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.function.Consumer;
import sg.АЗ;
import sg.З3;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.м弟;
import sg.уъ;
import sg.цб;
import sg.衣Б;

public class BellModelProvider extends EntityModelFactory implements Consumer {
   @Override
   public String[] getPartNames() {
      return new String[]{"body"};
   }

   @Override
   public З3 createModel() {
      return new м弟();
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof м弟)) {
         return null;
      } else {
         м弟 var3 = (м弟)var1;
         return var2.equals("body") ? var3.ы : null;
      }
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.BELL);
      if (!(var4 instanceof цб)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new цб(var3);
         }

         if (!(var1 instanceof м弟)) {
            Config.warn("Not a bell model: " + var1);
            return null;
         } else {
            м弟 var5 = (м弟)var1;
            return var5.5((衣Б)var4);
         }
      }
   }

   public BellModelProvider() {
      super(ЮЮ.BELL, "bell", 0.0F);
   }
}
