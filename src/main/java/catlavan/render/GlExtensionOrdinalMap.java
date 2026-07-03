package catlavan.render;

import java.lang.constant.Constable;
import sg.е3;
import sg.ес;

// $VF: synthetic class
class GlExtensionOrdinalMap implements Constable, Comparable {
   int[] glTypeOrdinals;
   int[] baseExtOrdinals;
   int[] arbExtOrdinals;

   public static void init() {
      glTypeOrdinals = new int[RenderPhase.values().length];
      glTypeOrdinals[RenderPhase.S.ordinal()] = 1;
      glTypeOrdinals[RenderPhase.T.ordinal()] = 2;
      glTypeOrdinals[RenderPhase.R.ordinal()] = 3;
      glTypeOrdinals[RenderPhase.Q.ordinal()] = 4;
      baseExtOrdinals = new int[е3.values().length];
      baseExtOrdinals[е3.BASE.ordinal()] = 1;
      baseExtOrdinals[е3.EXT.ordinal()] = 2;
      baseExtOrdinals[е3.NONE.ordinal()] = 3;
      arbExtOrdinals = new int[ес.values().length];
      arbExtOrdinals[ес.BASE.ordinal()] = 1;
      arbExtOrdinals[ес.ARB.ordinal()] = 2;
      arbExtOrdinals[ес.EXT.ordinal()] = 3;
   }
}
