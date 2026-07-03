package sg;

import java.lang.constant.Constable;

public enum 弟l$ж implements Constable, Comparable {
   弟l$ж[] $VALUES;
   int offset;
   String description;
   static 弟l$ж POSITIVE = new 弟l$ж(1, "Towards positive");
   static 弟l$ж NEGATIVE = new 弟l$ж(-1, "Towards negative");

   private 弟l$ж(int var3, String var4) {
      this.offset = var3;
      this.description = var4;
   }

   public int getOffset() {
      return this.offset;
   }

   @Override
   public String toString() {
      return this.description;
   }

   public 弟l$ж inverted() {
      return this == POSITIVE ? NEGATIVE : POSITIVE;
   }

   public static void 诶Р() {
      POSITIVE = new 弟l$ж(1, "Towards positive");
      NEGATIVE = new 弟l$ж(-1, "Towards negative");
      $VALUES = $values();
   }
}
