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

public class LargeChestEntityModelProvider extends EntityModelFactory implements Consumer {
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

         if (!(var1 instanceof ChestModelParts)) {
            Config.warn("Not a large chest model: " + var1);
            return null;
         } else {
            ChestModelParts var5 = (ChestModelParts)var1;
            return var5.injectIntoRenderer((衣Б)var4);
         }
      }
   }

   public LargeChestEntityModelProvider() {
      super(ЮЮ.CHEST, "chest_large", 0.0F);
   }

   @Override
   public З3 createModel() {
      return new ChestModelParts();
   }

   @Override
   public String[] getPartNames() {
      return new String[]{"lid_left", "base_left", "knob_left", "lid_right", "base_right", "knob_right"};
   }

   @Override
   public ЭЩ getModelPart(З3 var1, String var2) {
      if (!(var1 instanceof ChestModelParts)) {
         return null;
      } else {
         ChestModelParts var3 = (ChestModelParts)var1;
         if (var2.equals("lid_left")) {
            return var3.partBottom;
         } else if (var2.equals("base_left")) {
            return var3.partLid;
         } else if (var2.equals("knob_left")) {
            return var3.field_Lsg;
         } else if (var2.equals("lid_right")) {
            return var3.partLatch;
         } else if (var2.equals("base_right")) {
            return var3.partLidSmall;
         } else {
            return var2.equals("knob_right") ? var3.partBottomSmall : null;
         }
      }
   }
}
