package sg;

public class аГ extends тЛ implements Ж弟 {
   lЭ stewEffect;
   int stewEffectDuration;
   static 9Ы SHAPE;

   public lЭ getStewEffect() {
      return this.stewEffect;
   }

   public int getStewEffectDuration() {
      return this.stewEffectDuration;
   }

   @Override
   public щя$Л getOffsetType() {
      return щя$Л.XZ;
   }

   public аГ(lЭ var1, int var2, щя$ф var3) {
      super(var3);
      this.stewEffect = var1;
      if (var1.isInstant()) {
         this.stewEffectDuration = var2;
      } else {
         this.stewEffectDuration = var2 * 20;
      }
   }

   public static void дЬ() {
      SHAPE = Лм.makeCuboidShape(5.0, 0.0, 5.0, 11.0, 10.0, 11.0);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      Ды var5 = var1.getOffset(var2, var3);
      return SHAPE.withOffset(var5.x, var5.y, var5.z);
   }
}
