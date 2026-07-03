package sg;

import java.util.Set;
import java.util.function.Predicate;

public class Iи implements Predicate {
   йщ state;
   ЛЛ tag;
   Set properties;

   public boolean place(Oм var1, цМ var2, int var3) {
      йщ var4 = Лм.getValidBlockForPosition(this.state, var1, var2);
      if (var4.isAir()) {
         var4 = this.state;
      }

      if (!var1.setBlockState(var2, var4, var3)) {
         return false;
      } else {
         if (this.tag != null) {
            ев var5 = var1.getTileEntity(var2);
            if (var5 != null) {
               ЛЛ var6 = this.tag.copy();
               var6.putInt("x", var2.getX());
               var6.putInt("y", var2.getY());
               var6.putInt("z", var2.getZ());
               var5.read(var4, var6);
            }
         }

         return true;
      }
   }

   public йщ getState() {
      return this.state;
   }

   public boolean test(ъМ var1) {
      йщ var2 = var1.getBlockState();
      if (!var2.isIn(this.state.getBlock())) {
         return false;
      } else {
         for (ЩФ var4 : this.properties) {
            if (var2.get(var4) != this.state.get(var4)) {
               return false;
            }
         }

         if (this.tag == null) {
            return true;
         } else {
            ев var5 = var1.getTileEntity();
            return var5 != null && ЦР.areNBTEquals(this.tag, var5.write(new ЛЛ()), true);
         }
      }
   }

   public Iи(йщ var1, Set var2, ЛЛ var3) {
      this.state = var1;
      this.properties = var2;
      this.tag = var3;
   }
}
