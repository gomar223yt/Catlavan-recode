package sg;

public class lВ implements аы, ът, рт, ЪХ {
   int[] warmBiomes;
   int[] field_202745_s;
   int[] field_202746_t;
   int[] field_202747_u;
   static int[] field_202744_r;
   int[] field_202743_q;

   @Override
   public int apply(弟Ы var1, int var2) {
      int var3 = (var2 & 3840) >> 8;
      var2 &= -3841;
      if (!ХЛ.isOcean(var2) && var2 != 14) {
         switch (var2) {
            case 1:
               if (var3 > 0) {
                  return var1.random(3) == 0 ? 39 : 38;
               }

               return this.warmBiomes[var1.random(this.warmBiomes.length)];
            case 2:
               if (var3 > 0) {
                  return 21;
               }

               return field_202745_s[var1.random(field_202745_s.length)];
            case 3:
               if (var3 > 0) {
                  return 32;
               }

               return field_202746_t[var1.random(field_202746_t.length)];
            case 4:
               return field_202747_u[var1.random(field_202747_u.length)];
            default:
               return 14;
         }
      } else {
         return var2;
      }
   }

   public lВ(boolean var1) {
      this.warmBiomes = field_202744_r;
      if (var1) {
         this.warmBiomes = field_202743_q;
      }
   }

   public static void РРл() {
      field_202743_q = new int[]{2, 4, 3, 6, 1, 5};
      field_202744_r = new int[]{2, 2, 2, 35, 35, 1};
      field_202745_s = new int[]{4, 29, 3, 1, 27, 6};
      field_202746_t = new int[]{4, 3, 5, 1};
      field_202747_u = new int[]{12, 12, 12, 30};
   }
}
