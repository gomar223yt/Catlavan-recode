package sg;

public abstract class Ы衣 extends лщ implements мж {
   boolean successful = true;

   public void setSuccessful(boolean var1) {
      this.successful = var1;
   }

   @Override
   protected void playDispenseSound(ь_ var1) {
      var1.getWorld().playEvent(this.isSuccessful() ? 1000 : 1001, var1.getBlockPos(), 0);
   }

   public boolean isSuccessful() {
      return this.successful;
   }
}
