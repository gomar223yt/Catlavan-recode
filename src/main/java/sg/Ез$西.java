package sg;

import java.lang.constant.Constable;

public enum Ез$西 implements Constable, Comparable {
   Ез$西[] $VALUES;
   boolean field_237219_d_;
   boolean field_237220_e_;
   Ез$西 ALL;
   Ез$西 DEDICATED;
   Ез$西 INTEGRATED;

   public static void Ьж() {
      ALL = new Ез$西(true, true);
      DEDICATED = new Ез$西(false, true);
      INTEGRATED = new Ез$西(true, false);
      $VALUES = $values();
   }

   private Ез$西(boolean var3, boolean var4) {
      this.field_237219_d_ = var3;
      this.field_237220_e_ = var4;
   }
}
