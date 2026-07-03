package sg;

public class 8l extends ф9 implements Ж弟 {
   public _l/* $VF was: 8l*/(ф9$西 var1) {
      super(var1);
   }

   @Override
   public мЕ onItemUseFinish(мЕ var1, Вг var2, ск var3) {
      мЕ var4 = super.onItemUseFinish(var1, var2, var3);
      ЛЛ var5 = var1.getTag();
      if (var5 != null && var5.contains("Effects", 9)) {
         Мк var6 = var5.getList("Effects", 10);

         for (int var7 = 0; var7 < var6.size(); var7++) {
            int var8 = 160;
            ЛЛ var9 = var6.getCompound(var7);
            if (var9.contains("EffectDuration", 3)) {
               var8 = var9.getInt("EffectDuration");
            }

            lЭ var10 = lЭ.get(var9.getByte("EffectId"));
            if (var10 != null) {
               var3.addPotionEffect(new хЛ(var10, var8));
            }
         }
      }

      return var3 instanceof М3 && ((М3)var3).abilities.isCreativeMode ? var4 : new мЕ(оТ.BOWL);
   }

   public static void addEffect(мЕ var0, lЭ var1, int var2) {
      ЛЛ var3 = var0.getOrCreateTag();
      Мк var4 = var3.getList("Effects", 9);
      ЛЛ var5 = new ЛЛ();
      var5.putByte("EffectId", (byte)lЭ.getId(var1));
      var5.putInt("EffectDuration", var2);
      var4.add(var5);
      var3.put("Effects", var4);
   }
}
