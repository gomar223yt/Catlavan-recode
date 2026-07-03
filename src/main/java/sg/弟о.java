package sg;

import java.lang.constant.Constable;

public enum 弟о implements Constable, Comparable, НO {
   static 弟о[] $VALUES = new 弟о[]{弟о.TOP, 弟о.BOTTOM};
   String name;
   弟о TOP;
   弟о BOTTOM;

   private 弟о(String var3) {
      this.name = var3;
   }

   @Override
   public String toString() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static void 西Д() {
      TOP = new 弟о("top");
      BOTTOM = new 弟о("bottom");
      $VALUES = $values();
   }
}
