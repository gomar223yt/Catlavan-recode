package sg;

import java.util.function.Consumer;

class Г9$西 implements AutoCloseable, Г9 {
   String val$name;
   Consumer val$p_213140_1_;

   @Override
   public String toString() {
      return this.val$name;
   }

   @Override
   public String getName() {
      return this.val$name;
   }

   @Override
   public void enqueue(Object var1) {
      this.val$p_213140_1_.accept(var1);
   }

   Г9$西(String var1, Consumer var2) {
      this.val$name = var1;
      this.val$p_213140_1_ = var2;
      super();
   }
}
