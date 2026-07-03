package sg;

import java.util.Iterator;

class 9П$ж implements Iterable {
   йщ DEFAULT_BLOCK_STATE;
   цч ids = new цч(16);
   int lastId;

   public static void _лВ() {
      DEFAULT_BLOCK_STATE = Рщ.AIR.getDefaultState();
   }

   @Override
   public Iterator iterator() {
      return this.ids.iterator();
   }

   private _П$ж/* $VF was: 9П$ж*/() {
   }

   public йщ stateFor(int var1) {
      йщ var2 = (йщ)this.ids.getByValue(var1);
      return var2 == null ? DEFAULT_BLOCK_STATE : var2;
   }

   public int idFor(йщ var1) {
      int var2 = this.ids.getId(var1);
      if (var2 == -1) {
         var2 = this.lastId++;
         this.ids.put(var1, var2);
      }

      return var2;
   }

   public void addMapping(йщ var1, int var2) {
      this.ids.put(var1, var2);
   }
}
