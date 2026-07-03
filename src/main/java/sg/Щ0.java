package sg;

import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators.AbstractSpliterator;
import java.util.function.BiPredicate;
import java.util.function.Consumer;

public class Щ0 extends AbstractSpliterator implements Spliterator {
   и衣 cubeCoordinateIterator;
   цМ$Л mutablePos;
   BiPredicate statePositionPredicate;
   ю3 reader;
   弟н context;
   эл aabb;
   9Ы shape;
   ЪЮ entity;
   boolean field_234875_h_;

   public Щ0(ю3 var1, ЪЮ var2, эл var3) {
      this(var1, var2, var3, (var0, var1x) -> true);
   }

   private static boolean func_241460_a_(9Ы var0, эл var1) {
      return OЯ.compare(var0, OЯ.create(var1.grow(1.0E-7)), 弟3.AND);
   }

   boolean func_234878_a_(Consumer var1) {
      while (this.cubeCoordinateIterator.hasNext()) {
         int var2 = this.cubeCoordinateIterator.getX();
         int var3 = this.cubeCoordinateIterator.getY();
         int var4 = this.cubeCoordinateIterator.getZ();
         int var5 = this.cubeCoordinateIterator.numBoundariesTouched();
         if (var5 != 3) {
            O0 var6 = this.func_234876_a_(var2, var4);
            if (var6 != null) {
               this.mutablePos.setPos(var2, var3, var4);
               йщ var7 = var6.getBlockState(this.mutablePos);
               if (this.statePositionPredicate.test(var7, this.mutablePos)
                  && (var5 != 1 || var7.isCollisionShapeLargerThanFullBlock())
                  && (var5 != 2 || var7.isIn(Рщ.MOVING_PISTON))) {
                  9Ы var8 = var7.getCollisionShape(this.reader, this.mutablePos, this.context);
                  if (var8 == OЯ.fullCube()) {
                     if (this.aabb.intersects((double)var2, (double)var3, (double)var4, (double)var2 + 1.0, (double)var3 + 1.0, (double)var4 + 1.0)) {
                        var1.accept(var8.withOffset((double)var2, (double)var3, (double)var4));
                        return true;
                     }
                  } else {
                     9Ы var9 = var8.withOffset((double)var2, (double)var3, (double)var4);
                     if (OЯ.compare(var9, this.shape, 弟3.AND)) {
                        var1.accept(var9);
                        return true;
                     }
                  }
               }
            }
         }
      }

      return false;
   }

   public static boolean func_234877_a_(пг var0, эл var1) {
      double var2 = (double)УХ.floor(var0.minX());
      double var4 = (double)УХ.floor(var0.minZ());
      double var6 = (double)УХ.ceil(var0.maxX());
      double var8 = (double)УХ.ceil(var0.maxZ());
      return var1.minX > var2
         && var1.minX < var6
         && var1.minZ > var4
         && var1.minZ < var8
         && var1.maxX > var2
         && var1.maxX < var6
         && var1.maxZ > var4
         && var1.maxZ < var8;
   }

   private static boolean func_241461_b_(9Ы var0, эл var1) {
      return OЯ.compare(var0, OЯ.create(var1.shrink(1.0E-7)), 弟3.AND);
   }

   boolean func_234879_b_(Consumer var1) {
      Objects.requireNonNull(this.entity);
      this.field_234875_h_ = false;
      пг var2 = this.reader.getWorldBorder();
      эл var3 = this.entity.getBoundingBox();
      if (!func_234877_a_(var2, var3)) {
         9Ы var4 = var2.getShape();
         if (!func_241461_b_(var4, var3) && func_241460_a_(var4, var3)) {
            var1.accept(var4);
            return true;
         }
      }

      return false;
   }

   public Щ0(ю3 var1, ЪЮ var2, эл var3, BiPredicate var4) {
      super(Long.MAX_VALUE, 1280);
      this.context = var2 == null ? 弟н.dummy() : 弟н.forEntity(var2);
      this.mutablePos = new цМ$Л();
      this.shape = OЯ.create(var3);
      this.reader = var1;
      this.field_234875_h_ = var2 != null;
      this.entity = var2;
      this.aabb = var3;
      this.statePositionPredicate = var4;
      int var5 = УХ.floor(var3.minX - 1.0E-7) - 1;
      int var6 = УХ.floor(var3.maxX + 1.0E-7) + 1;
      int var7 = УХ.floor(var3.minY - 1.0E-7) - 1;
      int var8 = УХ.floor(var3.maxY + 1.0E-7) + 1;
      int var9 = УХ.floor(var3.minZ - 1.0E-7) - 1;
      int var10 = УХ.floor(var3.maxZ + 1.0E-7) + 1;
      this.cubeCoordinateIterator = new и衣(var5, var7, var9, var6, var8, var10);
   }

   @Override
   public boolean tryAdvance(Consumer var1) {
      return this.field_234875_h_ && this.func_234879_b_(var1) || this.func_234878_a_(var1);
   }

   private O0 func_234876_a_(int var1, int var2) {
      int var3 = var1 >> 4;
      int var4 = var2 >> 4;
      return this.reader.getBlockReader(var3, var4);
   }
}
