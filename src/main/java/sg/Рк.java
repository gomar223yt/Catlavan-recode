package sg;

public class Рк implements Runnable {
   Ьм data;

   @Override
   public void run() {
      this.data.markDirty();
   }

   public Рк(Ьм var1) {
      this.data = var1;
   }
}
