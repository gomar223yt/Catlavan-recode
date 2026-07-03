package sg;

import com.mojang.datafixers.util.Pair;
import java.lang.constant.Constable;

class ЗВ$西 extends иЛ implements Constable, Comparable {
   м2 val$equipmentslottype;

   @Override
   public boolean canTakeStack(М3 var1) {
      мЕ var2 = this.getStack();
      return !var2.isEmpty() && !var1.isCreative() && ЯО.hasBindingCurse(var2) ? false : super.canTakeStack(var1);
   }

   @Override
   public Pair getBackground() {
      return Pair.of(ЗВ.LOCATION_BLOCKS_TEXTURE, ЗВ.ARMOR_SLOT_TEXTURES[this.val$equipmentslottype.getIndex()]);
   }

   @Override
   public boolean isItemValid(мЕ var1) {
      return this.val$equipmentslottype == 0Ф.getSlotForItemStack(var1);
   }

   @Override
   public int getSlotStackLimit() {
      return 1;
   }

   ЗВ$西(ЗВ var1, ЬЕ var2, int var3, int var4, int var5, м2 var6) {
      this.val$equipmentslottype = var6;
      super(var2, var3, var4, var5);
   }
}
