package sg;

import catlavan.util.ArrayBiConsumer;
import catlavan.util.ShortRgbColor;
import java.util.function.Predicate;

public class кН implements ют$西 {
   int yBase;
   short blockRefCount;
   short blockTickRefCount;
   short fluidRefCount;
   static щЮ REGISTRY_PALETTE;
   5衣 data;
   ThreadLocal THREAD_CHUNK_DATA_OF;

   public кН(int var1) {
      this(var1, (short)0, (short)0, (short)0);
   }

   public int getYLocation() {
      return this.yBase;
   }

   public кН(int var1, short var2, short var3, short var4) {
      this.yBase = var1;
      this.blockRefCount = var2;
      this.blockTickRefCount = var3;
      this.fluidRefCount = var4;
      this.data = new 5衣(REGISTRY_PALETTE, Лм.BLOCK_STATE_IDS, ЦР::readBlockState, ЦР::writeBlockState, Рщ.AIR.getDefaultState());
   }

   public Сй getFluidState(int var1, int var2, int var3) {
      return ((йщ)this.data.get(var1, var2, var3)).getFluidState();
   }

   public йщ setBlockState(int var1, int var2, int var3, йщ var4) {
      return this.setBlockState(var1, var2, var3, var4, true);
   }

   public boolean needsRandomTick() {
      return this.blockTickRefCount > 0;
   }

   public void recalculateRefCounts() {
      ArrayBiConsumer var1 = (ArrayBiConsumer)THREAD_CHUNK_DATA_OF.get();
      if (var1 != null) {
         ShortRgbColor[] var2 = var1.getEntries();
         if (var2 != null) {
            int var3 = this.yBase >> 4;
            if (var3 >= 0 && var3 < var2.length) {
               ShortRgbColor var4 = var2[var3];
               if (var4 != null) {
                  this.blockRefCount = var4.getRed();
                  this.blockTickRefCount = var4.getGreen();
                  this.fluidRefCount = var4.method6089();
                  var2[var3] = null;
                  return;
               }
            }
         }
      }

      this.blockRefCount = 0;
      this.blockTickRefCount = 0;
      this.fluidRefCount = 0;
      this.data.count((var1x, var2x) -> {
         Сй var3x = var1x.getFluidState();
         if (!var1x.isAir()) {
            this.blockRefCount = (short)(this.blockRefCount + var2x);
            if (var1x.ticksRandomly()) {
               this.blockTickRefCount = (short)(this.blockTickRefCount + var2x);
            }
         }

         if (!var3x.isEmpty()) {
            this.blockRefCount = (short)(this.blockRefCount + var2x);
            if (var3x.ticksRandomly()) {
               this.fluidRefCount = (short)(this.fluidRefCount + var2x);
            }
         }
      });
   }

   public void write(6д var1) {
      var1.writeShort(this.blockRefCount);
      this.data.write(var1);
   }

   public short getBlockRefCount() {
      return this.blockRefCount;
   }

   public short getFluidRefCount() {
      return this.fluidRefCount;
   }

   public int getSize() {
      return 2 + this.data.getSerializedSize();
   }

   public boolean needsRandomTickAny() {
      return this.needsRandomTick() || this.needsRandomTickFluid();
   }

   public йщ getBlockState(int var1, int var2, int var3) {
      return (йщ)this.data.get(var1, var2, var3);
   }

   public boolean isValidPOIState(Predicate var1) {
      return this.data.func_235963_a_(var1);
   }

   public static void хО() {
      REGISTRY_PALETTE = new еЕ(Лм.BLOCK_STATE_IDS, Рщ.AIR.getDefaultState());
      THREAD_CHUNK_DATA_OF = new ThreadLocal();
   }

   public boolean needsRandomTickFluid() {
      return this.fluidRefCount > 0;
   }

   public void read(6д var1) {
      this.blockRefCount = var1.readShort();
      this.data.read(var1);
   }

   public static boolean isEmpty(кН var0) {
      return var0 == Пх.EMPTY_SECTION || var0.isEmpty();
   }

   public 5衣 getData() {
      return this.data;
   }

   public йщ setBlockState(int var1, int var2, int var3, йщ var4, boolean var5) {
      йщ var6;
      if (var5) {
         var6 = (йщ)this.data.lockedSwap(var1, var2, var3, var4);
      } else {
         var6 = (йщ)this.data.swap(var1, var2, var3, var4);
      }

      Сй var7 = var6.getFluidState();
      Сй var8 = var4.getFluidState();
      if (!var6.isAir()) {
         this.blockRefCount--;
         if (var6.ticksRandomly()) {
            this.blockTickRefCount--;
         }
      }

      if (!var7.isEmpty()) {
         this.fluidRefCount--;
      }

      if (!var4.isAir()) {
         this.blockRefCount++;
         if (var4.ticksRandomly()) {
            this.blockTickRefCount++;
         }
      }

      if (!var8.isEmpty()) {
         this.fluidRefCount++;
      }

      return var6;
   }

   public short getTickRefCount() {
      return this.blockTickRefCount;
   }

   public void unlock() {
      this.data.unlock();
   }

   public void lock() {
      this.data.lock();
   }

   public boolean isEmpty() {
      return this.blockRefCount == 0;
   }
}
