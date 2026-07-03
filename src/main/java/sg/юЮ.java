package sg;

public class юЮ extends Пр implements Шс {
   Шс field_216140_b;

   public Ия func_230420_a_() {
      return йы.GROUP;
   }

   @Override
   protected Шс combineChildren(Шс[] var1) {
      switch (var1.length) {
         case 0:
            return field_216140_b;
         case 1:
            return var1[0];
         case 2:
            Шс var2 = var1[0];
            Шс var3 = var1[1];
            return (var2x, var3x) -> {
               var2.expand(var2x, var3x);
               var3.expand(var2x, var3x);
               return true;
            };
         default:
            return (var1x, var2x) -> {
               for (Шс var6 : var1) {
                  var6.expand(var1x, var2x);
               }

               return true;
            };
      }
   }

   юЮ(пЯ[] var1, _Ъ[] var2) {
      super(var1, var2);
   }
}
