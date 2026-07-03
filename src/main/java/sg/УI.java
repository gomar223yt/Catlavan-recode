package sg;

import java.lang.constant.Constable;
import java.util.List;
import java.util.Random;

public interface УI extends Constable, Comparable {
   default кУ getItemCameraTransforms() {
      return кУ.DEFAULT;
   }

   boolean isGui3d();

   boolean isAmbientOcclusion();

   boolean isBuiltInRenderer();

   бм getOverrides();

   List getQuads(йщ var1, 弟l var2, Random var3);

   boolean isSideLit();

   Фн getParticleTexture();
}
