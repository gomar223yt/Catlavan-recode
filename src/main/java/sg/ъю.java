package sg;

public class ъю extends ф9 implements Ж弟 {
   @Override
   public _8 itemInteractionForEntity(мЕ var1, М3 var2, ск var3, ф var4) {
      if (var3 instanceof Шм && var3.isAlive()) {
         Шм var5 = (Шм)var3;
         if (!var5.isHorseSaddled() && var5.func_230264_L__()) {
            if (!var2.world.isRemote) {
               var5.func_230266_a_(А衣.NEUTRAL);
               var1.shrink(1);
            }

            return _8.func_233537_a_(var2.world.isRemote);
         }
      }

      return _8.PASS;
   }

   public ъю(ф9$西 var1) {
      super(var1);
   }
}
