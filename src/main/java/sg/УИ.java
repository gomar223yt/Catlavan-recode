package sg;

import java.util.Objects;

public class УИ implements мМ {
   до modelLocation;
   АЫ rotation;
   boolean uvLock;
   int weight;

   @Override
   public String toString() {
      return "Variant{modelLocation=" + this.modelLocation + ", rotation=" + this.rotation + ", uvLock=" + this.uvLock + ", weight=" + this.weight + "}";
   }

   public до getModelLocation() {
      return this.modelLocation;
   }

   @Override
   public АЫ getRotation() {
      return this.rotation;
   }

   public int getWeight() {
      return this.weight;
   }

   public УИ(до var1, АЫ var2, boolean var3, int var4) {
      this.modelLocation = var1;
      this.rotation = var2;
      this.uvLock = var3;
      this.weight = var4;
   }

   @Override
   public boolean isUvLock() {
      return this.uvLock;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof УИ)) {
         return false;
      } else {
         УИ var2 = (УИ)var1;
         return this.modelLocation.equals(var2.modelLocation)
            && Objects.equals(this.rotation, var2.rotation)
            && this.uvLock == var2.uvLock
            && this.weight == var2.weight;
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.modelLocation.hashCode();
      var1 = 31 * var1 + this.rotation.hashCode();
      var1 = 31 * var1 + Boolean.valueOf(this.uvLock).hashCode();
      return 31 * var1 + this.weight;
   }
}
