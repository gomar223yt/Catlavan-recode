package sg;

import com.google.common.collect.Lists;
import com.ibm.icu.lang.UCharacter;
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import com.ibm.icu.text.BidiRun;
import it.unimi.dsi.fastutil.ints.Int2IntFunction;
import java.util.ArrayList;
import java.util.function.Function;
import java.util.function.IntUnaryOperator;

public class ЫП implements Function, it.unimi.dsi.fastutil.Function, IntUnaryOperator, Int2IntFunction {
   private static String func_243507_a(String var0) {
      return new ArabicShaping(8).shape(var0);
   }

   public static и诶 func_243508_a(эГ var0, boolean var1) {
      Ло var2 = Ло.func_244290_a(var0, UCharacter::getMirror, ЫП::func_243507_a);
      Bidi var3 = new Bidi(var2.func_244286_a(), var1 ? 127 : 126);
      var3.setReorderingMode(0);
      ArrayList var4 = Lists.newArrayList();
      int var5 = var3.countRuns();

      for (int var6 = 0; var6 < var5; var6++) {
         BidiRun var7 = var3.getVisualRun(var6);
         var4.addAll(var2.func_244287_a(var7.getStart(), var7.getLength(), var7.isOddRun()));
      }

      return и诶.func_242241_a(var4);
   }
}
