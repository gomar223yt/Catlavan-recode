package sg;

public class ЙЫ extends Лм implements Ж弟 {
   static 9Ы SHAPE;

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.DESTROY;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPE;
   }

   @Override
   public ЪН getRenderType(йщ var1) {
      return ЪН.INVISIBLE;
   }

   protected ЙЫ(щя$ф var1) {
      super(var1);
   }

   @Override
   public float getAmbientOcclusionLightValue(йщ var1, O0 var2, цМ var3) {
      return 1.0F;
   }

   public static void 诶М() {
      SHAPE = Лм.makeCuboidShape(5.0, 5.0, 5.0, 11.0, 11.0, 11.0);
   }
}
