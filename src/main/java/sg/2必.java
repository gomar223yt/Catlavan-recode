package sg;

import catlavan.util.OptiFinePropertiesUtil;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class 2必 implements си {
   до file;
   List chars;
   int height;
   int ascent;

   @Override
   public пЭ create(Йу var1) {
      Ьо var2 = var1.getResource(this.file);
      Н3 var3 = Н3.read(Ю7.RGBA, var2.getInputStream());
      int var4 = var3.getWidth();
      int var5 = var3.getHeight();
      int var6 = var4 / ((int[])this.chars.get(0)).length;
      int var7 = var5 / this.chars.size();
      float var8 = (float)this.height / (float)var7;
      Int2ObjectOpenHashMap var9 = new Int2ObjectOpenHashMap();
      Properties var10 = OptiFinePropertiesUtil.loadProperties(this.file);
      Int2ObjectMap var11 = OptiFinePropertiesUtil.buildCharWidthMap(var10);
      Float var12 = (Float)var11.get(32);
      boolean var13 = OptiFinePropertiesUtil.getBooleanProperty(var10, "blend", false);
      float var14 = OptiFinePropertiesUtil.getFloatProperty(var10, "offsetBold", -1.0F);
      if (var14 < 0.0F) {
         var14 = var6 > 8 ? 0.5F : 1.0F;
      }

      for (int var15 = 0; var15 < this.chars.size(); var15++) {
         int var16 = 0;

         for (int var20 : (int[])this.chars.get(var15)) {
            int var21 = var16++;
            if (var20 != 0 && var20 != 32) {
               float var22 = (float)this.getCharacterWidth(var3, var6, var7, var21, var15);
               Float var23 = (Float)var11.get(var20);
               if (var23 != null) {
                  var22 = var23 * ((float)var6 / 8.0F);
               }

               3о var24 = (3о)var9.put(var20, new 3о(var8, var3, var21 * var6, var15 * var7, var6, var7, (int)(0.5 + (double)(var22 * var8)) + 1, this.ascent));
               if (var24 != null) {
                  зв.LOGGER.warn("Codepoint '{}' declared multiple times in {}", Integer.toHexString(var20), this.file);
               }

               3о var25 = (3о)var9.get(var20);
               var25.offsetBold = var14;
            }
         }
      }

      зв var26 = new зв(var3, var9);
      var26.blend = var13;
      if (var12 != null) {
         var26.widthSpace = var12;
      }

      if (var2 != null) {
         var2.close();
      }

      return var26;
   }

   public _必/* $VF was: 2必*/(до var1, int var2, int var3, List var4) {
      this.file = new до(var1.getNamespace(), "textures/" + var1.getPath());
      this.file = OptiFinePropertiesUtil.remapToOptiFine(this.file);
      this.chars = var4;
      this.height = var2;
      this.ascent = var3;
   }

   public static 2必 deserialize(JsonObject var0) {
      int var1 = 必Ь.getInt(var0, "height", 8);
      int var2 = 必Ь.getInt(var0, "ascent");
      if (var2 > var1) {
         throw new JsonParseException("Ascent " + var2 + " higher than height " + var1);
      } else {
         ArrayList var3 = Lists.newArrayList();
         JsonArray var4 = 必Ь.getJsonArray(var0, "chars");

         for (int var5 = 0; var5 < var4.size(); var5++) {
            String var6 = 必Ь.getString(var4.get(var5), "chars[" + var5 + "]");
            int[] var7 = var6.codePoints().toArray();
            if (var5 > 0) {
               int var8 = ((int[])var3.get(0)).length;
               if (var7.length != var8) {
                  throw new JsonParseException(
                     "Elements of chars have to be the same length (found: " + var7.length + ", expected: " + var8 + "), pad with space or \\u0000"
                  );
               }
            }

            var3.add(var7);
         }

         if (!var3.isEmpty() && ((int[])var3.get(0)).length != 0) {
            return new 2必(new до(必Ь.getString(var0, "file")), var1, var2, var3);
         } else {
            throw new JsonParseException("Expected to find data in chars, found none.");
         }
      }
   }

   private int getCharacterWidth(Н3 var1, int var2, int var3, int var4, int var5) {
      int var6;
      for (var6 = var2 - 1; var6 >= 0; var6--) {
         int var7 = var4 * var2 + var6;

         for (int var8 = 0; var8 < var3; var8++) {
            int var9 = var5 * var3 + var8;
            if ((var1.getPixelLuminanceOrAlpha(var7, var9) & 255) > 16) {
               return var6 + 1;
            }
         }
      }

      return var6 + 1;
   }
}
