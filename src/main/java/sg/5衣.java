package sg;

import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import sg.5衣.西;

public class 5衣 implements 衣衣 {
   int bits;
   цч registry;
   Function deserializer;
   щЮ palette;
   Function serializer;
   щЮ registryPalette;
   Object defaultState;
   Се storage;
   ReentrantLock lock;
   衣衣 dummyPaletteResize = (var0, var1x) -> 0;

   private void setBits(int var1) {
      if (var1 != this.bits) {
         this.bits = var1;
         if (this.bits <= 4) {
            this.bits = 4;
            this.palette = new НН(this.registry, this.bits, this, this.deserializer);
         } else if (this.bits < 9) {
            this.palette = new ЭЙ(this.registry, this.bits, this, this.deserializer, this.serializer);
         } else {
            this.palette = this.registryPalette;
            this.bits = УХ.log2DeBruijn(this.registry.size());
         }

         this.palette.idFor(this.defaultState);
         this.storage = new Се(this.bits, 4096);
      }
   }

   public void write(6д var1) {
      this.lock();
      var1.writeByte(this.bits);
      this.palette.write(var1);
      var1.writeLongArray(this.storage.getBackingLongArray());
      this.unlock();
   }

   public void unlock() {
      this.lock.unlock();
   }

   public _衣/* $VF was: 5衣*/(щЮ var1, цч var2, Function var3, Function var4, Object var5) {
      this.lock = new ReentrantLock();
      this.registryPalette = var1;
      this.registry = var2;
      this.deserializer = var3;
      this.serializer = var4;
      this.defaultState = var5;
      this.setBits(4);
   }

   public Object get(int var1, int var2, int var3) {
      return this.get(getIndex(var1, var2, var3));
   }

   protected Object doSwap(int var1, Object var2) {
      int var3 = this.palette.idFor(var2);
      int var4 = this.storage.swapAt(var1, var3);
      Object var5 = this.palette.get(var4);
      return var5 == null ? this.defaultState : var5;
   }

   public Object lockedSwap(int var1, int var2, int var3, Object var4) {
      this.lock();
      Object var5 = this.doSwap(getIndex(var1, var2, var3), var4);
      this.unlock();
      return var5;
   }

   public Object swap(int var1, int var2, int var3, Object var4) {
      return this.doSwap(getIndex(var1, var2, var3), var4);
   }

   protected Object get(int var1) {
      Object var2 = this.palette.get(this.storage.getAt(var1));
      return var2 == null ? this.defaultState : var2;
   }

   public void read(6д var1) {
      this.lock();
      byte var2 = var1.readByte();
      if (this.bits != var2) {
         this.setBits(var2);
      }

      this.palette.read(var1);
      var1.readLongArray(this.storage.getBackingLongArray());
      this.unlock();
   }

   public int getSerializedSize() {
      return 1 + this.palette.getSerializedSize() + 6д.getVarIntSize(this.storage.size()) + this.storage.getBackingLongArray().length * 8;
   }

   @Override
   public int onResize(int var1, Object var2) {
      this.lock();
      Се var3 = this.storage;
      щЮ var4 = this.palette;
      this.setBits(var1);

      for (int var5 = 0; var5 < var3.size(); var5++) {
         Object var6 = var4.get(var3.getAt(var5));
         if (var6 != null) {
            this.set(var5, var6);
         }
      }

      int var7 = this.palette.idFor(var2);
      this.unlock();
      return var7;
   }

   public void readChunkPalette(Мк var1, long[] var2) {
      this.lock();
      int var3 = Math.max(4, УХ.log2DeBruijn(var1.size()));
      if (var3 != this.bits) {
         this.setBits(var3);
      }

      this.palette.read(var1);
      int var4 = var2.length * 64 / 4096;
      if (this.palette == this.registryPalette) {
         ЭЙ var5 = new ЭЙ(this.registry, var3, this.dummyPaletteResize, this.deserializer, this.serializer);
         var5.read(var1);
         Се var6 = new Се(var3, 4096, var2);

         for (int var7 = 0; var7 < 4096; var7++) {
            this.storage.setAt(var7, this.registryPalette.idFor(var5.get(var6.getAt(var7))));
         }
      } else if (var4 == this.bits) {
         System.arraycopy(var2, 0, this.storage.getBackingLongArray(), 0, var2.length);
      } else {
         Се var8 = new Се(var4, 4096, var2);

         for (int var9 = 0; var9 < 4096; var9++) {
            this.storage.setAt(var9, var8.getAt(var9));
         }
      }

      this.unlock();
   }

   public void writeChunkPalette(ЛЛ var1, String var2, String var3) {
      this.lock();
      ЭЙ var4 = new ЭЙ(this.registry, this.bits, this.dummyPaletteResize, this.deserializer, this.serializer);
      Object var5 = this.defaultState;
      int var6 = var4.idFor(this.defaultState);
      int[] var7 = new int[4096];

      for (int var8 = 0; var8 < 4096; var8++) {
         Object var9 = this.get(var8);
         if (var9 != var5) {
            var5 = var9;
            var6 = var4.idFor(var9);
         }

         var7[var8] = var6;
      }

      Мк var12 = new Мк();
      var4.writePaletteToList(var12);
      var1.put(var2, var12);
      int var13 = Math.max(4, УХ.log2DeBruijn(var12.size()));
      Се var10 = new Се(var13, 4096);

      for (int var11 = 0; var11 < var7.length; var11++) {
         var10.setAt(var11, var7[var11]);
      }

      var1.putLongArray(var3, var10.getBackingLongArray());
      this.unlock();
   }

   protected void set(int var1, Object var2) {
      int var3 = this.palette.idFor(var2);
      this.storage.setAt(var1, var3);
   }

   public void count(西 var1) {
      Int2IntOpenHashMap var2 = new Int2IntOpenHashMap();
      this.storage.getAll(var1x -> var2.put(var1x, var2.get(var1x) + 1));
      var2.int2IntEntrySet().forEach(var2x -> var1.accept(this.palette.get(var2x.getIntKey()), var2x.getIntValue()));
   }

   public boolean func_235963_a_(Predicate var1) {
      return this.palette.func_230341_a_(var1);
   }

   public void lock() {
      if (this.lock.isLocked() && !this.lock.isHeldByCurrentThread()) {
         String var1 = Thread.getAllStackTraces()
            .keySet()
            .stream()
            .filter(Objects::nonNull)
            .map(var0 -> var0.getName() + ": \n\tat " + Arrays.stream(var0.getStackTrace()).map(Object::toString).collect(Collectors.joining("\n\tat ")))
            .collect(Collectors.joining("\n"));
         НЙ var2 = new НЙ("Writing into PalettedContainer from multiple threads", new IllegalStateException());
         西Ъ var3 = var2.makeCategory("Thread dumps");
         var3.addDetail("Thread dumps", var1);
         throw new 衣诶(var2);
      } else {
         this.lock.lock();
      }
   }

   private static int getIndex(int var0, int var1, int var2) {
      return var1 << 8 | var2 << 4 | var0;
   }
}
