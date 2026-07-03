package sg;

import java.lang.constant.Constable;

public enum В3 implements Constable, Comparable {
   static В3[] $VALUES = new В3[]{
      В3.NONE,
      В3.THIRD_PERSON_LEFT_HAND,
      В3.THIRD_PERSON_RIGHT_HAND,
      В3.FIRST_PERSON_LEFT_HAND,
      В3.FIRST_PERSON_RIGHT_HAND,
      В3.HEAD,
      В3.GUI,
      В3.GROUND,
      В3.FIXED
   };
   static В3 FIRST_PERSON_LEFT_HAND = new В3();
   static В3 FIRST_PERSON_RIGHT_HAND = new В3();
   В3 NONE;
   В3 THIRD_PERSON_LEFT_HAND;
   В3 THIRD_PERSON_RIGHT_HAND;
   В3 HEAD;
   В3 GUI;
   В3 GROUND;
   В3 FIXED;

   public boolean isFirstPerson() {
      return this == FIRST_PERSON_LEFT_HAND || this == FIRST_PERSON_RIGHT_HAND;
   }

   public static void бв() {
      NONE = new В3();
      THIRD_PERSON_LEFT_HAND = new В3();
      THIRD_PERSON_RIGHT_HAND = new В3();
      FIRST_PERSON_LEFT_HAND = new В3();
      FIRST_PERSON_RIGHT_HAND = new В3();
      HEAD = new В3();
      GUI = new В3();
      GROUND = new В3();
      FIXED = new В3();
      $VALUES = $values();
   }
}
