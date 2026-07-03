package sg;

public class Мл implements Runnable {
   Runnable field_218825_b;
   int field_218824_a;

   @Override
   public void run() {
      this.field_218825_b.run();
   }

   public Мл(int var1, Runnable var2) {
      this.field_218824_a = var1;
      this.field_218825_b = var2;
   }

   public int getScheduledTime() {
      return this.field_218824_a;
   }
}
