package sg;

import java.lang.constant.Constable;

public enum Ю9 implements Constable, Comparable {
   static Ю9[] $VALUES = new Ю9[]{Ю9.Combat, Ю9.Movement, Ю9.Visuals, Ю9.Player, Ю9.Misc};
   String ы诶;
   Ю9 Combat;
   Ю9 Movement;
   Ю9 Visuals;
   Ю9 Player;
   Ю9 Misc;

   private Ю9(String var3) {
      this.ы诶 = var3;
   }

   public String Я7() {
      return this.ы诶;
   }

   public static void ЖС() {
      Combat = new Ю9("f");
      Movement = new Ю9("o");
      Visuals = new Ю9("x");
      Player = new Ю9("c");
      Misc = new Ю9("n");
      $VALUES = $values();
   }
}
