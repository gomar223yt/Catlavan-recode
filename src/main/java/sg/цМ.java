package sg;

import com.mojang.serialization.Codec;
import java.util.Optional;
import java.util.Random;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.цМ.ы;
import sg.цМ.西;

public class цМ extends 3й implements Comparable {
   static int INVERSE_START_BITS_X = 38;
   static int NUM_X_BITS = 26;
   Codec CODEC;
   Logger LOGGER;
   цМ ZERO;
   static int NUM_Z_BITS = 26;
   static int NUM_Y_BITS = 12;
   static long X_MASK = 67108863L;
   static long Y_MASK = 4095L;
   static long Z_MASK = 67108863L;
   static int INVERSE_START_BITS_Z = 12;

   public static int unpackX(long var0) {
      return (int)(var0 << 64 - INVERSE_START_BITS_X - NUM_X_BITS >> 64 - NUM_X_BITS);
   }

   public static Iterable func_243514_a(цМ var0, int var1, 弟l var2, 弟l var3) {
      Validate.validState(var2.getAxis() != var3.getAxis(), "The two directions cannot be on the same axis", new Object[0]);
      return () -> new sg.цМ.ф(var2, var3, var0, var1);
   }

   public long toLong() {
      return pack(this.getX(), this.getY(), this.getZ());
   }

   public static void б衣() {
      CODEC = Codec.INT_STREAM
         .comapFlatMap(
            var0 -> 诶У.validateIntStreamSize(var0, 3).map(var0x -> new цМ(var0x[0], var0x[1], var0x[2])),
            var0 -> IntStream.of(var0.getX(), var0.getY(), var0.getZ())
         )
         .stable();
      LOGGER = LogManager.getLogger();
      ZERO = new цМ(0, 0, 0);
      NUM_X_BITS = 1 + УХ.log2(УХ.smallestEncompassingPowerOfTwo(30000000));
      NUM_Z_BITS = NUM_X_BITS;
      NUM_Y_BITS = 64 - NUM_X_BITS - NUM_Z_BITS;
      X_MASK = (1L << NUM_X_BITS) - 1L;
      Y_MASK = (1L << NUM_Y_BITS) - 1L;
      Z_MASK = (1L << NUM_Z_BITS) - 1L;
      INVERSE_START_BITS_Z = NUM_Y_BITS;
      INVERSE_START_BITS_X = NUM_Y_BITS + NUM_Z_BITS;
   }

   public static Stream getAllInBox(эл var0) {
      return getAllInBox(УХ.floor(var0.minX), УХ.floor(var0.minY), УХ.floor(var0.minZ), УХ.floor(var0.maxX), УХ.floor(var0.maxY), УХ.floor(var0.maxZ));
   }

   public static long offset(long var0, int var2, int var3, int var4) {
      return pack(unpackX(var0) + var2, unpackY(var0) + var3, unpackZ(var0) + var4);
   }

   public static int unpackY(long var0) {
      return (int)(var0 << 64 - NUM_Y_BITS >> 64 - NUM_Y_BITS);
   }

   public static Optional getClosestMatchingPosition(цМ var0, int var1, int var2, Predicate var3) {
      return getProximitySortedBoxPositions(var0, var1, var2, var1).filter(var3).findFirst();
   }

   public цМ offset(弟l var1) {
      return new цМ(this.getX() + var1.getXOffset(), this.getY() + var1.getYOffset(), this.getZ() + var1.getZOffset());
   }

   public цМ add(double var1, double var3, double var5) {
      return var1 == 0.0 && var3 == 0.0 && var5 == 0.0 ? this : new цМ((double)this.getX() + var1, (double)this.getY() + var3, (double)this.getZ() + var5);
   }

   public цМ north(int var1) {
      return this.offset(弟l.NORTH, var1);
   }

   public цМ east() {
      return this.offset(弟l.EAST);
   }

   public static long pack(int var0, int var1, int var2) {
      long var3 = 0L;
      var3 |= ((long)var0 & X_MASK) << INVERSE_START_BITS_X;
      var3 |= ((long)var1 & Y_MASK) << 0;
      return var3 | ((long)var2 & Z_MASK) << INVERSE_START_BITS_Z;
   }

   public static Stream getProximitySortedBoxPositions(цМ var0, int var1, int var2, int var3) {
      return StreamSupport.stream(getProximitySortedBoxPositionsIterator(var0, var1, var2, var3).spliterator(), false);
   }

   public static Iterable getRandomPositions(Random var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      int var8 = var5 - var2 + 1;
      int var9 = var6 - var3 + 1;
      int var10 = var7 - var4 + 1;
      return () -> new ы(var1, var2, var0, var8, var3, var9, var4, var10);
   }

   public static Stream getAllInBox(цМ var0, цМ var1) {
      return StreamSupport.stream(getAllInBoxMutable(var0, var1).spliterator(), false);
   }

   public static Iterable getAllInBoxMutable(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = var3 - var0 + 1;
      int var7 = var4 - var1 + 1;
      int var8 = var5 - var2 + 1;
      int var9 = var6 * var7 * var8;
      return () -> new цМ$ж(var9, var6, var7, var0, var1, var2);
   }

   public цМ toImmutable() {
      return this;
   }

