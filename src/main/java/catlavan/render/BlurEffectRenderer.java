package catlavan.render;

import java.util.function.Function;
import sg.жд;
import sg.西ж;

public class BlurEffectRenderer implements Function {
   BlurEffectRenderer instance;
   static ShaderManager horizontalShader;
   static ShaderManager verticalShader;
   FullscreenFramebuffer bufferB;
   static String UNIFORM_RADIUS_H;
   static String UNIFORM_TEXEL_SIZE_H;
   FullscreenFramebuffer bufferA = new FullscreenFramebuffer(false).withNearestFilter();
   static String UNIFORM_RADIUS_V;
   static String UNIFORM_TEXEL_SIZE_V;

   public static void init() {
      instance = new BlurEffectRenderer();
      horizontalShader = ShaderManager.faceRoundShader;
      verticalShader = ShaderManager.mainMenuShader;
   }

   public void render(float var1, int var2) {
      西ж var3 = 西ж.getInstance();
      жд var4 = var3.getFramebuffer();
      this.bufferB.bindAndClearDefault();
      var4.bindFramebufferTexture();
      horizontalShader.bindProgram();
      horizontalShader.setUniformFloatValues(UNIFORM_RADIUS_H, var1);
      horizontalShader.setUniformFloatValues(
         UNIFORM_TEXEL_SIZE_H, 1.0F / (float)var3.getMainWindow().getWidth(), 1.0F / (float)var3.getMainWindow().getHeight()
      );
      FullscreenFramebuffer.drawAtMousePos();
      FullscreenFramebuffer[] var5 = new FullscreenFramebuffer[]{this.bufferB, this.bufferA};

      for (int var6 = 1; var6 < var2; var6++) {
         int var7 = var6 % 2;
         var5[var7].bindAndClearDefault();
         var5[(var7 + 1) % 2].drawFullscreenTex();
      }

      horizontalShader.unbindProgram();
      verticalShader.bindProgram();
      verticalShader.setUniformFloatValues(UNIFORM_RADIUS_V, var1);
      verticalShader.setUniformFloatValues(UNIFORM_TEXEL_SIZE_V, 1.0F / (float)var3.getMainWindow().getWidth(), 1.0F / (float)var3.getMainWindow().getHeight());

      for (int var8 = 0; var8 < var2; var8++) {
         int var9 = var8 % 2;
         var5[(var9 + 1) % 2].bindAndClearDefault();
         var5[var9].drawFullscreenTex();
      }

      verticalShader.unbindProgram();
      var4.bindFramebuffer(false);
   }

   public BlurEffectRenderer() {
      this.bufferB = new FullscreenFramebuffer(false).withNearestFilter();
   }
}
