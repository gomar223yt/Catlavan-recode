package catlavan.render;

import catlavan.lib.voicechat.VoicechatLoggerExtension;
import catlavan.util.ColorUtil3;
import catlavan.util.McContextHolder;
import com.google.common.collect.Queues;
import java.nio.FloatBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL30;
import sg.ЧЗ;
import sg.жд;
import sg.西ж;

public class BloomShaderRenderer implements Consumer {
   ConcurrentLinkedQueue preRenderQueue;
   String hBlurShaderPath;
   ShaderManager field_Lsg7;
   String vBlurShaderPath;
   ShaderManager hBlurShader;
   static ConcurrentLinkedQueue renderQueue;
   жд frameBufferA;
   жд frameBufferB;
   String uniformRadius1;
   String uniformExposure1;
   String uniformTextureIn1;
   String uniformTextureToCheck1;
   String uniformAvoidTexture1;
   String uniformWeights1;
   String uniformTexelSize1;
   String uniformDirection1;
   float alphaThreshold1;
   String uniformDirection1b;
   int glTextureUnit1a;
   int glTextureUnit1b;
   String uniformRadius2;
   String uniformExposure2;
   String uniformTextureIn2;
   String uniformTextureToCheck2;
   String uniformAvoidTexture2;
   String uniformWeights2;
   String uniformTexelSize2;
   String uniformDirection2;
   float alphaThreshold2;
   String uniformDirection2b;
   int glTextureUnit2a;
   int glTextureUnit2b;
   String uniformRadius3;
   String uniformExposure3;
   String uniformTextureIn3;
   String uniformTextureToCheck3;
   String uniformAvoidTexture3;
   String uniformWeights3;
   String uniformTexelSize3;
   String uniformDirection3;
   String uniformColor3;
   float alphaThreshold3;
   String uniformDirection3b;
   int glTextureUnit3a;
   int glTextureUnit3b;

   public static void addToPreRenderQueue(VoicechatLoggerExtension var0) {
      preRenderQueue.add(var0);
   }

   public static void initShaders() {
      field_Lsg7 = new ShaderManager(hBlurShaderPath);
      hBlurShader = new ShaderManager(vBlurShaderPath);
      renderQueue = Queues.newConcurrentLinkedQueue();
      preRenderQueue = Queues.newConcurrentLinkedQueue();
      frameBufferA = new жд(1, 1, true, false);
      frameBufferB = new жд(1, 1, true, false);
   }

