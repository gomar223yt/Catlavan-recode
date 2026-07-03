package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.MatrixStack;
import catlavan.util.Reflector;
import java.util.function.Consumer;

public class 3Р extends З3 implements Consumer {
   ЭЩ 9;
   ЭЩ ш;
   ЭЩ 0;

   public 衣Б П(衣Б var1) {
      if (!Reflector.longToObjectHashMapEnumGroup.isFullyResolved()) {
         Config.warn("Field not found: TileEntityBannerRenderer.modelRenderers");
         return null;
      } else {
         Reflector.longToObjectHashMapEnumGroup.setElement(var1, 0, this.9);
         Reflector.longToObjectHashMapEnumGroup.setElement(var1, 1, this.ш);
         Reflector.longToObjectHashMapEnumGroup.setElement(var1, 2, this.0);
         return var1;
      }
   }

   public _Р/* $VF was: 3Р*/() {
      super(Аж::getEntityCutoutNoCull);
      АЗ var1 = АЗ.instance;
      8ц var2 = new 8ц(var1);
      this.9 = (ЭЩ)Reflector.longToObjectHashMapEnumGroup.getElement(var2, 0);
      this.ш = (ЭЩ)Reflector.longToObjectHashMapEnumGroup.getElement(var2, 1);
      this.0 = (ЭЩ)Reflector.longToObjectHashMapEnumGroup.getElement(var2, 2);
   }

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }
}
