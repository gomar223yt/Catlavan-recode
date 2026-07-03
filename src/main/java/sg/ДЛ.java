package sg;

public class ДЛ extends lЭ {
   @Override
   public boolean isInstant() {
      return true;
   }

   @Override
   public boolean isReady(int var1, int var2) {
      return var1 >= 1;
   }

   public ДЛ(АК var1, int var2) {
      super(var1, var2);
   }
}