   public static void renderBloomWithDirection(int var0, float var1, boolean var2, float var3) {
      if (!renderQueue.isEmpty()) {
         ЧЗ.ь(frameBufferA);
         ЧЗ.ь(frameBufferB);
         frameBufferA.bindFramebuffer(true);

         while (!renderQueue.isEmpty()) {
            ((VoicechatLoggerExtension)renderQueue.poll()).shutdown();
         }

         frameBufferA.unbindFramebuffer();
         frameBufferB.bindFramebuffer(true);
         field_Lsg7.bindProgram();
         field_Lsg7.setUniformFloatValues(uniformRadius1, (float)var0);
         field_Lsg7.setUniformFloatValues(uniformExposure1, var1);
         field_Lsg7.setUniformInts(uniformTextureIn1, 0);
         field_Lsg7.setUniformInts(uniformTextureToCheck1, 20);
         field_Lsg7.setUniformInts(uniformAvoidTexture1, var2 ? 1 : 0);
         FloatBuffer var4 = BufferUtils.createFloatBuffer(256);

         for (int var5 = 0; var5 <= var0; var5++) {
            var4.put(ShaderManager.gaussianWeight((float)var5, (float)(var0 / 2)));
         }

         var4.rewind();
         RenderSystem.uniformMatrix4fvAlt(field_Lsg7.getUniformLocation(uniformWeights1), var4);
         field_Lsg7.setUniformFloatValues(
            uniformTexelSize1, 1.0F / (float)西ж.getInstance().getMainWindow().getWidth(), 1.0F / (float)西ж.getInstance().getMainWindow().getHeight()
         );
         field_Lsg7.setUniformFloatValues(uniformDirection1, var3, 0.0F);
         GlStateManager.disableStencilTest();
         GlStateManager.blendFunc(1, 770);
         GL30.glAlphaFunc(516, alphaThreshold1);
         frameBufferA.bindFramebufferTexture();
         ShaderManager.initGroupOne();
         McContextHolder.mc.getFramebuffer().bindFramebuffer(false);
         GlStateManager.blendFunc(770, 771);
         field_Lsg7.setUniformFloatValues(uniformDirection1b, 0.0F, var3);
         frameBufferB.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit1a);
         frameBufferA.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit1b);
         ShaderManager.initGroupOne();
         field_Lsg7.unbindProgram();
         frameBufferB.unbindFramebuffer();
         GlStateManager.setActiveTexture(0);
         GlStateManager.enableBlend();
         McContextHolder.mc.getFramebuffer().bindFramebuffer(false);
      }
   }

   public static void addToRenderQueue(VoicechatLoggerExtension var0) {
      renderQueue.add(var0);
   }

   public static void renderBloom(int var0, float var1, boolean var2) {
      if (!renderQueue.isEmpty()) {
         ЧЗ.ь(frameBufferA);
         ЧЗ.ь(frameBufferB);
         frameBufferA.bindFramebuffer(true);

         while (!renderQueue.isEmpty()) {
            ((VoicechatLoggerExtension)renderQueue.poll()).shutdown();
         }

         frameBufferA.unbindFramebuffer();
         frameBufferB.bindFramebuffer(true);
         field_Lsg7.bindProgram();
         field_Lsg7.setUniformFloatValues(uniformRadius2, (float)var0);
         field_Lsg7.setUniformFloatValues(uniformExposure2, var1);
         field_Lsg7.setUniformInts(uniformTextureIn2, 0);
         field_Lsg7.setUniformInts(uniformTextureToCheck2, 20);
         field_Lsg7.setUniformInts(uniformAvoidTexture2, var2 ? 1 : 0);
         FloatBuffer var3 = BufferUtils.createFloatBuffer(256);

         for (int var4 = 0; var4 <= var0; var4++) {
            var3.put(ShaderManager.gaussianWeight((float)var4, (float)(var0 / 2)));
         }

         var3.rewind();
         RenderSystem.uniformMatrix4fvAlt(field_Lsg7.getUniformLocation(uniformWeights2), var3);
         field_Lsg7.setUniformFloatValues(
            uniformTexelSize2, 1.0F / (float)西ж.getInstance().getMainWindow().getWidth(), 1.0F / (float)西ж.getInstance().getMainWindow().getHeight()
         );
         field_Lsg7.setUniformFloatValues(uniformDirection2, 1.0F, 0.0F);
         GlStateManager.disableStencilTest();
         GlStateManager.blendFunc(1, 770);
         GL30.glAlphaFunc(516, alphaThreshold2);
         frameBufferA.bindFramebufferTexture();
         ShaderManager.initGroupOne();
         McContextHolder.mc.getFramebuffer().bindFramebuffer(false);
         GlStateManager.blendFunc(770, 771);
         field_Lsg7.setUniformFloatValues(uniformDirection2b, 0.0F, 1.0F);
         frameBufferB.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit2a);
         frameBufferA.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit2b);
         ShaderManager.initGroupOne();
         field_Lsg7.unbindProgram();
         frameBufferB.unbindFramebuffer();
         GlStateManager.setActiveTexture(0);
         GlStateManager.enableBlend();
         McContextHolder.mc.getFramebuffer().bindFramebuffer(false);
      }
   }

   public static void renderColoredBloom(int var0, float var1, boolean var2, int var3, float var4) {
      if (!renderQueue.isEmpty()) {
         ЧЗ.ь(frameBufferA);
         ЧЗ.ь(frameBufferB);
         frameBufferA.bindFramebuffer(true);

         while (!preRenderQueue.isEmpty()) {
            ((VoicechatLoggerExtension)preRenderQueue.poll()).shutdown();
         }

         frameBufferA.unbindFramebuffer();
         frameBufferB.bindFramebuffer(true);
         hBlurShader.bindProgram();
         hBlurShader.setUniformFloatValues(uniformRadius3, (float)var0);
         hBlurShader.setUniformFloatValues(uniformExposure3, var1);
         hBlurShader.setUniformInts(uniformTextureIn3, 0);
         hBlurShader.setUniformInts(uniformTextureToCheck3, 20);
         hBlurShader.setUniformInts(uniformAvoidTexture3, var2 ? 1 : 0);
         FloatBuffer var5 = BufferUtils.createFloatBuffer(256);

         for (int var6 = 0; var6 <= var0; var6++) {
            var5.put(ShaderManager.gaussianWeight((float)var6, (float)(var0 / 2)));
         }

         var5.rewind();
         RenderSystem.uniformMatrix4fvAlt(hBlurShader.getUniformLocation(uniformWeights3), var5);
         hBlurShader.setUniformFloatValues(
            uniformTexelSize3, 1.0F / (float)西ж.getInstance().getMainWindow().getWidth(), 1.0F / (float)西ж.getInstance().getMainWindow().getHeight()
         );
         hBlurShader.setUniformFloatValues(uniformDirection3, var4, 0.0F);
         float[] var7 = ColorUtil3.toFloatArray(var3);
         hBlurShader.setUniformFloatValues(uniformColor3, var7[0], var7[1], var7[2], var7[3]);
         GlStateManager.disableStencilTest();
         GlStateManager.blendFunc(1, 770);
         GL30.glAlphaFunc(516, alphaThreshold3);
         frameBufferA.bindFramebufferTexture();
         ShaderManager.initGroupOne();
         McContextHolder.mc.getFramebuffer().bindFramebuffer(false);
         GlStateManager.blendFunc(770, 771);
         hBlurShader.setUniformFloatValues(uniformDirection3b, 0.0F, var4);
         frameBufferB.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit3a);
         frameBufferA.bindFramebufferTexture();
         GL30.glActiveTexture(glTextureUnit3b);
         ShaderManager.initGroupOne();
         hBlurShader.unbindProgram();
         frameBufferB.unbindFramebuffer();
         GlStateManager.setActiveTexture(0);
         GlStateManager.enableBlend();
      }
   }
}
