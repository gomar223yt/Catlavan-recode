package sg;

import java.util.List;

public class йф extends И4 implements Ж弟 {
   static эл PRESSURE_AABB;
   Чь sensitivity;
   4ч stateContainer;
   static ъо POWERED;
   щЩ material;

   @Override
   protected int computeRedstoneStrength(Вг var1, цМ var2) {
      эл var3 = PRESSURE_AABB.offset(var2);
      List var4;
      switch (诶С.$SwitchMap$net$minecraft$block$PressurePlateBlock$Sensitivity[this.sensitivity.ordinal()]) {
         case 1:
            var4 = var1.getEntitiesWithinAABBExcludingEntity((ЪЮ)null, var3);
            break;
         case 2:
            var4 = var1.getEntitiesWithinAABB(ск.class, var3);
            break;
         default:
            return 0;
      }

      if (!var4.isEmpty()) {
         for (ЪЮ var6 : var4) {
            if (!var6.doesEntityNotTriggerPressurePlate()) {
               return 15;
            }
         }
      }

      return 0;
   }

   protected йф(Чь var1, щя$ф var2) {
      super(var2);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(POWERED, Boolean.valueOf(false)));
      this.sensitivity = var1;
   }

   @Override
   protected int getRedstoneStrength(йщ var1) {
      return var1.get(POWERED) ? 15 : 0;
   }

   @Override
   protected void playClickOnSound(西Б var1, цМ var2) {
      if (this.material != щЩ.WOOD && this.material != щЩ.NETHER_WOOD) {
         var1.playSound((М3)null, var2, фы.BLOCK_STONE_PRESSURE_PLATE_CLICK_ON, А衣.BLOCKS, 0.3F, 0.6F);
      } else {
         var1.playSound((М3)null, var2, фы.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_ON, А衣.BLOCKS, 0.3F, 0.8F);
      }
   }

   @Override
   protected void playClickOffSound(西Б var1, цМ var2) {
      if (this.material != щЩ.WOOD && this.material != щЩ.NETHER_WOOD) {
         var1.playSound((М3)null, var2, фы.BLOCK_STONE_PRESSURE_PLATE_CLICK_OFF, А衣.BLOCKS, 0.3F, 0.5F);
      } else {
         var1.playSound((М3)null, var2, фы.BLOCK_WOODEN_PRESSURE_PLATE_CLICK_OFF, А衣.BLOCKS, 0.3F, 0.7F);
      }
   }

   @Override
   protected йщ setRedstoneStrength(йщ var1, int var2) {
      return (йщ)var1.with(POWERED, Boolean.valueOf(var2 > 0));
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(POWERED);
   }

   public static void МЭ() {
      POWERED = Бм.POWERED;
   }
}
