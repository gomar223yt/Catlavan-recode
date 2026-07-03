package sg;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Ъ8 extends Т6 implements Function {
   public Ъ8(String var1, double var2, double var4, float var6) {
      super(var1, var2, var4, var6, (Function)null, (BiConsumer)null, (BiFunction)null);
      super.getter = this::5;
      super.setter = this::5;
      super.getDisplayStringFunc = this::5;
   }

   private double _/* $VF was: 5*/(щ6 var1) {
      return var1.getOptionFloatValueOF(this);
   }

   public Ъ8(String var1, double var2, double var4, double[] var6) {
      super(var1, var2, var4, var6, (Function)null, (BiConsumer)null, (BiFunction)null);
      super.getter = this::5;
      super.setter = this::5;
      super.getDisplayStringFunc = this::5;
   }

   public Ъ8(String var1) {
      this(var1, 0.0, 1.0, 0.0F);
   }

   private void _/* $VF was: 5*/(щ6 var1, double var2) {
      var1.setOptionFloatValueOF(this, var2);
   }

   private щЖ _/* $VF was: 5*/(щ6 var1, Т6 var2) {
      return var1.getKeyComponentOF(var2);
   }
}
