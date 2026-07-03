package sg;

public class в2 extends ф9 implements Ж弟 {
   1Х hangingEntity;

   @Override
   public _8 onItemUse(西П var1) {
      цМ var2 = var1.getPos();
      弟l var3 = var1.getFace();
      цМ var4 = var2.offset(var3);
      М3 var5 = var1.getPlayer();
      мЕ var6 = var1.getItem();
      if (var5 != null && !this.canPlace(var5, var3, var6, var4)) {
         return _8.FAIL;
      } else {
         Вг var7 = var1.getWorld();
         Object var8;
         if (this.hangingEntity == 1Х.PAINTING) {
            var8 = new Лд(var7, var4, var3);
         } else {
            if (this.hangingEntity != 1Х.ITEM_FRAME) {
               return _8.func_233537_a_(var7.isRemote);
            }

            var8 = new 必п(var7, var4, var3);
         }

         ЛЛ var9 = var6.getTag();
         if (var9 != null) {
            1Х.applyItemNBT(var7, var5, (ЪЮ)var8, var9);
         }

         if (((ьэ)var8).onValidSurface()) {
            if (!var7.isRemote) {
               ((ьэ)var8).playPlaceSound();
               var7.addEntity((ЪЮ)var8);
            }

            var6.shrink(1);
            return _8.func_233537_a_(var7.isRemote);
         } else {
            return _8.CONSUME;
         }
      }
   }

   public в2(1Х var1, ф9$西 var2) {
      super(var2);
      this.hangingEntity = var1;
   }

   protected boolean canPlace(М3 var1, 弟l var2, мЕ var3, цМ var4) {
      return !var2.getAxis().isVertical() && var1.canPlayerEdit(var4, var2, var3);
   }
}