   public цМ west(int var1) {
      return this.offset(弟l.WEST, var1);
   }

   public цМ(3й var1) {
      this(var1.getX(), var1.getY(), var1.getZ());
   }

   public цМ up(int var1) {
      return this.offset(弟l.UP, var1);
   }

   public цМ(double var1, double var3, double var5) {
      super(var1, var3, var5);
   }

   public static Iterable getAllInBoxMutable(цМ var0, цМ var1) {
      return getAllInBoxMutable(
         Math.min(var0.getX(), var1.getX()),
         Math.min(var0.getY(), var1.getY()),
         Math.min(var0.getZ(), var1.getZ()),
         Math.max(var0.getX(), var1.getX()),
         Math.max(var0.getY(), var1.getY()),
         Math.max(var0.getZ(), var1.getZ())
      );
   }

   public цМ down(int var1) {
      return this.offset(弟l.DOWN, var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public цМ rotate(Х9 var1) {
      switch (sg.цМ.И.$SwitchMap$net$minecraft$util$Rotation[var1.ordinal()]) {
         case 1:
         default:
            return this;
         case 2:
            return new цМ(-this.getZ(), this.getY(), this.getX());
         case 3:
            return new цМ(-this.getX(), this.getY(), -this.getZ());
         case 4:
            return new цМ(this.getZ(), this.getY(), -this.getX());
      }
   }

   public static Iterable getProximitySortedBoxPositionsIterator(цМ var0, int var1, int var2, int var3) {
      int var4 = var1 + var2 + var3;
      int var5 = var0.getX();
      int var6 = var0.getY();
      int var7 = var0.getZ();
      return () -> new 西(var7, var4, var1, var2, var3, var5, var6);
   }

   public цМ down() {
      return this.offset(弟l.DOWN);
   }

   public static Stream getAllInBox(int var0, int var1, int var2, int var3, int var4, int var5) {
      return StreamSupport.stream(getAllInBoxMutable(var0, var1, var2, var3, var4, var5).spliterator(), false);
   }

   public цМ add(3й var1) {
      return this.add(var1.getX(), var1.getY(), var1.getZ());
   }

   public цМ up() {
      return this.offset(弟l.UP);
   }

   public цМ south() {
      return this.offset(弟l.SOUTH);
   }

   public цМ crossProduct(3й var1) {
      return new цМ(
         this.getY() * var1.getZ() - this.getZ() * var1.getY(),
         this.getZ() * var1.getX() - this.getX() * var1.getZ(),
         this.getX() * var1.getY() - this.getY() * var1.getX()
      );
   }

   public цМ add(int var1, int var2, int var3) {
      return var1 == 0 && var2 == 0 && var3 == 0 ? this : new цМ(this.getX() + var1, this.getY() + var2, this.getZ() + var3);
   }

   public static long offset(long var0, 弟l var2) {
      return offset(var0, var2.getXOffset(), var2.getYOffset(), var2.getZOffset());
   }

   public цМ west() {
      return this.offset(弟l.WEST);
   }

   public static Stream getAllInBox(сЮ var0) {
      return getAllInBox(
         Math.min(var0.minX, var0.maxX),
         Math.min(var0.minY, var0.maxY),
         Math.min(var0.minZ, var0.maxZ),
         Math.max(var0.minX, var0.maxX),
         Math.max(var0.minY, var0.maxY),
         Math.max(var0.minZ, var0.maxZ)
      );
   }

   public цМ$Л toMutable() {
      return new цМ$Л(this.getX(), this.getY(), this.getZ());
   }

   public static int unpackZ(long var0) {
      return (int)(var0 << 64 - INVERSE_START_BITS_Z - NUM_Z_BITS >> 64 - NUM_Z_BITS);
   }

   public цМ north() {
      return this.offset(弟l.NORTH);
   }

   public цМ offset(弟l var1, int var2) {
      return var2 == 0 ? this : new цМ(this.getX() + var1.getXOffset() * var2, this.getY() + var1.getYOffset() * var2, this.getZ() + var1.getZOffset() * var2);
   }

   public static цМ fromLong(long var0) {
      return new цМ(unpackX(var0), unpackY(var0), unpackZ(var0));
   }

   public цМ(зВ var1) {
      this(var1.getX(), var1.getY(), var1.getZ());
   }

   public цМ(int var1, int var2, int var3) {
      super(var1, var2, var3);
   }

   public цМ(Ды var1) {
      this(var1.x, var1.y, var1.z);
   }

   public цМ south(int var1) {
      return this.offset(弟l.SOUTH, var1);
   }

   public цМ func_241872_a(弟l$ы var1, int var2) {
      if (var2 == 0) {
         return this;
      } else {
         int var3 = var1 == 弟l$ы.X ? var2 : 0;
         int var4 = var1 == 弟l$ы.Y ? var2 : 0;
         int var5 = var1 == 弟l$ы.Z ? var2 : 0;
         return new цМ(this.getX() + var3, this.getY() + var4, this.getZ() + var5);
      }
   }

   public цМ subtract(3й var1) {
      return this.add(-var1.getX(), -var1.getY(), -var1.getZ());
   }

   public static long atSectionBottomY(long var0) {
      return var0 & -16L;
   }

   public цМ east(int var1) {
      return this.offset(弟l.EAST, var1);
   }
}
