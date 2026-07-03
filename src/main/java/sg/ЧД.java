package sg;

import java.lang.constant.Constable;
import java.util.Arrays;

public enum ЧД implements Constable, Comparable {
   ЧД[] $VALUES;
   int[] field_239183_g_;
   2Ф field_239184_h_;
   static ЧД[][] field_239185_i_;
   ЧД P123;
   ЧД P213;
   ЧД P132;
   ЧД P231;
   ЧД P312;
   ЧД P321;

   private ЧД(int var3, int var4, int var5) {
      this.field_239183_g_ = new int[]{var3, var4, var5};
      this.field_239184_h_ = new 2Ф();
      this.field_239184_h_.func_232605_a_(0, this.func_239187_a_(0), 1.0F);
      this.field_239184_h_.func_232605_a_(1, this.func_239187_a_(1), 1.0F);
      this.field_239184_h_.func_232605_a_(2, this.func_239187_a_(2), 1.0F);
   }

   public ЧД func_239188_a_(ЧД var1) {
      return field_239185_i_[this.ordinal()][var1.ordinal()];
   }

   public int func_239187_a_(int var1) {
      return this.field_239183_g_[var1];
   }

   public 2Ф func_239186_a_() {
      return this.field_239184_h_;
   }

   public static void Му() {
      P123 = new ЧД(0, 1, 2);
      P213 = new ЧД(1, 0, 2);
      P132 = new ЧД(0, 2, 1);
      P231 = new ЧД(1, 2, 0);
      P312 = new ЧД(2, 0, 1);
      P321 = new ЧД(2, 1, 0);
      $VALUES = $values();
      field_239185_i_ = (ЧД[][])诶У.make(new ЧД[values().length][values().length], var0 -> {
         for (ЧД var4 : values()) {
            for (ЧД var8 : values()) {
               int[] var9 = new int[3];

               for (int var10 = 0; var10 < 3; var10++) {
                  var9[var10] = var4.field_239183_g_[var8.field_239183_g_[var10]];
               }

               ЧД var11 = Arrays.stream(values()).filter(var1 -> Arrays.equals(var1.field_239183_g_, var9)).findFirst().get();
               var0[var4.ordinal()][var8.ordinal()] = var11;
            }
         }
      });
   }
}
