package sg;

import com.google.common.collect.ImmutableSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;

public class хУ extends Щы implements Supplier {
   @Override
   protected void update(Oм var1, ск var2) {
      update(var2);
   }

   @Override
   public Set getUsedMemories() {
      return ImmutableSet.of(кы.MOBS);
   }

   public хУ() {
      this(200);
   }

   public static void update(ск var0) {
      Optional var1 = var0.getBrain().getMemory(кы.MOBS);
      if (var1.isPresent()) {
         boolean var2 = ((List)var1.get()).stream().anyMatch(var0x -> var0x.getType().equals(1Х.IRON_GOLEM));
         if (var2) {
            reset(var0);
         }
      }
   }

   public static void reset(ск var0) {
      var0.getBrain().replaceMemory(кы.GOLEM_DETECTED_RECENTLY, true, 600L);
   }

   public хУ(int var1) {
      super(var1);
   }
}
