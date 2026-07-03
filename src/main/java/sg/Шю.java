package sg;

public class Шю extends ф9 implements Ж弟 {
   1Х temptedEntity;
   int damageAmount;

   @Override
   public ащ onItemRightClick(Вг var1, М3 var2, ф var3) {
      мЕ var4 = var2.getHeldItem(var3);
      if (var1.isRemote) {
         return ащ.resultPass(var4);
      } else {
         ЪЮ var5 = var2.getRidingEntity();
         if (var2.isPassenger() && var5 instanceof ЖА && var5.getType() == this.temptedEntity) {
            ЖА var6 = (ЖА)var5;
            if (var6.boost()) {
               var4.damageItem(this.damageAmount, var2, var1x -> var1x.sendBreakAnimation(var3));
               if (var4.isEmpty()) {
                  мЕ var7 = new мЕ(оТ.FISHING_ROD);
                  var7.setTag(var4.getTag());
                  return ащ.resultSuccess(var7);
               }

               return ащ.resultSuccess(var4);
            }
         }

         var2.addStat(Oс.ITEM_USED.get(this));
         return ащ.resultPass(var4);
      }
   }

   public Шю(ф9$西 var1, 1Х var2, int var3) {
      super(var1);
      this.temptedEntity = var2;
      this.damageAmount = var3;
   }
}
