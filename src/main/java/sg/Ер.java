package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;

public final class Ер implements AutoCloseable {
   Long2ObjectLinkedOpenHashMap cache = new Long2ObjectLinkedOpenHashMap();
   File folder;
   boolean field_235986_c_;

   Ер(File var1, boolean var2) {
      this.folder = var1;
      this.field_235986_c_ = var2;
   }

   public void func_235987_a_() {
      ObjectIterator var1 = this.cache.values().iterator();

      while (var1.hasNext()) {
         еО var2 = (еО)var1.next();
         var2.func_235985_a_();
      }
   }

   protected void writeChunk(ъС var1, ЛЛ var2) {
      еО var3 = this.loadFile(var1);
      DataOutputStream var4 = var3.func_222661_c(var1);
      В1.write(var2, var4);
      if (var4 != null) {
         var4.close();
      }
   }

   @Override
   public void close() {
      衣Щ var1 = new 衣Щ();
      ObjectIterator var2 = this.cache.values().iterator();

      while (var2.hasNext()) {
         еО var3 = (еО)var2.next();
         var3.close();
      }

      var1.func_233002_a_();
   }

   public ЛЛ readChunk(ъС var1) {
      еО var2 = this.loadFile(var1);
      DataInputStream var4 = var2.func_222666_a(var1);
      if (var4 != null) {
         ЛЛ var5 = В1.read(var4);
         if (var4 != null) {
            var4.close();
         }

         return var5;
      } else {
         Object var3 = null;
         if (var4 != null) {
            var4.close();
         }

         return (ЛЛ)var3;
      }
   }

   private еО loadFile(ъС var1) {
      long var2 = ъС.asLong(var1.getRegionCoordX(), var1.getRegionCoordZ());
      еО var4 = (еО)this.cache.getAndMoveToFirst(var2);
      if (var4 != null) {
         return var4;
      } else {
         if (this.cache.size() >= 256) {
            ((еО)this.cache.removeLast()).close();
         }

         if (!this.folder.exists()) {
            this.folder.mkdirs();
         }

         File var5 = new File(this.folder, "r." + var1.getRegionCoordX() + "." + var1.getRegionCoordZ() + ".mca");
         еО var6 = new еО(var5, this.folder, this.field_235986_c_);
         this.cache.putAndMoveToFirst(var2, var6);
         return var6;
      }
   }
}
