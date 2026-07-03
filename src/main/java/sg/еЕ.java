package sg;

import java.util.function.Predicate;

public class еЕ implements щЮ {
   цч registry;
   Object defaultState;

   @Override
   public boolean func_230341_a_(Predicate var1) {
      return true;
   }

   @Override
   public int idFor(Object var1) {
      int var2 = this.registry.getId(var1);
      return var2 == -1 ? 0 : var2;
   }

   @Override
   public int getSerializedSize() {
      return 6д.getVarIntSize(0);
   }

   @Override
   public void write(6д var1) {
   }

   @Override
   public Object get(int var1) {
      Object var2 = this.registry.getByValue(var1);
      return var2 == null ? this.defaultState : var2;
   }

   public еЕ(цч var1, Object var2) {
      this.registry = var1;
      this.defaultState = var2;
   }

   @Override
   public void read(Мк var1) {
   }

   @Override
   public void read(6д var1) {
   }
}
