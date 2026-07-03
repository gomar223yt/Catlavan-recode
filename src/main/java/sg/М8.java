package sg;

import java.util.Random;

public final class М8 implements ь5 {
   int value;
   до CONSTANT;

   public М8(int var1) {
      this.value = var1;
   }

   @Override
   public int generateInt(Random var1) {
      return this.value;
   }

   @Override
   public до getType() {
      return CONSTANT;
   }

   public static М8 of(int var0) {
      return new М8(var0);
   }
}
