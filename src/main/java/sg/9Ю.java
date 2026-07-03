package sg;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.io.Closeable;
import java.util.Arrays;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 9Ю implements AutoCloseable, Closeable, пЭ {
   byte[] sizes;
   Map field_211845_e = Maps.newHashMap();
   Йу resourceManager;
   Logger LOGGER;
   String template;

   @Override
   public 1ж getGlyphInfo(int var1) {
      if (var1 >= 0 && var1 <= 65535) {
         byte var2 = this.sizes[var1];
         if (var2 != 0) {
            Н3 var3 = this.field_211845_e.computeIfAbsent(this.func_238591_b_(var1), this::loadTexture);
            if (var3 != null) {
               int var4 = func_212453_a(var2);
               return new 18(var1 % 16 * 16 + var4, (var1 & 0xFF) / 16 * 16, func_212454_b(var2) - var4, 16, var3);
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Override
   public IntSet func_230428_a_() {
      IntOpenHashSet var1 = new IntOpenHashSet();

      for (int var2 = 0; var2 < 65535; var2++) {
         if (this.sizes[var2] != 0) {
            var1.add(var2);
         }
      }

      return var1;
   }

   private Н3 loadTexture(до var1) {
      Ьо var2 = this.resourceManager.getResource(var1);
      Н3 var3 = Н3.read(Ю7.RGBA, var2.getInputStream());
      if (var2 != null) {
         var2.close();
      }

      return var3;
   }

   public static void ас() {
      LOGGER = LogManager.getLogger();
   }

   private до func_238591_b_(int var1) {
      до var2 = new до(String.format(this.template, String.format("%02x", var1 / 256)));
      return new до(var2.getNamespace(), "textures/" + var2.getPath());
   }

   private static int func_212453_a(byte var0) {
      return var0 >> 4 & 15;
   }

   private static int func_212454_b(byte var0) {
      return (var0 & 15) + 1;
   }

   @Override
   public void close() {
      this.field_211845_e.values().forEach(Н3::close);
   }

   public _Ю/* $VF was: 9Ю*/(Йу var1, byte[] var2, String var3) {
      this.resourceManager = var1;
      this.sizes = var2;
      this.template = var3;

      for (int var4 = 0; var4 < 256; var4++) {
         int var5 = var4 * 256;
         до var6 = this.func_238591_b_(var5);
         Ьо var7 = this.resourceManager.getResource(var6);
         Н3 var8 = Н3.read(Ю7.RGBA, var7.getInputStream());
         if (var8.getWidth() == 256 && var8.getHeight() == 256) {
            for (int var9 = 0; var9 < 256; var9++) {
               byte var10 = var2[var5 + var9];
               if (var10 != 0 && func_212453_a(var10) > func_212454_b(var10)) {
                  var2[var5 + var9] = 0;
               }
            }

            if (var8 != null) {
               var8.close();
            }

            if (var7 != null) {
               var7.close();
            }
         } else {
            if (var8 != null) {
               var8.close();
            }

            if (var7 != null) {
               var7.close();
            }

            Arrays.fill(var2, var5, var5 + 256, (byte)0);
         }
      }
   }
}
