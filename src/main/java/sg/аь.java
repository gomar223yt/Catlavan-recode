package sg;

import java.lang.constant.Constable;

public enum аь implements Constable, Comparable {
   аь[] $VALUES;
   щЖ handName;
   static аь LEFT = new аь(null);
   аь RIGHT;

   private аь(щЖ var3) {
      this.handName = var3;
   }

   public аь opposite() {
      return this == LEFT ? RIGHT : LEFT;
   }

   @Override
   public String toString() {
      return this.handName.getString();
   }

   public щЖ getHandName() {
      return this.handName;
   }

   public static void Гэ() {
      LEFT = new аь(new йа("options.mainHand.left"));
      RIGHT = new аь(new йа("options.mainHand.right"));
      $VALUES = $values();
   }
}
