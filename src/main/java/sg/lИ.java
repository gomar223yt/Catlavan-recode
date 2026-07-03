package sg;

public class lИ implements 西I {
   西I target;
   float speed;
   int distance;

   public lИ(Ды var1, float var2, int var3) {
      this(new Вл(new цМ(var1)), var2, var3);
   }

   public lИ(西I var1, float var2, int var3) {
      this.target = var1;
      this.speed = var2;
      this.distance = var3;
   }

   public float getSpeed() {
      return this.speed;
   }

   public int getDistance() {
      return this.distance;
   }

   public lИ(цМ var1, float var2, int var3) {
      this(new Вл(var1), var2, var3);
   }

   public 西I getTarget() {
      return this.target;
   }
}
