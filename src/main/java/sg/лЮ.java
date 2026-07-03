package sg;

import java.lang.constant.Constable;

public enum лЮ implements Constable, Comparable {
   static лЮ[] $VALUES = new лЮ[]{лЮ.EMPTY, лЮ.ITEM, лЮ.BLOCK, лЮ.BOW_AND_ARROW, лЮ.THROW_SPEAR, лЮ.CROSSBOW_CHARGE, лЮ.CROSSBOW_HOLD};
   boolean field_241656_h_;
   лЮ EMPTY;
   лЮ ITEM;
   лЮ BLOCK;
   лЮ BOW_AND_ARROW;
   лЮ THROW_SPEAR;
   лЮ CROSSBOW_CHARGE;
   лЮ CROSSBOW_HOLD;

   private лЮ(boolean var3) {
      this.field_241656_h_ = var3;
   }

   public boolean func_241657_a_() {
      return this.field_241656_h_;
   }

   public static void э衣() {
      EMPTY = new лЮ(false);
      ITEM = new лЮ(false);
      BLOCK = new лЮ(false);
      BOW_AND_ARROW = new лЮ(true);
      THROW_SPEAR = new лЮ(false);
      CROSSBOW_CHARGE = new лЮ(true);
      CROSSBOW_HOLD = new лЮ(true);
      $VALUES = $values();
   }
}
