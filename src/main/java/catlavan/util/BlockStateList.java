package catlavan.util;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import sg.OХ;
import sg.Рщ;
import sg.зЦ;
import sg.йщ;

public class BlockStateList implements OХ {
   public List asSingletonList(зЦ var1) {
      this.х.set(0, var1);
      return this.х;
   }

   public void add(зЦ var1, йщ var2) {
      if (var1 != null) {
         this.Ц.add(var1);
         this.в.add(var2);
      }
   }

   public зЦ getPos(int var1) {
      return (зЦ)this.Ц.get(var1);
   }

   public йщ getState(int var1) {
      return var1 >= 0 && var1 < this.в.size() ? (йщ)this.в.get(var1) : Рщ.AIR.getDefaultState();
   }

   public int size() {
      return this.Ц.size();
   }

   public void clear() {
      this.Ц.clear();
      this.в.clear();
   }

   public BlockStateList() {
      this.Ц = new ArrayList();
      this.в = new ArrayList();
      this.х = Arrays.asList();
   }
}
