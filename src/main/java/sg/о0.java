package sg;

public class о0 extends тЛ implements Ж弟 {
   static 9Ы LILY_PAD_AABB;

   @Override
   protected boolean isValidGround(йщ var1, O0 var2, цМ var3) {
      Сй var4 = var2.getFluidState(var3);
      Сй var5 = var2.getFluidState(var3.up());
      return (var4.getFluid() == яЙ.WATER || var1.getMaterial() == щЩ.ICE) && var5.getFluid() == яЙ.EMPTY;
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      super.onEntityCollision(var1, var2, var3, var4);
      if (var2 instanceof Oм && var4 instanceof ьТ) {
         var2.destroyBlock(new цМ(var3), true, var4);
      }
   }

   protected о0(щя$ф var1) {
      super(var1);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return LILY_PAD_AABB;
   }

   public static void Йн() {
      LILY_PAD_AABB = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 1.5, 15.0);
   }
}
