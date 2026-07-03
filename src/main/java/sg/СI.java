package sg;

import java.lang.constant.Constable;
import java.util.function.Function;

public enum СI implements Constable, Comparable {
   СI[] $VALUES;
   String name;
   Function tutorial;
   СI NONE;
   СI MOVEMENT;
   СI FIND_TREE;
   СI PUNCH_TREE;
   СI OPEN_INVENTORY;
   СI CRAFT_PLANKS;

   private СI(String var3, Function var4) {
      this.name = var3;
      this.tutorial = var4;
   }

   public НЗ create(х必 var1) {
      return (НЗ)this.tutorial.apply(var1);
   }

   public String getName() {
      return this.name;
   }

   public static СI byName(String var0) {
      for (СI var4 : values()) {
         if (var4.name.equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }

   public static void П必() {
      MOVEMENT = new СI("movement", эй::new);
      FIND_TREE = new СI("find_tree", ыБ::new);
      PUNCH_TREE = new СI("punch_tree", цУ::new);
      OPEN_INVENTORY = new СI("open_inventory", жх::new);
      CRAFT_PLANKS = new СI("craft_planks", дБ::new);
      NONE = new СI("none", П0::new);
      $VALUES = $values();
   }
}
