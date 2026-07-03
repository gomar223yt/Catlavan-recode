package sg;

import java.lang.constant.Constable;

public enum 54 implements Constable, Comparable {
   static 54[] $VALUES = new 54[]{54.CAPE, 54.JACKET, 54.LEFT_SLEEVE, 54.RIGHT_SLEEVE, 54.LEFT_PANTS_LEG, 54.RIGHT_PANTS_LEG, 54.HAT};
   int partId;
   int partMask;
   String partName;
   щЖ name;
   54 CAPE;
   54 JACKET;
   54 LEFT_SLEEVE;
   54 RIGHT_SLEEVE;
   54 LEFT_PANTS_LEG;
   54 RIGHT_PANTS_LEG;
   54 HAT;

   private _4/* $VF was: 54*/(int var3, String var4) {
      this.partId = var3;
      this.partMask = 1 << var3;
      this.partName = var4;
      this.name = new йа("options.modelPart." + var4);
   }

   public int getPartMask() {
      return this.partMask;
   }

   public String getPartName() {
      return this.partName;
   }

   public щЖ getName() {
      return this.name;
   }

   public static void яс() {
      CAPE = new 54(0, "cape");
      JACKET = new 54(1, "jacket");
      LEFT_SLEEVE = new 54(2, "left_sleeve");
      RIGHT_SLEEVE = new 54(3, "right_sleeve");
      LEFT_PANTS_LEG = new 54(4, "left_pants_leg");
      RIGHT_PANTS_LEG = new 54(5, "right_pants_leg");
      HAT = new 54(6, "hat");
      $VALUES = $values();
   }
}
