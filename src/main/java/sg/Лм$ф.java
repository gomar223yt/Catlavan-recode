package sg;

import java.util.function.IntFunction;

public final class Лм$ф implements IntFunction {
   йщ state;
   йщ adjacentState;
   弟l side;

   @Override
   public int hashCode() {
      int var1 = this.state.hashCode();
      var1 = 31 * var1 + this.adjacentState.hashCode();
      return 31 * var1 + this.side.hashCode();
   }

   public Лм$ф(йщ var1, йщ var2, 弟l var3) {
      this.state = var1;
      this.adjacentState = var2;
      this.side = var3;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Лм$ф)) {
         return false;
      } else {
         Лм$ф var2 = (Лм$ф)var1;
         return this.state == var2.state && this.adjacentState == var2.adjacentState && this.side == var2.side;
      }
   }
}
