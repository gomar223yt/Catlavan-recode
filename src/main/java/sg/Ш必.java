package sg;

import catlavan.render.MatrixStack;
import catlavan.util.Reflector;
import java.lang.constant.Constable;
import java.util.List;
import java.util.Random;

public interface Ш必 extends Constable, Comparable {
   default УI handlePerspective(В3 var1, MatrixStack var2) {
      return (УI)Reflector.forgeHooksClientBossBarRenderPre.3(this.getBakedModel(), var1, var2);
   }

   default Фн getParticleTexture(ДI var1) {
      return this.getBakedModel().getParticleTexture();
   }

   default УI getBakedModel() {
      return (УI)this;
   }

   default ДI getModelData(В8 var1, цМ var2, йщ var3, ДI var4) {
      return var4;
   }

   default boolean isLayered() {
      return false;
   }

   default List getQuads(йщ var1, 弟l var2, Random var3, ДI var4) {
      return this.getBakedModel().getQuads(var1, var2, var3);
   }

   default boolean isAmbientOcclusion(йщ var1) {
      return this.getBakedModel().isAmbientOcclusion();
   }
}
