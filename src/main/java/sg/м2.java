package sg;

import java.lang.constant.Constable;

public enum м2 implements Constable, Comparable {
   static м2[] $VALUES = new м2[]{м2.MAINHAND, м2.OFFHAND, м2.FEET, м2.LEGS, м2.CHEST, м2.HEAD};
   衣4 slotType;
   int index;
   int slotIndex;
   String name;
   м2 MAINHAND;
   м2 OFFHAND;
   м2 FEET;
   м2 LEGS;
   м2 CHEST;
   м2 HEAD;

   private м2(衣4 var3, int var4, int var5, String var6) {
      this.slotType = var3;
      this.index = var4;
      this.slotIndex = var5;
      this.name = var6;
   }

   public 衣4 getSlotType() {
      return this.slotType;
   }

   public int getIndex() {
      return this.index;
   }

   public int getSlotIndex() {
      return this.slotIndex;
   }

   public String getName() {
      return this.name;
   }

   public static м2 fromString(String var0) {
      for (м2 var4 : values()) {
         if (var4.getName().equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid slot '" + var0 + "'");
   }

   public static м2 fromSlotTypeAndIndex(衣4 var0, int var1) {
      for (м2 var5 : values()) {
         if (var5.getSlotType() == var0 && var5.getIndex() == var1) {
            return var5;
         }
      }

      throw new IllegalArgumentException("Invalid slot '" + var0 + "': " + var1);
   }

   public static void ИУ() {
      MAINHAND = new м2(衣4.HAND, 0, 0, "mainhand");
      OFFHAND = new м2(衣4.HAND, 1, 5, "offhand");
      FEET = new м2(衣4.ARMOR, 0, 1, "feet");
      LEGS = new м2(衣4.ARMOR, 1, 2, "legs");
      CHEST = new м2(衣4.ARMOR, 2, 3, "chest");
      HEAD = new м2(衣4.ARMOR, 3, 4, "head");
      $VALUES = $values();
   }
}
