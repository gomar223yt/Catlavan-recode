package sg;

import java.util.function.BiPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public interface ю3 {
   default Stream func_241457_a_(ЪЮ var1, эл var2, BiPredicate var3) {
      return StreamSupport.stream(new Щ0(this, var1, var2, var3), false);
   }

   default boolean checkNoEntityCollision(ЪЮ var1, 9Ы var2) {
      return true;
   }

   default Stream getCollisionShapes(ЪЮ var1, эл var2) {
      return StreamSupport.stream(new Щ0(this, var1, var2), false);
   }

   default boolean placedBlockCollides(йщ var1, цМ var2, 弟н var3) {
      9Ы var4 = var1.getCollisionShape(this, var2, var3);
      return var4.isEmpty() || this.checkNoEntityCollision((ЪЮ)null, var4.withOffset((double)var2.getX(), (double)var2.getY(), (double)var2.getZ()));
   }

   default boolean hasNoCollisions(ЪЮ var1) {
      return this.hasNoCollisions(var1, var1.getBoundingBox(), var0 -> true);
   }

   default Stream func_234867_d_(ЪЮ var1, эл var2, Predicate var3) {
      return Stream.concat(this.getCollisionShapes(var1, var2), this.func_230318_c_(var1, var2, var3));
   }

   пг getWorldBorder();

   O0 getBlockReader(int var1, int var2);

   Stream func_230318_c_(ЪЮ var1, эл var2, Predicate var3);

   default boolean checkNoEntityCollision(ЪЮ var1) {
      return this.checkNoEntityCollision(var1, OЯ.create(var1.getBoundingBox()));
   }

   default boolean func_242405_a(ЪЮ var1, эл var2, BiPredicate var3) {
      return this.func_241457_a_(var1, var2, var3).allMatch(9Ы::isEmpty);
   }

   default boolean hasNoCollisions(ЪЮ var1, эл var2) {
      return this.hasNoCollisions(var1, var2, var0 -> true);
   }

   default boolean hasNoCollisions(эл var1) {
      return this.hasNoCollisions((ЪЮ)null, var1, var0 -> true);
   }

   default boolean hasNoCollisions(ЪЮ var1, эл var2, Predicate var3) {
      return this.func_234867_d_(var1, var2, var3).allMatch(9Ы::isEmpty);
   }
}
