package sg;

import com.google.common.collect.ImmutableMap;
import java.util.Optional;
import java.util.function.Function;

public class ЩИ extends Юо implements Function {
   int maxXZ;
   int maxY;
   float speed;

   private void func_220594_a(Гл var1, Гд var2) {
      Optional var3 = Optional.ofNullable(е7.findRandomTargetBlockTowards(var1, this.maxXZ, this.maxY, Ды.copyCenteredHorizontally(var2.getCenter())));
      var1.getBrain().setMemory(кы.WALK_TARGET, var3.map(var1x -> new lИ(var1x, this.speed, 0)));
   }

   public ЩИ(float var1) {
      this(var1, 10, 7);
   }

   public ЩИ(float var1, int var2, int var3) {
      super(ImmutableMap.of(кы.WALK_TARGET, ро.VALUE_ABSENT));
      this.speed = var1;
      this.maxXZ = var2;
      this.maxY = var3;
   }

   protected void startExecuting(Oм var1, Гл var2, long var3) {
      цМ var5 = var2.getPosition();
      if (var1.isVillage(var5)) {
         this.func_220593_a(var2);
      } else {
         Гд var6 = Гд.from(var5);
         Гд var7 = Ьи.getClosestVillageSection(var1, var6, 2);
         if (var7 != var6) {
            this.func_220594_a(var2, var7);
         } else {
            this.func_220593_a(var2);
         }
      }
   }

   private void func_220593_a(Гл var1) {
      Optional var2 = Optional.ofNullable(е7.getLandPos(var1, this.maxXZ, this.maxY));
      var1.getBrain().setMemory(кы.WALK_TARGET, var2.map(var1x -> new lИ(var1x, this.speed, 0)));
   }
}
