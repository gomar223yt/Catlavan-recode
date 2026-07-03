package sg;

abstract class ет implements AutoCloseable {
   boolean field_195687_a;

   private ет() {
   }

   protected abstract void func_195684_a(int var1);

   protected abstract int func_195683_b(long var1, int var3);

   void func_195686_a(long var1, int var3) {
      this.func_195684_a(var3);
   }

   int func_195682_a(long var1, long var3, int var5) {
      return this.func_195683_b(var3, var5);
   }

   @Override
   public abstract void close();

   int func_195685_a(long var1) {
      return this.field_195687_a ? 1 : 0;
   }
}
