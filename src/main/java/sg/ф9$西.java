package sg;

import java.lang.constant.Constable;

public class ф9$西 implements Constable, Comparable {
   int maxDamage;
   int maxStackSize = 64;
   Хг rarity = Хг.COMMON;
   ф9 containerItem;
   БР food;
   ЬШ group;
   boolean immuneToFire;

   public ф9$西 maxDamage(int var1) {
      this.maxDamage = var1;
      this.maxStackSize = 1;
      return this;
   }

   public ф9$西 maxStackSize(int var1) {
      if (this.maxDamage > 0) {
         throw new RuntimeException("Unable to have damage AND stack.");
      } else {
         this.maxStackSize = var1;
         return this;
      }
   }

   public ф9$西 rarity(Хг var1) {
      this.rarity = var1;
      return this;
   }

   public ф9$西 containerItem(ф9 var1) {
      this.containerItem = var1;
      return this;
   }

   public ф9$西 food(БР var1) {
      this.food = var1;
      return this;
   }

   public ф9$西 group(ЬШ var1) {
      this.group = var1;
      return this;
   }

   public ф9$西 isImmuneToFire() {
      this.immuneToFire = true;
      return this;
   }

   public ф9$西 defaultMaxDamage(int var1) {
      return this.maxDamage == 0 ? this.maxDamage(var1) : this;
   }
}
