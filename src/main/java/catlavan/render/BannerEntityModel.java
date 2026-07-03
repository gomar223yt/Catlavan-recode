package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.function.Consumer;
import sg.3Р;
import sg.8ц;
import sg.АЗ;
import sg.З3;
import sg.ЭЩ;
import sg.ЮЮ;
import sg.уъ;
import sg.衣Б;

public class BannerEntityModel extends EntityModelFactory implements Consumer {
   @Override
   public String[] getPartNames() {
      return new String[]{"slate", "stand", "top"};
   }

   public BannerEntityModel() {
      super(ЮЮ.BANNER, "banner", 0.0F);
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof 3Р)) {
         return null;
      } else {
         3Р var3 = (3Р)var1;
         if (var2.equals("slate")) {
            return var3.9;
         } else if (var2.equals("stand")) {
            return var3.ш;
         } else {
            return var2.equals("top") ? var3.0 : null;
         }
      }
   }

   @Override
   public уъ createRenderer(З3 var1, float var2) {
      АЗ var3 = АЗ.instance;
      Object var4 = var3.getRenderer(ЮЮ.BANNER);
      if (!(var4 instanceof 8ц)) {
         return null;
      } else {
         if (((衣Б)var4).getType() == null) {
            var4 = new 8ц(var3);
         }

         if (!(var1 instanceof 3Р)) {
            Config.warn("Not a banner model: " + var1);
            return null;
         } else {
            3Р var5 = (3Р)var1;
            return var5.П((衣Б)var4);
         }
      }
   }

   @Override
   public З3 createModel() {
      return new 3Р();
   }
}
