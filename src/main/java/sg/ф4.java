package sg;

public class ф4 extends lЭ {
   public ф4(АК var1, int var2) {
      super(var1, var2);
   }

   @Override
   public void removeAttributesModifiersFromEntity(ск var1, 诶6 var2, int var3) {
      super.removeAttributesModifiersFromEntity(var1, var2, var3);
      if (var1.getHealth() > var1.getMaxHealth()) {
         var1.setHealth(var1.getMaxHealth());
      }
   }
}
