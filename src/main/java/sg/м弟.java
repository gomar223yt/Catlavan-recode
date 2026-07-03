package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import catlavan.util.Reflector;
import java.util.function.Consumer;

public class м弟 extends З3 implements Consumer {
   ЭЩ ы;

   public м弟() {
      super(Аж::getEntityCutoutNoCull);
      АЗ var1 = АЗ.instance;
      цб var2 = new цб(var1);
      this.ы = (ЭЩ)Reflector.layeredDrainableField.1(var2);
   }

   public 衣Б _/* $VF was: 5*/(衣Б var1) {
      if (!Reflector.layeredDrainableField.ь必()) {
         Config.warn("Field not found: TileEntityBellRenderer.modelRenderer");
         return null;
      } else {
         Reflector.layeredDrainableField.1(var1, this.ы);
         return var1;
      }
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }
}
