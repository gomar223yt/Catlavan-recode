package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.function.IntSupplier;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ЕФ implements AutoCloseable, П1 {
   Map field_216549_e = Maps.newHashMap();
   Хп field_216563_s;
   List field_216550_f = Lists.newArrayList();
   List field_216552_h;
   List field_216551_g = Lists.newArrayList();
   List field_216553_i;
   Map field_216554_j;
   String field_216556_l;
   List field_216560_p;
   List field_216561_q;
   Бе field_216559_o;
   Хп field_216562_r;
   int field_216555_k;
   int field_216548_d;
   ЕФ field_216547_c;
   boolean field_216558_n;
   Logger LOGGER;
   西Е field_216546_b;

   public void func_216537_a(String var1, IntSupplier var2) {
      if (this.field_216549_e.containsKey(var1)) {
         this.field_216549_e.remove(var1);
      }

      this.field_216549_e.put(var1, var2);
      this.markDirty();
   }

   @Override
   public Хп getFragmentShaderLoader() {
      return this.field_216563_s;
   }

   private void func_216541_a(JsonElement var1) {
      JsonObject var2 = 必Ь.getJsonObject(var1, "sampler");
      String var3 = 必Ь.getString(var2, "name");
      if (!必Ь.isString(var2, "file")) {
         this.field_216549_e.put(var3, (IntSupplier)null);
         this.field_216550_f.add(var3);
      } else {
         this.field_216550_f.add(var3);
      }
   }

   private void func_216540_b(JsonElement var1) {
      JsonObject var2 = 必Ь.getJsonObject(var1, "uniform");
      String var3 = 必Ь.getString(var2, "name");
      int var4 = юн.parseType(必Ь.getString(var2, "type"));
      int var5 = 必Ь.getInt(var2, "count");
      float[] var6 = new float[Math.max(var5, 16)];
      JsonArray var7 = 必Ь.getJsonArray(var2, "values");
      if (var7.size() != var5 && var7.size() > 1) {
         throw new 5щ("Invalid amount of values specified (expected " + var5 + ", found " + var7.size() + ")");
      } else {
         int var8 = 0;

         for (JsonElement var10 : var7) {
            var6[var8] = 必Ь.getFloat(var10, "value");
            var8++;
         }

         if (var5 > 1 && var7.size() == 1) {
            while (var8 < var5) {
               var6[var8] = var6[0];
               var8++;
            }
         }

         int var13 = var5 > 1 && var5 <= 4 && var4 < 8 ? var5 - 1 : 0;
         юн var14 = new юн(var3, var4 + var13, var5, this);
         if (var4 <= 3) {
            var14.set((int)var6[0], (int)var6[1], (int)var6[2], (int)var6[3]);
         } else if (var4 <= 7) {
            var14.setSafe(var6[0], var6[1], var6[2], var6[3]);
         } else {
            var14.set(var6);
         }

         this.field_216552_h.add(var14);
      }
   }

   public ЕФ(Йу var1, String var2) {
      this.field_216552_h = Lists.newArrayList();
      this.field_216553_i = Lists.newArrayList();
      this.field_216554_j = Maps.newHashMap();
      до var3 = new до("shaders/program/" + var2 + ".json");
      this.field_216556_l = var2;
      Object var4 = null;
      var4 = var1.getResource(var3);
      JsonObject var5 = 必Ь.fromJson(new InputStreamReader(((Ьо)var4).getInputStream(), StandardCharsets.UTF_8));
      String var6 = 必Ь.getString(var5, "vertex");
      String var7 = 必Ь.getString(var5, "fragment");
      JsonArray var8 = 必Ь.getJsonArray(var5, "samplers", (JsonArray)null);
      if (var8 != null) {
         int var9 = 0;

         for (JsonElement var11 : var8) {
            this.func_216541_a(var11);
            var9++;
         }
      }

      JsonArray var18 = 必Ь.getJsonArray(var5, "attributes", (JsonArray)null);
      if (var18 != null) {
         int var19 = 0;
         this.field_216560_p = Lists.newArrayListWithCapacity(var18.size());
         this.field_216561_q = Lists.newArrayListWithCapacity(var18.size());

         for (JsonElement var12 : var18) {
            this.field_216561_q.add(必Ь.getString(var12, "attribute"));
            var19++;
         }
      } else {
         this.field_216560_p = null;
         this.field_216561_q = null;
      }

      JsonArray var20 = 必Ь.getJsonArray(var5, "uniforms", (JsonArray)null);
      if (var20 != null) {
         int var22 = 0;

         for (JsonElement var13 : var20) {
            this.func_216540_b(var13);
            var22++;
         }
      }

      this.field_216559_o = func_216543_a(必Ь.getJsonObject(var5, "blend", (JsonObject)null));
      this.field_216562_r = func_216542_a(var1, ЦО.VERTEX, var6);
      this.field_216563_s = func_216542_a(var1, ЦО.FRAGMENT, var7);
      this.field_216555_k = дц.createProgram();
      дц.linkProgram(this);
      this.func_216536_h();
      if (this.field_216561_q != null) {
         for (String var25 : this.field_216561_q) {
            int var26 = юн.func_227807_b_(this.field_216555_k, var25);
            this.field_216560_p.add(var26);
         }
      }

      IOUtils.closeQuietly((Closeable)var4);
      this.markDirty();
   }

   @Override
   public int getProgram() {
      return this.field_216555_k;
   }

   public void func_216544_e() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      дц.func_227804_a_(0);
      field_216548_d = -1;
      field_216547_c = null;

      for (int var1 = 0; var1 < this.field_216551_g.size(); var1++) {
         if (this.field_216549_e.get(this.field_216550_f.get(var1)) != null) {
            GlStateManager.clearDepth(33984 + var1);
            GlStateManager.unbindTexture();
            GlStateManager.setActiveTexture(0);
         }
      }
   }

   public static Бе func_216543_a(JsonObject var0) {
      if (var0 == null) {
         return new Бе();
      } else {
         int var1 = 32774;
         int var2 = 1;
         int var3 = 0;
         int var4 = 1;
         int var5 = 0;
         boolean var6 = true;
         boolean var7 = false;
         if (必Ь.isString(var0, "func")) {
            var1 = Бе.stringToBlendFunction(var0.get("func").getAsString());
            if (var1 != 32774) {
               var6 = false;
            }
         }

         if (必Ь.isString(var0, "srcrgb")) {
            var2 = Бе.stringToBlendFactor(var0.get("srcrgb").getAsString());
            if (var2 != 1) {
               var6 = false;
            }
         }

         if (必Ь.isString(var0, "dstrgb")) {
            var3 = Бе.stringToBlendFactor(var0.get("dstrgb").getAsString());
            if (var3 != 0) {
               var6 = false;
            }
         }

         if (必Ь.isString(var0, "srcalpha")) {
            var4 = Бе.stringToBlendFactor(var0.get("srcalpha").getAsString());
            if (var4 != 1) {
               var6 = false;
            }

            var7 = true;
         }

         if (必Ь.isString(var0, "dstalpha")) {
            var5 = Бе.stringToBlendFactor(var0.get("dstalpha").getAsString());
            if (var5 != 0) {
               var6 = false;
            }

            var7 = true;
         }

         if (var6) {
            return new Бе();
         } else {
            return var7 ? new Бе(var2, var3, var4, var5, var1) : new Бе(var2, var3, var1);
         }
      }
   }

   @Override
   public void close() {
      for (юн var2 : this.field_216552_h) {
         var2.close();
      }

      дц.deleteShader(this);
   }

   public юн func_216539_a(String var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return (юн)this.field_216554_j.get(var1);
   }

   public void func_216535_f() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnGameThread);
      this.field_216558_n = false;
      field_216547_c = this;
      this.field_216559_o.apply();
      if (this.field_216555_k != field_216548_d) {
         дц.func_227804_a_(this.field_216555_k);
         field_216548_d = this.field_216555_k;
      }

      for (int var1 = 0; var1 < this.field_216551_g.size(); var1++) {
         String var2 = (String)this.field_216550_f.get(var1);
         IntSupplier var3 = (IntSupplier)this.field_216549_e.get(var2);
         if (var3 != null) {
            RenderSystem.bindTexture(33984 + var1);
            RenderSystem.disableScissorTest();
            int var4 = var3.getAsInt();
            if (var4 != -1) {
               RenderSystem.framebufferRenderbuffer(var4);
               юн.func_227805_a_((Integer)this.field_216551_g.get(var1), var1);
            }
         }
      }

      for (юн var6 : this.field_216552_h) {
         var6.upload();
      }
   }

   @Override
   public void markDirty() {
      this.field_216558_n = true;
   }

   public static void lТ() {
      LOGGER = LogManager.getLogger();
      field_216546_b = new 西Е();
      field_216548_d = -1;
   }

   private void func_216536_h() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      IntArrayList var1 = new IntArrayList();

      for (int var2 = 0; var2 < this.field_216550_f.size(); var2++) {
         String var3 = (String)this.field_216550_f.get(var2);
         int var4 = юн.func_227806_a_(this.field_216555_k, var3);
         if (var4 == -1) {
            LOGGER.warn("Shader {} could not find sampler named {} in the specified shader program.", this.field_216556_l, var3);
            this.field_216549_e.remove(var3);
            var1.add(var2);
         } else {
            this.field_216551_g.add(var4);
         }
      }

      for (int var6 = var1.size() - 1; var6 >= 0; var6--) {
         this.field_216550_f.remove(var1.getInt(var6));
      }

      for (юн var8 : this.field_216552_h) {
         String var9 = var8.getShaderName();
         int var5 = юн.func_227806_a_(this.field_216555_k, var9);
         if (var5 == -1) {
            LOGGER.warn("Could not find uniform named {} in the specified shader program.", var9);
         } else {
            this.field_216553_i.add(var5);
            var8.setUniformLocation(var5);
            this.field_216554_j.put(var9, var8);
         }
      }
   }

   public static Хп func_216542_a(Йу var0, ЦО var1, String var2) {
      Хп var3 = (Хп)var1.getLoadedShaders().get(var2);
      if (var3 == null) {
         до var4 = new до("shaders/program/" + var2 + var1.getShaderExtension());
         Ьо var5 = var0.getResource(var4);
         var3 = Хп.func_216534_a(var1, var2, var5.getInputStream(), var5.getPackName());
         IOUtils.closeQuietly(var5);
      }

      return var3;
   }

   public 西Е getShaderUniform(String var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnGameThread);
      юн var2 = this.func_216539_a(var1);
      return (西Е)(var2 == null ? field_216546_b : var2);
   }

   @Override
   public Хп getVertexShaderLoader() {
      return this.field_216562_r;
   }
}
