package sg;

public class Ъа extends ЕК implements Ж弟 {
   static 9Ы SHAPE;

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      this.teleport(var1, var2, var3);
      return _8.func_233537_a_(var2.isRemote);
   }

   public Ъа(щя$ф var1) {
      super(var1);
   }

   @Override
   protected int getFallDelay() {
      return 5;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   private void teleport(йщ var1, Вг var2, цМ var3) {
      for (int var4 = 0; var4 < 1000; var4++) {
         цМ var5 = var3.add(
            var2.rand.nextInt(16) - var2.rand.nextInt(16), var2.rand.nextInt(8) - var2.rand.nextInt(8), var2.rand.nextInt(16) - var2.rand.nextInt(16)
         );
         if (var2.getBlockState(var5).isAir()) {
            if (var2.isRemote) {
               for (int var6 = 0; var6 < 128; var6++) {
                  double var7 = var2.rand.nextDouble();
                  float var9 = (var2.rand.nextFloat() - 0.5F) * 0.2F;
                  float var10 = (var2.rand.nextFloat() - 0.5F) * 0.2F;
                  float var11 = (var2.rand.nextFloat() - 0.5F) * 0.2F;
                  double var12 = УХ.lerp(var7, (double)var5.getX(), (double)var3.getX()) + (var2.rand.nextDouble() - 0.5) + 0.5;
                  double var14 = УХ.lerp(var7, (double)var5.getY(), (double)var3.getY()) + var2.rand.nextDouble() - 0.5;
                  double var16 = УХ.lerp(var7, (double)var5.getZ(), (double)var3.getZ()) + (var2.rand.nextDouble() - 0.5) + 0.5;
                  var2.addParticle(ъН.PORTAL, var12, var14, var16, (double)var9, (double)var10, (double)var11);
               }
            } else {
               var2.setBlockState(var5, var1, 2);
               var2.removeBlock(var3, false);
            }

            return;
         }
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   public static void Лы() {
      SHAPE = Лм.makeCuboidShape(1.0, 0.0, 1.0, 15.0, 16.0, 15.0);
   }

   @Override
   public void onBlockClicked(йщ var1, Вг var2, цМ var3, М3 var4) {
      this.teleport(var1, var2, var3);
   }
}
