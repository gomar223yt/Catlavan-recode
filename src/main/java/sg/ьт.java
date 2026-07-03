package sg;

public class ьт extends Пр implements Шс {
   Шс field_216140_b;

   ьт(пЯ[] var1, _Ъ[] var2) {
      super(var1, var2);
   }

   @Override
   protected Шс combineChildren(Шс[] var1) {
      switch (var1.length) {
         case 0:
            return field_216140_b;
         case 1:
            return var1[0];
         case 2:
            return var1[0].sequence(var1[1]);
         default:
            return (var1x, var2) -> {
               for (Шс var6 : var1) {
                  if (!var6.expand(var1x, var2)) {
                     return false;
                  }
               }

               return true;
            };
      }
   }

   public Ия func_230420_a_() {
      return йы.SEQUENCE;
   }
}
