package sg;

import java.lang.constant.Constable;

public enum 8к implements Constable, Comparable, Яа {
   8к[] $VALUES;
   boolean isAdvanced;
   8к NORMAL;
   8к ADVANCED;

   private _к/* $VF was: 8к*/(boolean var3) {
      this.isAdvanced = var3;
   }

   @Override
   public boolean isAdvanced() {
      return this.isAdvanced;
   }

   public static void ЫХ() {
      NORMAL = new 8к(false);
      ADVANCED = new 8к(true);
      $VALUES = $values();
   }
}
