package sg;

import com.mojang.datafixers.util.Pair;
import java.util.List;

class Не extends ТГ implements иЦ {
   Не(List var1, int var2, int var3, int var4, boolean var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public Pair getSpriteSize(int var1, int var2) {
      return Pair.of(var1, var2);
   }
}
