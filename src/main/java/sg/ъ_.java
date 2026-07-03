package sg;

import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.IntSupplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ъ_ extends 20 implements жА, AutoCloseable {
   AtomicBoolean field_215610_g;
   тЫ chunkManager;
   int field_215609_f;
   ObjectList field_215606_c = new ObjectArrayList();
   Г9 field_215608_e;
   Logger LOGGER;
   РЛ field_215605_b;

   @Override
   public void enableLightSources(ъС var1, boolean var2) {
      this.func_215586_a(
         var1.x, var1.z, ъ_$西.PRE_UPDATE, 诶У.namedRunnable(() -> super.enableLightSources(var1, var2), () -> "enableLight " + var1 + " " + var2)
      );
   }

   private void func_215586_a(int var1, int var2, ъ_$西 var3, Runnable var4) {
      this.func_215600_a(var1, var2, this.chunkManager.func_219191_c(ъС.asLong(var1, var2)), var3, var4);
   }

   public void func_215598_a(int var1) {
      this.field_215609_f = var1;
   }

   @Override
   public void checkBlock(цМ var1) {
      цМ var2 = var1.toImmutable();
      this.func_215586_a(var1.getX() >> 4, var1.getZ() >> 4, ъ_$西.POST_UPDATE, 诶У.namedRunnable(() -> super.checkBlock(var2), () -> "checkBlock " + var2));
   }

   private void func_215603_b() {
      int var1 = Math.min(this.field_215606_c.size(), this.field_215609_f);
      ObjectListIterator var2 = this.field_215606_c.iterator();

      int var3;
      for (var3 = 0; var2.hasNext() && var3 < var1; var3++) {
         Pair var4 = (Pair)var2.next();
         if (var4.getFirst() == ъ_$西.PRE_UPDATE) {
            ((Runnable)var4.getSecond()).run();
         }
      }

      var2.back(var3);
      super.tick(Integer.MAX_VALUE, true, true);

      for (int var6 = 0; var2.hasNext() && var6 < var1; var6++) {
         Pair var5 = (Pair)var2.next();
         if (var5.getFirst() == ъ_$西.POST_UPDATE) {
            ((Runnable)var5.getSecond()).run();
         }

         var2.remove();
      }
   }

   private void func_215600_a(int var1, int var2, IntSupplier var3, ъ_$西 var4, Runnable var5) {
      this.field_215608_e.enqueue(6К.func_219069_a(() -> {
         this.field_215606_c.add(Pair.of(var4, var5));
         if (this.field_215606_c.size() >= this.field_215609_f) {
            this.func_215603_b();
         }
      }, ъС.asLong(var1, var2), var3));
   }

   public static void щю() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public void retainData(ъС var1, boolean var2) {
      this.func_215600_a(var1.x, var1.z, () -> 0, ъ_$西.PRE_UPDATE, 诶У.namedRunnable(() -> super.retainData(var1, var2), () -> "retainData " + var1));
   }

   @Override
   public void close() {
   }

   @Override
   public int tick(int var1, boolean var2, boolean var3) {
      throw (UnsupportedOperationException)诶У.pauseDevMode(new UnsupportedOperationException("Ran authomatically on a different thread!"));
   }

   @Override
   public void updateSectionStatus(Гд var1, boolean var2) {
      this.func_215600_a(
         var1.getSectionX(),
         var1.getSectionZ(),
         () -> 0,
         ъ_$西.PRE_UPDATE,
         诶У.namedRunnable(() -> super.updateSectionStatus(var1, var2), () -> "updateSectionStatus " + var1 + " " + var2)
      );
   }

   public CompletableFuture lightChunk(чы var1, boolean var2) {
      ъС var3 = var1.getPos();
      var1.setLight(false);
      this.func_215586_a(var3.x, var3.z, ъ_$西.PRE_UPDATE, 诶У.namedRunnable(() -> {
         кН[] var4 = var1.getSections();

         for (int var5 = 0; var5 < 16; var5++) {
            кН var6 = var4[var5];
            if (!кН.isEmpty(var6)) {
               super.updateSectionStatus(Гд.from(var3, var5), false);
            }
         }

         super.enableLightSources(var3, true);
         if (!var2) {
            var1.getLightSources().forEach(var2xx -> super.onBlockEmissionIncrease(var2xx, var1.getLightValue(var2xx)));
         }

         this.chunkManager.func_219209_c(var3);
      }, () -> "lightChunk " + var3 + " " + var2));
      return CompletableFuture.supplyAsync(() -> {
         var1.setLight(true);
         super.retainData(var3, false);
         return var1;
      }, var2x -> this.func_215586_a(var3.x, var3.z, ъ_$西.POST_UPDATE, var2x));
   }

   @Override
   public void setData(ЮЦ var1, Гд var2, 1Ъ var3, boolean var4) {
      this.func_215600_a(
         var2.getSectionX(),
         var2.getSectionZ(),
         () -> 0,
         ъ_$西.PRE_UPDATE,
         诶У.namedRunnable(() -> super.setData(var1, var2, var3, var4), () -> "queueData " + var2)
      );
   }

   @Override
   public void onBlockEmissionIncrease(цМ var1, int var2) {
      throw (UnsupportedOperationException)诶У.pauseDevMode(new UnsupportedOperationException("Ran authomatically on a different thread!"));
   }

   public ъ_(й弟 var1, тЫ var2, boolean var3, РЛ var4, Г9 var5) {
      super(var1, true, var3);
      this.field_215609_f = 5;
      this.field_215610_g = new AtomicBoolean();
      this.chunkManager = var2;
      this.field_215608_e = var5;
      this.field_215605_b = var4;
   }

   protected void updateChunkStatus(ъС var1) {
      this.func_215600_a(var1.x, var1.z, () -> 0, ъ_$西.PRE_UPDATE, 诶У.namedRunnable(() -> {
         super.retainData(var1, false);
         super.enableLightSources(var1, false);

         for (int var2 = -1; var2 < 17; var2++) {
            super.setData(ЮЦ.BLOCK, Гд.from(var1, var2), (1Ъ)null, true);
            super.setData(ЮЦ.SKY, Гд.from(var1, var2), (1Ъ)null, true);
         }

         for (int var3 = 0; var3 < 16; var3++) {
            super.updateSectionStatus(Гд.from(var1, var3), true);
         }
      }, () -> "updateChunkStatus " + var1 + " true"));
   }

   public void func_215588_z_() {
      if ((!this.field_215606_c.isEmpty() || super.hasLightWork()) && this.field_215610_g.compareAndSet(false, true)) {
         this.field_215605_b.enqueue((Runnable)() -> {
            this.func_215603_b();
            this.field_215610_g.set(false);
         });
      }
   }
}
