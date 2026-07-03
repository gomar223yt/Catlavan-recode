package sg;

public class lл extends ф9 implements Ж弟 {
   public lл(ф9$西 var1) {
      super(var1);
   }

   @Override
   public _8 itemInteractionForEntity(мЕ var1, М3 var2, ск var3, ф var4) {
      if (var1.hasDisplayName() && !(var3 instanceof М3)) {
         if (!var2.world.isRemote && var3.isAlive()) {
            var3.setCustomName(var1.getDisplayName());
            if (var3 instanceof 0Ф) {
               ((0Ф)var3).enablePersistence();
            }

            var1.shrink(1);
         }

         return _8.func_233537_a_(var2.world.isRemote);
      } else {
         return _8.PASS;
      }
   }
}
