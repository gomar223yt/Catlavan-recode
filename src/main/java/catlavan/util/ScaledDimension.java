package catlavan.util;

import java.awt.Dimension;
import java.util.Map;

public class ScaledDimension implements Map {
   public float getHeight() {
      return this.дO;
   }

   public boolean isRelative() {
      return this.Ъо;
   }

   public Dimension toDimension(int var1, int var2) {
      return this.Ъо ? new Dimension((int)(this.дт * (float)var1), (int)(this.дO * (float)var2)) : new Dimension((int)this.дт, (int)this.дO);
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof ScaledDimension)) {
         return false;
      } else {
         ScaledDimension var2 = (ScaledDimension)var1;
         if (this.Ъо != var2.Ъо) {
            return false;
         } else {
            return this.дт != var2.дт ? false : this.дO == var2.дO;
         }
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.Ъо ? 1 : 0;
      var1 = var1 * 37 + (int)this.дт;
      return var1 * 37 + (int)this.дO;
   }

   public ScaledDimension(boolean var1, float var2, float var3) {
      this.Ъо = false;
      this.Ъо = var1;
      this.дт = var2;
      this.дO = var3;
   }

   public float getWidth() {
      return this.дт;
   }
}
