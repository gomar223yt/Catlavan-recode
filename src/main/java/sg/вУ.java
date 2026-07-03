package sg;

public class вУ extends lЭ implements Ж弟 {
   @Override
   public void removeAttributesModifiersFromEntity(ск var1, 诶6 var2, int var3) {
      var1.setAbsorptionAmount(var1.getAbsorptionAmount() - (float)(4 * (var3 + 1)));
      super.removeAttributesModifiersFromEntity(var1, var2, var3);
   }

   protected вУ(АК var1, int var2) {
      super(var1, var2);
   }

   @Override
   public void applyAttributesModifiersToEntity(ск var1, 诶6 var2, int var3) {
      var1.setAbsorptionAmount(var1.getAbsorptionAmount() + (float)(4 * (var3 + 1)));
      super.applyAttributesModifiersToEntity(var1, var2, var3);
   }
}
