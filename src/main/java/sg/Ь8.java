package sg;

import java.lang.constant.Constable;

public enum Ь8 implements Constable, Comparable {
   Ь8[] $VALUES;
   String name;
   Лм block;
   Ь8 OAK;
   Ь8 SPRUCE;
   Ь8 BIRCH;
   Ь8 JUNGLE;
   Ь8 ACACIA;
   Ь8 DARK_OAK;

   private Ь8(Лм var3, String var4) {
      this.name = var4;
      this.block = var3;
   }

   public String getName() {
      return this.name;
   }

   public Лм asPlank() {
      return this.block;
   }

   @Override
   public String toString() {
      return this.name;
   }

   public static Ь8 byId(int var0) {
      Ь8[] var1 = values();
      if (var0 < 0 || var0 >= var1.length) {
         var0 = 0;
      }

      return var1[var0];
   }

   public static Ь8 getTypeFromString(String var0) {
      Ь8[] var1 = values();

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2].getName().equals(var0)) {
            return var1[var2];
         }
      }

      return var1[0];
   }

   public static void жК() {
      OAK = new Ь8(Рщ.OAK_PLANKS, "oak");
      SPRUCE = new Ь8(Рщ.SPRUCE_PLANKS, "spruce");
      BIRCH = new Ь8(Рщ.BIRCH_PLANKS, "birch");
      JUNGLE = new Ь8(Рщ.JUNGLE_PLANKS, "jungle");
      ACACIA = new Ь8(Рщ.ACACIA_PLANKS, "acacia");
      DARK_OAK = new Ь8(Рщ.DARK_OAK_PLANKS, "dark_oak");
      $VALUES = $values();
   }
}
