package sg;

import it.unimi.dsi.fastutil.floats.Float2FloatFunction;

class ьд implements 9З {
   и9 val$lid;

   public Float2FloatFunction func_225539_a_(7Д var1, 7Д var2) {
      return var2x -> Math.max(var1.getLidAngle(var2x), var2.getLidAngle(var2x));
   }

   ьд(и9 var1) {
      this.val$lid = var1;
      super();
   }

   public Float2FloatFunction func_225537_b_() {
      return this.val$lid::getLidAngle;
   }

   public Float2FloatFunction func_225538_a_(7Д var1) {
      return var1::getLidAngle;
   }
}
