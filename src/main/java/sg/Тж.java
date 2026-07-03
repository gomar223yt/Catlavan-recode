package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.ExtendedVertexBuilder;
import catlavan.render.GlStateManager;
import catlavan.render.RenderSystem;
import com.mojang.datafixers.util.Pair;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.function.Supplier;
import org.lwjgl.system.MemoryUtil;

public class Тж implements Supplier {
   public static void draw(ЖБ var0) {
      if (!RenderSystem.isOnRenderThread()) {
         RenderSystem.glObjectLabel(() -> {
            Pair var1x = var0.getNextBuffer();
            гМ var2x = (гМ)var1x.getFirst();
            draw((ByteBuffer)var1x.getSecond(), var2x.getDrawMode(), var2x.getFormat(), var2x.getVertexCount(), var2x.getMultiTextureData());
         });
      } else {
         Pair var1 = var0.getNextBuffer();
         гМ var2 = (гМ)var1.getFirst();
         draw((ByteBuffer)var1.getSecond(), var2.getDrawMode(), var2.getFormat(), var2.getVertexCount(), var2.getMultiTextureData());
      }
   }

   private static void draw(ByteBuffer var0, int var1, К衣 var2, int var3, 3С var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      ((Buffer)var0).clear();
      if (var3 > 0) {
         var2.setupBufferState(MemoryUtil.memAddress(var0));
         boolean var5 = Config.isShaders() && ExtendedVertexBuilder.setupAttribPointers(var2, var0);
         if (var4 != null) {
            ми.O(var1, var4);
         } else {
            GlStateManager.method6297(var1, 0, var3);
         }

         if (var5) {
            ExtendedVertexBuilder.disableVertexAttribs();
         }

         var2.clearBufferState();
      }
   }

   private static void draw(ByteBuffer var0, int var1, К衣 var2, int var3) {
      draw(var0, var1, var2, var3, (3С)null);
   }
}
