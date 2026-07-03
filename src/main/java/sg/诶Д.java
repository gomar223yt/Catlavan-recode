package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixer;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.OptionalDynamic;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import java.io.File;
import java.util.HashMap;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 诶Д implements AutoCloseable {
   Long2ObjectMap data = new Long2ObjectOpenHashMap();
   LongLinkedOpenHashSet dirtySections = new LongLinkedOpenHashSet();
   static Logger LOGGER;
   Чэ field_227173_b_;
   Function field_235988_e_;
   DataFixer field_219125_g;
   пС field_219126_h;
   Function field_219124_f;

   protected void markDirty(long var1) {
      Optional var3 = (Optional)this.data.get(var1);
      if (var3 != null && var3.isPresent()) {
         this.dirtySections.add(var1);
      } else {
         LOGGER.warn("No data for position: {}", Гд.from(var1));
      }
   }

   private void save(ъС var1) {
      Dynamic var2 = this.func_235991_a_(var1, аб.INSTANCE);
      衣弟 var3 = (衣弟)var2.getValue();
      if (var3 instanceof ЛЛ) {
         this.field_227173_b_.func_227093_a_(var1, (ЛЛ)var3);
      } else {
         LOGGER.error("Expected compound tag, got {}", var3);
      }
   }

   private ЛЛ func_223138_c(ъС var1) {
      return this.field_227173_b_.func_227090_a_(var1);
   }

   public static void чЛ() {
      LOGGER = LogManager.getLogger();
   }

   public void saveIfDirty(ъС var1) {
      if (!this.dirtySections.isEmpty()) {
         for (int var2 = 0; var2 < 16; var2++) {
            long var3 = Гд.from(var1, var2).asLong();
            if (this.dirtySections.contains(var3)) {
               this.save(var1);
               return;
            }
         }
      }
   }

   @Override
   public void close() {
      this.field_227173_b_.close();
   }

   private void func_235992_a_(ъС var1, DynamicOps var2, Object var3) {
      if (var3 == null) {
         for (int var4 = 0; var4 < 16; var4++) {
            this.data.put(Гд.from(var1, var4).asLong(), Optional.empty());
         }
      } else {
         Dynamic var14 = new Dynamic(var2, var3);
         int var5 = func_235993_a_(var14);
         int var6 = Тщ.getVersion().getWorldVersion();
         boolean var7 = var5 != var6;
         Dynamic var8 = this.field_219125_g.update(this.field_219126_h.getTypeReference(), var14, var5, var6);
         OptionalDynamic var9 = var8.get("Sections");

         for (int var10 = 0; var10 < 16; var10++) {
            long var11 = Гд.from(var1, var10).asLong();
            Optional var13 = var9.get(Integer.toString(var10))
               .result()
               .flatMap(var3x -> ((Codec)this.field_235988_e_.apply(() -> this.markDirty(var11))).parse(var3x).resultOrPartial(LOGGER::error));
            this.data.put(var11, var13);
            var13.ifPresent(var4x -> {
               this.onSectionLoad(var11);
               if (var7) {
                  this.markDirty(var11);
               }
            });
         }
      }
   }

   protected Optional func_219106_c(long var1) {
      return (Optional)this.data.get(var1);
   }

   protected Optional func_219113_d(long var1) {
      Гд var3 = Гд.from(var1);
      if (this.func_219114_b(var3)) {
         return Optional.empty();
      } else {
         Optional var4 = this.func_219106_c(var1);
         if (var4 != null) {
            return var4;
         } else {
            this.func_219107_b(var3.asChunkPos());
            var4 = this.func_219106_c(var1);
            if (var4 == null) {
               throw (IllegalStateException)诶У.pauseDevMode(new IllegalStateException());
            } else {
               return var4;
            }
         }
      }
   }

   public 诶Д(File var1, Function var2, Function var3, DataFixer var4, пС var5, boolean var6) {
      this.field_235988_e_ = var2;
      this.field_219124_f = var3;
      this.field_219125_g = var4;
      this.field_219126_h = var5;
      this.field_227173_b_ = new Чэ(var1, var6, var1.getName());
   }

   private static int func_235993_a_(Dynamic var0) {
      return var0.get("DataVersion").asInt(1945);
   }

   protected void tick(BooleanSupplier var1) {
      while (!this.dirtySections.isEmpty() && var1.getAsBoolean()) {
         ъС var2 = Гд.from(this.dirtySections.firstLong()).asChunkPos();
         this.save(var2);
      }
   }

   private void func_219107_b(ъС var1) {
      this.func_235992_a_(var1, аб.INSTANCE, this.func_223138_c(var1));
   }

   protected boolean func_219114_b(Гд var1) {
      return Вг.isYOutOfBounds(Гд.toWorld(var1.getSectionY()));
   }

   private Dynamic func_235991_a_(ъС var1, DynamicOps var2) {
      HashMap var3 = Maps.newHashMap();

      for (int var4 = 0; var4 < 16; var4++) {
         long var5 = Гд.from(var1, var4).asLong();
         this.dirtySections.remove(var5);
         Optional var7 = (Optional)this.data.get(var5);
         if (var7 != null && var7.isPresent()) {
            DataResult var8 = ((Codec)this.field_235988_e_.apply(() -> this.markDirty(var5))).encodeStart(var2, var7.get());
            String var9 = Integer.toString(var4);
            var8.resultOrPartial(LOGGER::error).ifPresent(var3x -> var3.put(var2.createString(var9), var3x));
         }
      }

      return new Dynamic(
         var2,
         var2.createMap(
            ImmutableMap.of(
               var2.createString("Sections"), var2.createMap(var3), var2.createString("DataVersion"), var2.createInt(Тщ.getVersion().getWorldVersion())
            )
         )
      );
   }

   protected void onSectionLoad(long var1) {
   }

   protected Object func_235995_e_(long var1) {
      Optional var3 = this.func_219113_d(var1);
      if (var3.isPresent()) {
         return var3.get();
      } else {
         Object var4 = this.field_219124_f.apply(() -> this.markDirty(var1));
         this.data.put(var1, Optional.of(var4));
         return var4;
      }
   }
}
