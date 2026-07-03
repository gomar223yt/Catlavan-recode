package catlavan.render;

import java.util.Arrays;
import sg.OХ;
import sg.К衣;
import sg.Фн;
import sg.зЦ;
import sg.лМ;
import sg.лС;

public class RetexturedBakedQuad extends зЦ implements OХ {
   private static int[] remapVertexUVs(int[] var0, Фн var1, Фн var2) {
      int[] var3 = Arrays.copyOf(var0, var0.length);

      for (int var4 = 0; var4 < 4; var4++) {
         К衣 var5 = лМ.BLOCK;
         int var6 = var5.getIntegerSize() * var4;
         int var7 = var5.getOffset(2) / 4;
         var3[var6 + var7] = Float.floatToRawIntBits(var2.getInterpolatedU((double)var1.getUnInterpolatedU(Float.intBitsToFloat(var0[var6 + var7]))));
         var3[var6 + var7 + 1] = Float.floatToRawIntBits(var2.getInterpolatedV((double)var1.getUnInterpolatedV(Float.intBitsToFloat(var0[var6 + var7 + 1]))));
      }

      return var3;
   }

   public RetexturedBakedQuad(зЦ var1, Фн var2) {
      super(
         remapVertexUVs(var1.getVertexData(), var1.getSprite(), var2),
         var1.getTintIndex(),
         лС.getFacingFromVertexData(var1.getVertexData()),
         var2,
         var1.applyDiffuseLighting()
      );
   }
}
