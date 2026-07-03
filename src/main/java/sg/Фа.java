package sg;

import java.lang.constant.Constable;

public enum Фа implements Constable, Comparable {
   Фа[] $VALUES;
   int weight;
   Фа COMMON;
   Фа UNCOMMON;
   Фа RARE;
   Фа VERY_RARE;

   private Фа(int var3) {
      this.weight = var3;
   }

   public int getWeight() {
      return this.weight;
   }

   public static void Эь() {
      COMMON = new Фа(10);
      UNCOMMON = new Фа(5);
      RARE = new Фа(2);
      VERY_RARE = new Фа(1);
      $VALUES = $values();
   }
}
