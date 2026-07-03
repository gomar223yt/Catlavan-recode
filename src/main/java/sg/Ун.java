package sg;

import java.lang.constant.Constable;

public enum Ун implements Constable, Comparable {
   Ун[] $VALUES;
   boolean field_243190_e;
   boolean field_243191_f;
   static Ун[] field_243189_d = new Ун[]{Ун.FIRST_PERSON, Ун.THIRD_PERSON_BACK, Ун.THIRD_PERSON_FRONT};
   Ун FIRST_PERSON;
   Ун THIRD_PERSON_BACK;
   Ун THIRD_PERSON_FRONT;

   private Ун(boolean var3, boolean var4) {
      this.field_243190_e = var3;
      this.field_243191_f = var4;
   }

   public boolean func_243192_a() {
      return this.field_243190_e;
   }

   public boolean func_243193_b() {
      return this.field_243191_f;
   }

   public Ун func_243194_c() {
      return field_243189_d[(this.ordinal() + 1) % field_243189_d.length];
   }

   public static void _э/* $VF was: 2э*/() {
      FIRST_PERSON = new Ун(true, false);
      THIRD_PERSON_BACK = new Ун(false, false);
      THIRD_PERSON_FRONT = new Ун(false, true);
      $VALUES = $values();
      field_243189_d = values();
   }
}
