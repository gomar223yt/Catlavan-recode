package sg;

public class у2 extends 7O implements Ж弟 {
   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      мЕ var7 = var4.getHeldItem(var5);
      if (var7.getItem() == оТ.SHEARS) {
         if (!var2.isRemote) {
            弟l var8 = var6.getFace();
            弟l var9 = var8.getAxis() == 弟l$ы.Y ? var4.getHorizontalFacing().getOpposite() : var8;
            var2.playSound((М3)null, var3, фы.BLOCK_PUMPKIN_CARVE, А衣.BLOCKS, 1.0F, 1.0F);
            var2.setBlockState(var3, (йщ)Рщ.CARVED_PUMPKIN.getDefaultState().with(хЧ.FACING, var9), 11);
            нр var10 = new нр(
               var2,
               (double)var3.getX() + 0.5 + (double)var9.getXOffset() * 0.65,
               (double)var3.getY() + 0.1,
               (double)var3.getZ() + 0.5 + (double)var9.getZOffset() * 0.65,
               new мЕ(оТ.PUMPKIN_SEEDS, 4)
            );
            var10.setMotion(
               0.05 * (double)var9.getXOffset() + var2.rand.nextDouble() * 0.02, 0.05, 0.05 * (double)var9.getZOffset() + var2.rand.nextDouble() * 0.02
            );
            var2.addEntity(var10);
            var7.damageItem(1, var4, var1x -> var1x.sendBreakAnimation(var5));
         }

         return _8.func_233537_a_(var2.isRemote);
      } else {
         return super.onBlockActivated(var1, var2, var3, var4, var5, var6);
      }
   }

   @Override
   public ф2 getAttachedStem() {
      return (ф2)Рщ.ATTACHED_PUMPKIN_STEM;
   }

   protected у2(щя$ф var1) {
      super(var1);
   }

   @Override
   public У5 getStem() {
      return (У5)Рщ.PUMPKIN_STEM;
   }
}
