package sg;

public class УП extends зъ implements Ж弟 {
   private void bounceEntity(ЪЮ var1) {
      Ды var2 = var1.getMotion();
      if (var2.y < 0.0) {
         double var3 = var1 instanceof ск ? 1.0 : 0.8;
         var1.setMotion(var2.x, -var2.y * var3, var2.z);
      }
   }

   @Override
   public void onLanded(O0 var1, ЪЮ var2) {
      if (var2.isSuppressingBounce()) {
         super.onLanded(var1, var2);
      } else {
         this.bounceEntity(var2);
      }
   }

   public УП(щя$ф var1) {
      super(var1);
   }

   @Override
   public void onEntityWalk(Вг var1, цМ var2, ЪЮ var3) {
      double var4 = Math.abs(var3.getMotion().y);
      if (var4 < 0.1 && !var3.isSteppingCarefully()) {
         double var6 = 0.4 + var4 * 0.2;
         var3.setMotion(var3.getMotion().mul(var6, 1.0, var6));
      }

      super.onEntityWalk(var1, var2, var3);
   }

   @Override
   public void onFallenUpon(Вг var1, цМ var2, ЪЮ var3, float var4) {
      if (var3.isSuppressingBounce()) {
         super.onFallenUpon(var1, var2, var3, var4);
      } else {
         var3.onLivingFall(var4, 0.0F);
      }
   }
}
