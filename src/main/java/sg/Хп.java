package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import java.io.IOException;
import java.io.InputStream;
import java.util.function.Supplier;
import org.apache.commons.lang3.StringUtils;

public class Хп implements Supplier {
   String shaderFilename;
   ЦО shaderType;
   int shader;
   int shaderAttachCount;

   public String getShaderFilename() {
      return this.shaderFilename;
   }

   private Хп(ЦО var1, int var2, String var3) {
      this.shaderType = var1;
      this.shader = var2;
      this.shaderFilename = var3;
   }

   public static Хп func_216534_a(ЦО var0, String var1, InputStream var2, String var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      String var4 = вO.readResourceAsString(var2);
      if (var4 == null) {
         throw new IOException("Could not load program " + var0.getShaderName());
      } else {
         int var5 = GlStateManager.createShader(var0.getShaderMode());
         GlStateManager.shaderSource(var5, var4);
         GlStateManager.compileShader(var5);
         if (GlStateManager.getShaderi(var5, 35713) == 0) {
            String var7 = StringUtils.trim(GlStateManager.getShaderInfoLog(var5, 32768));
            throw new IOException("Couldn't compile " + var0.getShaderName() + " program (" + var3 + ", " + var1 + ") : " + var7);
         } else {
            Хп var6 = new Хп(var0, var5, var1);
            var0.getLoadedShaders().put(var1, var6);
            return var6;
         }
      }
   }

   public void attachShader(П1 var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      this.shaderAttachCount++;
      GlStateManager.attachShader(var1.getProgram(), this.shader);
   }

   public void detachShader() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      this.shaderAttachCount--;
      if (this.shaderAttachCount <= 0) {
         GlStateManager.deleteShader(this.shader);
         this.shaderType.getLoadedShaders().remove(this.shaderFilename);
      }
   }
}
