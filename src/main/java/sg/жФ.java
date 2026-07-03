package sg;

import java.util.function.Consumer;

public class жФ implements Consumer {
   Ды startVec;
   Ды endVec;
   Тк blockMode;
   Л fluidMode;
   弟н context;

   public жФ(Ды var1, Ды var2, Тк var3, Л var4, ЪЮ var5) {
      this.startVec = var1;
      this.endVec = var2;
      this.blockMode = var3;
      this.fluidMode = var4;
      this.context = 弟н.forEntity(var5);
   }

   public 9Ы getBlockShape(йщ var1, O0 var2, цМ var3) {
      return this.blockMode.get(var1, var2, var3, this.context);
   }

   public Ды getEndVec() {
      return this.endVec;
   }

   public 9Ы getFluidShape(Сй var1, O0 var2, цМ var3) {
      return this.fluidMode.test(var1) ? var1.getShape(var2, var3) : OЯ.empty();
   }

   public Ды getStartVec() {
      return this.startVec;
   }
}
