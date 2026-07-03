package sg;

import java.util.Set;
import java.util.function.Function;

public class С2 implements Function {
   long bits;
   static int COUNT_FACES = 6;

   private boolean getBit(int var1) {
      return (this.bits & (long)(1 << var1)) != 0L;
   }

   public static void Юо() {
      COUNT_FACES = 弟l.values().length;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(' ');

      for (弟l var5 : 弟l.values()) {
         var1.append(' ').append(var5.toString().toUpperCase().charAt(0));
      }

      var1.append('\n');

      for (弟l var14 : 弟l.values()) {
         var1.append(var14.toString().toUpperCase().charAt(0));

         for (弟l var9 : 弟l.values()) {
            if (var14 == var9) {
               var1.append("  ");
            } else {
               boolean var10 = this.isVisible(var14, var9);
               var1.append(' ').append((char)(var10 ? 'Y' : 'n'));
            }
         }

         var1.append('\n');
      }

      return var1.toString();
   }

   private void clearBit(int var1) {
      this.bits &= (long)(~(1 << var1));
   }

   private void setBit(int var1, boolean var2) {
      if (var2) {
         this.setBit(var1);
      } else {
         this.clearBit(var1);
      }
   }

   private void setBit(int var1) {
      this.bits |= (long)(1 << var1);
   }

   public void setManyVisible(Set var1) {
      for (弟l var3 : var1) {
         for (弟l var5 : var1) {
            this.setVisible(var3, var5, true);
         }
      }
   }

   public void setAllVisible(boolean var1) {
      if (var1) {
         this.bits = -1L;
      } else {
         this.bits = 0L;
      }
   }

   public void setVisible(弟l var1, 弟l var2, boolean var3) {
      this.setBit(var1.ordinal() + var2.ordinal() * COUNT_FACES, var3);
      this.setBit(var2.ordinal() + var1.ordinal() * COUNT_FACES, var3);
   }

   public boolean isVisible(弟l var1, 弟l var2) {
      return this.getBit(var1.ordinal() + var2.ordinal() * COUNT_FACES);
   }
}
