package sg;

import com.google.common.collect.Lists;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public abstract class 衣д implements Runnable {
   сЮ bounds;
   List components = Lists.newArrayList();
   int chunkPosX;
   int references;
   Гь structure;
   int chunkPosZ;
   Ъ9 rand;
   衣д DUMMY;

   public 衣д(Гь var1, int var2, int var3, сЮ var4, int var5, long var6) {
      this.structure = var1;
      this.chunkPosX = var2;
      this.chunkPosZ = var3;
      this.references = var5;
      this.rand = new Ъ9();
      this.rand.setLargeFeatureSeed(var6, var2, var3);
      this.bounds = var4;
   }

   public сЮ getBoundingBox() {
      return this.bounds;
   }

   public boolean isValid() {
      return !this.components.isEmpty();
   }

   public цМ getPos() {
      return new цМ(this.chunkPosX << 4, 0, this.chunkPosZ << 4);
   }

   public static void Н弟У() {
      DUMMY = new 衣д$西(Гь.field_236367_c_, 0, 0, сЮ.getNewBoundingBox(), 0, 0L);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public ЛЛ write(int var1, int var2) {
      ЛЛ var3 = new ЛЛ();
      if (!this.isValid()) {
         var3.putString("id", "INVALID");
         return var3;
      } else {
         var3.putString("id", 2У.STRUCTURE_FEATURE.getKey(this.getStructure()).toString());
         var3.putInt("ChunkX", var1);
         var3.putInt("ChunkZ", var2);
         var3.putInt("references", this.references);
         var3.put("BB", this.bounds.toNBTTagIntArray());
         Мк var4 = new Мк();
         List var5 = this.components;
         synchronized (this.components){} // $VF: monitorenter 

         for (ыц var7 : this.components) {
            var4.add(var7.write());
         }

         // $VF: monitorexit
         var3.put("Children", var4);
         return var3;
      }
   }

   public List getComponents() {
      return this.components;
   }

   public int getChunkPosZ() {
      return this.chunkPosZ;
   }

   public Гь getStructure() {
      return this.structure;
   }

   public int getRefCount() {
      return this.references;
   }

   public void incrementRefCount() {
      this.references++;
   }

   protected void func_214628_a(int var1, Random var2, int var3) {
      int var4 = var1 - var3;
      int var5 = this.bounds.getYSize() + 1;
      if (var5 < var4) {
         var5 += var2.nextInt(var4 - var5);
      }

      int var6 = var5 - this.bounds.maxY;
      this.bounds.offset(0, var6, 0);

      for (ыц var8 : this.components) {
         var8.offset(0, var6, 0);
      }
   }

   public int getChunkPosX() {
      return this.chunkPosX;
   }

   public abstract void func_230364_a_(п1 var1, Га var2, ЗД var3, int var4, int var5, 1У var6, МЖ var7);

   protected void func_214626_a(Random var1, int var2, int var3) {
      int var4 = var3 - var2 + 1 - this.bounds.getYSize();
      int var5;
      if (var4 > 1) {
         var5 = var2 + var1.nextInt(var4);
      } else {
         var5 = var2;
      }

      int var6 = var5 - this.bounds.minY;
      this.bounds.offset(0, var6, 0);

      for (ыц var8 : this.components) {
         var8.offset(0, var6, 0);
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void func_230366_a_(Яу var1, 0Т var2, Га var3, Random var4, сЮ var5, ъС var6) {
      List var7 = this.components;
      synchronized (this.components){} // $VF: monitorenter 
      if (!this.components.isEmpty()) {
         сЮ var8 = ((ыц)this.components.get(0)).boundingBox;
         3й var9 = var8.func_215126_f();
         цМ var10 = new цМ(var9.getX(), var8.minY, var9.getZ());
         Iterator var11 = this.components.iterator();

         while (var11.hasNext()) {
            ыц var12 = (ыц)var11.next();
            if (var12.getBoundingBox().intersectsWith(var5) && !var12.func_230383_a_(var1, var2, var3, var4, var5, var6, var10)) {
               var11.remove();
            }
         }

         this.recalculateStructureSize();
      }

      // $VF: monitorexit
   }

   protected int getMaxRefCount() {
      return 1;
   }

   public boolean isRefCountBelowMax() {
      return this.references < this.getMaxRefCount();
   }

   protected void recalculateStructureSize() {
      this.bounds = сЮ.getNewBoundingBox();

      for (ыц var2 : this.components) {
         this.bounds.expandTo(var2.getBoundingBox());
      }
   }
}
