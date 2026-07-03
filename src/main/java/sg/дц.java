package sg;

import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import java.io.IOException;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class дц implements Supplier {
   Logger LOGGER;

   public static int createProgram() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      int var0 = GlStateManager.createProgram();
      if (var0 <= 0) {
         throw new IOException("Could not create shader program (returned program ID " + var0 + ")");
      } else {
         return var0;
      }
   }

   public static void linkProgram(П1 var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      var0.getFragmentShaderLoader().attachShader(var0);
      var0.getVertexShaderLoader().attachShader(var0);
      GlStateManager.linkProgram(var0.getProgram());
      int var1 = GlStateManager.getProgrami(var0.getProgram(), 35714);
      if (var1 == 0) {
         LOGGER.warn(
            "Error encountered when linking program containing VS {} and FS {}. Log output:",
            var0.getVertexShaderLoader().getShaderFilename(),
            var0.getFragmentShaderLoader().getShaderFilename()
         );
         LOGGER.warn(GlStateManager.getProgramInfoLog(var0.getProgram(), 32768));
      }
   }

   public static void Мй弟() {
      LOGGER = LogManager.getLogger();
   }

   public static void func_227804_a_(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GlStateManager.useProgram(var0);
   }

   public static void deleteShader(П1 var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      var0.getFragmentShaderLoader().detachShader();
      var0.getVertexShaderLoader().detachShader();
      GlStateManager.deleteProgram(var0.getProgram());
   }
}
