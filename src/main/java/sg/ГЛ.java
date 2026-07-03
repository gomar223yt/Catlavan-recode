package sg;

import java.lang.constant.Constable;

public enum ГЛ implements Constable, Comparable {
   ГЛ[] $VALUES;
   бВ sound;
   ГЛ SHOW;
   ГЛ HIDE;

   private ГЛ(бВ var3) {
      this.sound = var3;
   }

   public void playSound(а9 var1) {
      var1.play(цъ.master(this.sound, 1.0F, 1.0F));
   }

   public static void ч9Е() {
      SHOW = new ГЛ(фы.UI_TOAST_IN);
      HIDE = new ГЛ(фы.UI_TOAST_OUT);
      $VALUES = $values();
   }
}
