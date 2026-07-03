package sg;

public class 弟е extends лЦ {
   Вг world;

   @Override
   protected float getStandingEyeHeight(衣й var1, оР var2) {
      return 0.45F;
   }

   @Override
   public boolean attackEntityAsMob(ЪЮ var1) {
      if (super.attackEntityAsMob(var1)) {
         if (var1 instanceof ск) {
            byte var2 = 0;
            if (this.world.getDifficulty() == яl.NORMAL) {
               var2 = 7;
            } else if (this.world.getDifficulty() == яl.HARD) {
               var2 = 15;
            }

            if (var2 > 0) {
               ((ск)var1).addPotionEffect(new хЛ(кЕ.POISON, var2 * 20, 0));
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static 西0$西 registerAttributes() {
      return лЦ.func_234305_eI_().createMutableAttribute(Эч.MAX_HEALTH, 12.0);
   }

   public 弟е(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public бс onInitialSpawn(э必 var1, жД var2, Ар var3, бс var4, ЛЛ var5) {
      return var4;
   }
}
