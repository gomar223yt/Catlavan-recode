package sg;

public class чЫ extends ф9 implements Ж弟 {
   @Override
   public мЕ onItemUseFinish(мЕ var1, Вг var2, ск var3) {
      мЕ var4 = super.onItemUseFinish(var1, var2, var3);
      return var3 instanceof М3 && ((М3)var3).abilities.isCreativeMode ? var4 : new мЕ(оТ.BOWL);
   }

   public чЫ(ф9$西 var1) {
      super(var1);
   }
}
