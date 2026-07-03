package sg;

public final class ОХ implements AutoCloseable {
   西ж mc;
   ЪО monitorHandler;

   public пЪ create(Бв var1, String var2, String var3) {
      return new пЪ(this.mc, this.monitorHandler, var1, var2, var3);
   }

   public ОХ(西ж var1) {
      this.mc = var1;
      this.monitorHandler = new ЪО(6ф::new);
   }

   @Override
   public void close() {
      this.monitorHandler.close();
   }
}
