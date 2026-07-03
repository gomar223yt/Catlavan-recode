package sg;

public class 40 extends мт implements Ж弟, 4ь, 6ь, Оз, 4l {
   public _0/* $VF was: 40*/(щя$ф var1) {
      super(var1, () -> ЮЮ.TRAPPED_CHEST);
   }

   @Override
   public boolean canProvidePower(йщ var1) {
      return true;
   }

   @Override
   public int getStrongPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return var4 == 弟l.UP ? var1.getWeakPower(var2, var3, var4) : 0;
   }

   @Override
   protected Оы getOpenStat() {
      return Oс.CUSTOM.get(Oс.TRIGGER_TRAPPED_CHEST);
   }

   @Override
   public int getWeakPower(йщ var1, O0 var2, цМ var3, 弟l var4) {
      return УХ.clamp(7Д.getPlayersUsing(var2, var3), 0, 15);
   }

   @Override
   public ев createNewTileEntity(O0 var1) {
      return new Г8();
   }
}
