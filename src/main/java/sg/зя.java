package sg;

public class зя extends Йк implements Ж弟, Ж0 {
   static 9Ы[] SHAPES;

   public static void жх() {
      SHAPES = new 9Ы[]{
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 2.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 3.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 4.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 5.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 6.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 7.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 8.0, 16.0),
         Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 9.0, 16.0)
      };
   }

   public зя(щя$ф var1) {
      super(var1);
   }

   @Override
   protected Ж弟 getSeedsItem() {
      return оТ.CARROT;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return SHAPES[var1.get(this.getAgeProperty())];
   }
}
