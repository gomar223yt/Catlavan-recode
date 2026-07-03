package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.util.HashSet;
import java.util.List;
import java.util.Random;

public class ЦO implements AutoCloseable {
   Int2ObjectMap glyphsByWidth;
   Random RANDOM;
   н必 fallbackGlyph;
   List glyphProviders = Lists.newArrayList();
   List textures;
   до id;
   цЩ textureManager;
   static Лп EMPTY_GLYPH;
   static Ъх GLYPH_ADVANCE_SPACE;
   н必 whiteGlyph;
   Int2ObjectMap mapTexturedGlyphs = new Int2ObjectOpenHashMap();
   Int2ObjectMap glyphs = new Int2ObjectOpenHashMap();

   @Override
   public void close() {
      this.func_230154_b_();
      this.deleteTextures();
   }

   public н必 obfuscate(Ъх var1) {
      IntList var2 = (IntList)this.glyphsByWidth.get(УХ.ceil(var1.getAdvance(false)));
      return var2 != null && !var2.isEmpty() ? this.func_238559_b_(var2.getInt(RANDOM.nextInt(var2.size()))) : this.fallbackGlyph;
   }

   private 1ж getGlyphInfo(int var1) {
      for (пЭ var3 : this.glyphProviders) {
         1ж var4 = var3.getGlyphInfo(var1);
         if (var4 != null) {
            return var4;
         }
      }

      return Сг.INSTANCE;
   }

   private н必 createTexturedGlyph(1ж var1) {
      for (ЭЭ var3 : this.textures) {
         н必 var4 = var3.createTexturedGlyph(var1);
         if (var4 != null) {
            return var4;
         }
      }

      ЭЭ var5 = new ЭЭ(new до(this.id.getNamespace(), this.id.getPath() + "/" + this.textures.size()), var1.isColored());
      this.textures.add(var5);
      this.textureManager.loadTexture(var5.getTextureLocation(), var5);
      н必 var6 = var5.createTexturedGlyph(var1);
      return var6 == null ? this.fallbackGlyph : var6;
   }

   private void func_230154_b_() {
      for (пЭ var2 : this.glyphProviders) {
         var2.close();
      }

      this.glyphProviders.clear();
   }

   public static void ДЗ() {
      EMPTY_GLYPH = new Лп();
      GLYPH_ADVANCE_SPACE = () -> 4.0F;
      RANDOM = new Random();
   }

   public н必 getWhiteGlyph() {
      return this.whiteGlyph;
   }

   private void deleteTextures() {
      for (ЭЭ var2 : this.textures) {
         var2.close();
      }

      this.textures.clear();
   }

   public н必 func_238559_b_(int var1) {
      Object var2 = (н必)this.mapTexturedGlyphs.get(var1);
      if (var2 == null) {
         if (var1 == 32) {
            var2 = EMPTY_GLYPH;
         } else {
            var2 = this.createTexturedGlyph(this.getGlyphInfo(var1));
         }

         this.mapTexturedGlyphs.put(var1, var2);
      }

      return (н必)var2;
   }

   public Ъх func_238557_a_(int var1) {
      Object var2 = (Ъх)this.glyphs.get(var1);
      if (var2 == null) {
         if (var1 == 32) {
            var2 = GLYPH_ADVANCE_SPACE;
         } else {
            var2 = this.getGlyphInfo(var1);
         }

         this.glyphs.put(var1, var2);
      }

      return (Ъх)var2;
   }

   public ЦO(цЩ var1, до var2) {
      this.glyphsByWidth = new Int2ObjectOpenHashMap();
      this.textures = Lists.newArrayList();
      this.textureManager = var1;
      this.id = var2;
   }

   public void setGlyphProviders(List var1) {
      this.func_230154_b_();
      this.deleteTextures();
      this.mapTexturedGlyphs.clear();
      this.glyphs.clear();
      this.glyphsByWidth.clear();
      this.fallbackGlyph = this.createTexturedGlyph(Сг.INSTANCE);
      this.whiteGlyph = this.createTexturedGlyph(оК.INSTANCE);
      IntOpenHashSet var2 = new IntOpenHashSet();

      for (пЭ var4 : var1) {
         var2.addAll(var4.func_230428_a_());
      }

      HashSet var5 = Sets.newHashSet();
      var2.forEach(var3 -> {
         for (пЭ var5x : var1) {
            Object var6 = var3 == 32 ? GLYPH_ADVANCE_SPACE : var5x.getGlyphInfo(var3);
            if (var6 != null) {
               var5.add(var5x);
               if (var6 != Сг.INSTANCE) {
                  ((IntList)this.glyphsByWidth.computeIfAbsent(УХ.ceil(((Ъх)var6).getAdvance(false)), var0 -> new IntArrayList())).add(var3);
               }
               break;
            }
         }
      });
      var1.stream().filter(var5::contains).forEach(this.glyphProviders::add);
   }
}
