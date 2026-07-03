package sg;

import java.util.function.Function;

public interface и2 extends Function {
   boolean isZRelative();

   boolean isXRelative();

   衣х getRotation(Эп var1);

   Ды getPosition(Эп var1);

   default цМ getBlockPos(Эп var1) {
      return new цМ(this.getPosition(var1));
   }

   boolean isYRelative();
}
