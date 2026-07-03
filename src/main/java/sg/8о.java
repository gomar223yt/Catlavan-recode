package sg;

import java.lang.constant.Constable;

class 8о implements Constable, Comparable {
   int xOffset;
   int yOffset;
   int field_211227_c;
   int field_211228_d;
   8о field_211229_e;
   8о field_211230_f;
   boolean field_211231_g;

   private _о/* $VF was: 8о*/(int var1, int var2, int var3, int var4) {
      this.xOffset = var1;
      this.yOffset = var2;
      this.field_211227_c = var3;
      this.field_211228_d = var4;
   }

   8о func_211224_a(1ж var1) {
      if (this.field_211229_e != null && this.field_211230_f != null) {
         8о var6 = this.field_211229_e.func_211224_a(var1);
         if (var6 == null) {
            var6 = this.field_211230_f.func_211224_a(var1);
         }

         return var6;
      } else if (this.field_211231_g) {
         return null;
      } else {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         if (var2 > this.field_211227_c || var3 > this.field_211228_d) {
            return null;
         } else if (var2 == this.field_211227_c && var3 == this.field_211228_d) {
            this.field_211231_g = true;
            return this;
         } else {
            int var4 = this.field_211227_c - var2;
            int var5 = this.field_211228_d - var3;
            if (var4 > var5) {
               this.field_211229_e = new 8о(this.xOffset, this.yOffset, var2, this.field_211228_d);
               this.field_211230_f = new 8о(this.xOffset + var2 + 1, this.yOffset, this.field_211227_c - var2 - 1, this.field_211228_d);
            } else {
               this.field_211229_e = new 8о(this.xOffset, this.yOffset, this.field_211227_c, var3);
               this.field_211230_f = new 8о(this.xOffset, this.yOffset + var3 + 1, this.field_211227_c, this.field_211228_d - var3 - 1);
            }

            return this.field_211229_e.func_211224_a(var1);
         }
      }
   }
}
