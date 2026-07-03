package sg;

import java.util.Random;
import java.util.function.Consumer;

public class Ъ1 implements Consumer {
   int minInclusive;
   int max;

   public static Ъ1 createRangedInteger(int var0, int var1) {
      return new Ъ1(var0, var1);
   }

   public Ъ1(int var1, int var2) {
      if (var2 < var1) {
         throw new IllegalArgumentException("max must be >= minInclusive! Given minInclusive: " + var1 + ", Given max: " + var2);
      } else {
         this.minInclusive = var1;
         this.max = var2;
      }
   }

   public int getRandomWithinRange(Random var1) {
      return this.minInclusive == this.max ? this.minInclusive : var1.nextInt(this.max - this.minInclusive + 1) + this.minInclusive;
   }

   @Override
   public String toString() {
      return "IntRange[" + this.minInclusive + "-" + this.max + "]";
   }

   public int getMinInclusive() {
      return this.minInclusive;
   }

   public int getMax() {
      return this.max;
   }
}
