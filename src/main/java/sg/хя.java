package sg;

public class хя implements еЦ {
   static хя INSTANCE;

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3) {
   }

   public static void фа() {
      INSTANCE = new хя();
   }

   public static хя get() {
      return INSTANCE;
   }

   @Override
   public void scheduleTick(цМ var1, Object var2, int var3, 7я var4) {
   }

   @Override
   public boolean isTickScheduled(цМ var1, Object var2) {
      return false;
   }

   @Override
   public boolean isTickPending(цМ var1, Object var2) {
      return false;
   }
}
