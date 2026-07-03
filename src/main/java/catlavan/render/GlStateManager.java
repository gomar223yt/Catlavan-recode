package catlavan.render;

import catlavan.gui.clickgui.CharModsInputCallback;
import catlavan.lib.optifine.Config;
import catlavan.util.ActionBinding;
import catlavan.util.CapabilityFlagsSupplier;
import catlavan.util.CharModsCallbackHolder;
import catlavan.util.CharModsCallbackParam;
import catlavan.util.GlfwIntFunctionImpl;
import catlavan.util.GlfwUtil;
import catlavan.util.KeyCallbackHolder;
import catlavan.util.LockCounter;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.stream.IntStream;
import org.lwjgl.opengl.ARBCopyBuffer;
import org.lwjgl.opengl.ARBDrawBuffersBlend;
import org.lwjgl.opengl.ARBFramebufferObject;
import org.lwjgl.opengl.EXTFramebufferBlit;
import org.lwjgl.opengl.EXTFramebufferObject;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;
import org.lwjgl.opengl.GL14;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL31;
import org.lwjgl.opengl.GL42;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryUtil;
import sg.0с;
import sg._ч;
import sg.Ф8;
import sg.е3;
import sg.еи;
import sg.ес;
import sg.иц;
import sg.ъХ;
import sg.ыУ;

public class GlStateManager implements Consumer {
   static int drawFramebuffer = 1;
   static int readFramebuffer = 1;
   static ес framebufferMode;
   GlCharModsCallbackA blendState;
   GlUnpackAlignConfig fogState;
   GlCharModsCallbackB depthState;
   static TextureConfig colorState;
   static е3 alphaState;
   static boolean lightingEnabled = true;
   CharModsCallbackHolder lightState;
   static GlTexture2DConfig[] textureUnits;
   static int activeTextureUnit = 0;
   static boolean clientStateDisabled = false;
   float lastMultiTexX;
   float lastMultiTexY;
   static LockCounter blendFuncOverride;
   BlendState blendStateOverride;
   static GlfwKeyCallbackBlend stencilState;
   static CapabilityFlagsSupplier colorMaskState;
   static LockCounter alphaFuncState;
   ActionBinding scissorOverride;
   static GlfwIntFunctionImpl polygonOffsetState;
   static GlStateToggle colorMaterialDefaultState;
   static GlfwKeyCallbackDepth logicOpState;
   static KeyCallbackHolder colorMaterialState;
   static LockCounter scissorState;
   DepthTestState lineWidthState;
   static GlCullFaceConfig viewportState;
   boolean inRenderPass;
   static FloatBuffer matrixFloatBuffer;
   static int[] boundImageTextures;
   static boolean hasOpenGL31 = true;
   static int copyReadBuffer = 36662;
   static int copyWriteBuffer = 36663;
   static int arrayBuffer = 34962;
   static int staticDrawUsage = 35044;
   static boolean vboRegionsSupported = true;
   static int activeClientTexture = 33984;
   static GlStateToggle textures2dDefaultState;
   static GlStateToggle[] textureStates;
   CharModsInputCallback normalizeState;
   static FloatBuffer lightFloatBuffer;
   static int shadeModel = 7424;
   static RgbaColorSupplier rescaleNormalState;

   public static void bufferSubData(int var0, long var1, ByteBuffer var3) {
      GL15.glBufferSubData(var0, var1, var3);
   }

   public static void uniformMatrix4fv(int var0, boolean var1, FloatBuffer var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniformMatrix4fv(var0, var1, var2);
   }

   public static int method8231(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      return GL11.glGetTexLevelParameteri(var0, var1, var2);
   }

   public static void disableTexGen(RenderPhase var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      getTexGenState(var0).handler.disable();
   }

   public static void deleteBuffers(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL15.glDeleteBuffers(var0);
   }

   public static void pushBlend() {
      if (scissorState.unlock()) {
         applyLineWidthState(lineWidthState);
      }
   }

   public static void texSubImage2DLong(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, long var8) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int getProgrami(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetProgrami(var0, var1);
   }

   public static void bindImageTexture(int var0, int var1, int var2, boolean var3, int var4, int var5, int var6) {
      if (var0 >= 0 && var0 < boundImageTextures.length) {
         if (boundImageTextures[var0] == var1) {
            return;
         }

         boundImageTextures[var0] = var1;
      }

      GL42.glBindImageTexture(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void method2400(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform1i(var0, var1);
   }

   public static void enableVertexAttribArray(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glEnableVertexAttribArray(var0);
   }

   public static void translated(double var0, double var2, double var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glTranslated(var0, var2, var4);
   }

   public static void framebufferTexture2D(int var0, int var1, int var2, int var3, int var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            GL30.glFramebufferTexture2D(var0, var1, var2, var3, var4);
            break;
         case 2:
            ARBFramebufferObject.glFramebufferTexture2D(var0, var1, var2, var3, var4);
            break;
         case 3:
            EXTFramebufferObject.glFramebufferTexture2DEXT(var0, var1, var2, var3, var4);
      }
   }

   public static void fogi(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glFogi(var0, var1);
   }

   public static void clientActiveTexture(int var0) {
      if (var0 != activeClientTexture) {
         RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
         GL13.glClientActiveTexture(var0);
         activeClientTexture = var0;
      }
   }

   public static void translatef(float var0, float var1, float var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glTranslatef(var0, var1, var2);
   }

   public static int getReadFramebufferId() {
      return readFramebuffer;
   }

   public static void getTexImage(int var0, int var1, int var2, int var3, long var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glGetTexImage(var0, var1, var2, var3, var4);
   }

   public static void pushLineWidth(DepthTestState var0) {
      if (!scissorState.isLocked()) {
         applyLineWidth(lineWidthState);
         applyLineWidthState(var0);
         scissorState.lock();
      }
   }

   public static void initStateManager() {
      matrixFloatBuffer = (FloatBuffer)GlfwUtil.applyConsumer(MemoryUtil.memAllocFloat(16), var0 -> ыУ.untrack(MemoryUtil.memAddress(var0)));
      polygonOffsetState = new GlfwIntFunctionImpl();
      textures2dDefaultState = new GlStateToggle(2896);
      textureStates = IntStream.range(0, 8).mapToObj(var0 -> new GlStateToggle(16384 + var0)).toArray(GlStateToggle[]::new);
      colorMaterialState = new KeyCallbackHolder();
      stencilState = new GlfwKeyCallbackBlend();
      logicOpState = new GlfwKeyCallbackDepth();
      colorState = new TextureConfig();
      viewportState = new GlCullFaceConfig();
      blendState = new GlCharModsCallbackA();
      depthState = new GlCharModsCallbackB();
      normalizeState = new CharModsInputCallback();
      lightState = new CharModsCallbackHolder();
      fogState = new GlUnpackAlignConfig();
      lightFloatBuffer = _ч.createDirectFloatBuffer(4);
      textureUnits = IntStream.range(0, 32).mapToObj(var0 -> new GlTexture2DConfig()).toArray(GlTexture2DConfig[]::new);
      shadeModel = 7425;
      colorMaterialDefaultState = new GlStateToggle(32826);
      colorMaskState = new CapabilityFlagsSupplier();
      rescaleNormalState = new RgbaColorSupplier();
      alphaFuncState = new LockCounter();
      scissorOverride = new ActionBinding();
      blendFuncOverride = new LockCounter();
      blendStateOverride = new BlendState();
      scissorState = new LockCounter();
      lineWidthState = new DepthTestState();
      clientStateDisabled = false;
      activeClientTexture = 0;
      inRenderPass = false;
      lastMultiTexX = 0.0F;
      lastMultiTexY = 0.0F;
      lightingEnabled = true;
      boundImageTextures = new int[8];
   }

   public static void setShadeModel(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0 != shadeModel) {
         shadeModel = var0;
         GL11.glShadeModel(var0);
      }
   }

   public static void clear(int var0, boolean var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glClear(var0);
      if (var1) {
         getGlError();
      }
   }

   public static void lightfv(int var0, int var1, FloatBuffer var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glLightfv(var0, var1, var2);
   }

   public static void setupLightmap(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      clearDepth(33985);
      loadTexture();
      matrixMode(5890);
      loadIdentity();
      float var2 = 1.0F / (float)(var1 - 1);
      scalef(var2, var2, var2);
      matrixMode(5888);
      setActiveTexture(var0);
      texParameteri(3553, 10241, 9728);
      texParameteri(3553, 10240, 9728);
      texParameteri(3553, 10242, 10496);
      texParameteri(3553, 10243, 10496);
      drawArrays(8960, 8704, 34160);
      viewport(34165, 34168, 5890, 5890);
      bindBuffer(7681, 34168);
      clearDepth(33984);
   }

   public static void setupCubemapTexGen() {
      texGeni(RenderPhase.S, 9216);
      texGeni(RenderPhase.T, 9216);
      texGeni(RenderPhase.R, 9216);
      texGenfv(RenderPhase.S, 9474, createFloatBuffer(1.0F, 0.0F, 0.0F, 0.0F));
      texGenfv(RenderPhase.T, 9474, createFloatBuffer(0.0F, 1.0F, 0.0F, 0.0F));
      texGenfv(RenderPhase.R, 9474, createFloatBuffer(0.0F, 0.0F, 1.0F, 0.0F));
      enableTexGenCoord(RenderPhase.S);
      enableTexGenCoord(RenderPhase.T);
      enableTexGenCoord(RenderPhase.R);
   }

   public static int getActiveTextureUnit() {
      return 33984 + activeTextureUnit;
   }

   public static void copyTexSubImage2D(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL20.glCopyTexSubImage2D(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   public static void uniform3fv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform3fv(var0, var1);
   }

   public static void method9161(int[] var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);

      for (GlTexture2DConfig var4 : textureUnits) {
         for (int var8 : var0) {
            if (var4.кР == var8) {
               var4.кР = -1;
            }
         }
      }

      GL11.glDeleteTextures(var0);
   }

   public static void deleteTexture(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0 != 0) {
         for (int var1 = 0; var1 < boundImageTextures.length; var1++) {
            if (boundImageTextures[var1] == var0) {
               boundImageTextures[var1] = 0;
            }
         }

         GL11.glDeleteTextures(var0);

         for (GlTexture2DConfig var4 : textureUnits) {
            if (var4.кР == var0) {
               var4.кР = 0;
            }
         }
      }
   }

   public static void scalef(float var0, float var1, float var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glScalef(var0, var1, var2);
   }

   public static void popMatrix() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPopMatrix();
   }

   public static void rotatef(float var0, float var1, float var2, float var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glRotatef(var0, var1, var2, var3);
   }

   public static void vertexPointer(int var0, int var1, int var2, long var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glVertexPointer(var0, var1, var2, var3);
   }

   public static String initCapabilities(GLCapabilities var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThreadOrInitializing);
      Config.initRenderer();
      hasOpenGL31 = var0.OpenGL31;
      if (hasOpenGL31) {
         copyReadBuffer = 36662;
         copyWriteBuffer = 36663;
      } else {
         copyReadBuffer = 36662;
         copyWriteBuffer = 36663;
      }

      if (var0.OpenGL15) {
         arrayBuffer = 34962;
         staticDrawUsage = 35044;
      } else {
         arrayBuffer = 34962;
         staticDrawUsage = 35044;
      }

      boolean var1 = hasOpenGL31 || var0.GL_ARB_copy_buffer;
      boolean var2 = var0.OpenGL14;
      vboRegionsSupported = var1 && var2;
      if (!vboRegionsSupported) {
         ArrayList var3 = new ArrayList();
         if (!var1) {
            var3.add("OpenGL 1.3, ARB_copy_buffer");
         }

         if (!var2) {
            var3.add("OpenGL 1.4");
         }

         String var4 = "VboRegions not supported, missing: " + Config.listToString(var3);
         Config.log(var4);
         var3.add(var4);
      }

      if (var0.OpenGL30) {
         alphaState = е3.BASE;
      } else if (var0.GL_EXT_framebuffer_blit) {
         alphaState = е3.EXT;
      } else {
         alphaState = е3.NONE;
      }

      if (var0.OpenGL30) {
         framebufferMode = ес.BASE;
         еи.GL_FRAMEBUFFER = 36160;
         еи.GL_RENDERBUFFER = 36161;
         еи.GL_COLOR_ATTACHMENT0 = 36064;
         еи.GL_DEPTH_ATTACHMENT = 36096;
         еи.GL_FRAMEBUFFER_COMPLETE = 36053;
         еи.GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 36054;
         еи.GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 36055;
         еи.GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER = 36059;
         еи.GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER = 36060;
         return "OpenGL 3.0";
      } else if (var0.GL_ARB_framebuffer_object) {
         framebufferMode = ес.ARB;
         еи.GL_FRAMEBUFFER = 36160;
         еи.GL_RENDERBUFFER = 36161;
         еи.GL_COLOR_ATTACHMENT0 = 36064;
         еи.GL_DEPTH_ATTACHMENT = 36096;
         еи.GL_FRAMEBUFFER_COMPLETE = 36053;
         еи.GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 36055;
         еи.GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 36054;
         еи.GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER = 36059;
         еи.GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER = 36060;
         return "ARB_framebuffer_object extension";
      } else if (var0.GL_EXT_framebuffer_object) {
         framebufferMode = ес.EXT;
         еи.GL_FRAMEBUFFER = 36160;
         еи.GL_RENDERBUFFER = 36161;
         еи.GL_COLOR_ATTACHMENT0 = 36064;
         еи.GL_DEPTH_ATTACHMENT = 36096;
         еи.GL_FRAMEBUFFER_COMPLETE = 36053;
         еи.GL_FRAMEBUFFER_INCOMPLETE_MISSING_ATTACHMENT = 36055;
         еи.GL_FRAMEBUFFER_INCOMPLETE_ATTACHMENT = 36054;
         еи.GL_FRAMEBUFFER_INCOMPLETE_DRAW_BUFFER = 36059;
         еи.GL_FRAMEBUFFER_INCOMPLETE_READ_BUFFER = 36060;
         return "EXT_framebuffer_object extension";
      } else {
         throw new IllegalStateException("Could not initialize framebuffer support.");
      }
   }

   public static void fogDensity(float var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != colorState.кИ) {
         colorState.кИ = var0;
         GL11.glFogf(2915, var0);
      }
   }

   public static void useProgram(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUseProgram(var0);
   }

   public static void uniform2fv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform2fv(var0, var1);
   }

   public static void applyBlendState() {
      if (stencilState.glStateRef.enabled) {
         GL11.glEnable(3042);
      } else {
         GL11.glDisable(3042);
      }

      GL14.glBlendFuncSeparate(stencilState.pressState, stencilState.releaseState, stencilState.enabledState, stencilState.disabledState);
   }

   public static void fogfv(int var0, float[] var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glFogfv(var0, var1);
   }

   public static void loadIdentity() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glLoadIdentity();
   }

   public static int getInteger(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      return GL11.glGetInteger(var0);
   }

   public static void popAttrib() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPopAttrib();
   }

   public static void pushMatrix() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPushMatrix();
   }

   public static String getShaderInfoLog(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetShaderInfoLog(var0, var1);
   }

   public static void colorMaterial(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != colorMaterialState.keyCode || var1 != colorMaterialState.actionCode) {
         colorMaterialState.keyCode = var0;
         colorMaterialState.actionCode = var1;
         GL11.glColorMaterial(var0, var1);
      }
   }

   public static void compileShader(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glCompileShader(var0);
   }

   public static int getAttribLocation(int var0, CharSequence var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetAttribLocation(var0, var1);
   }

   public static void checkLighting() {
      if (lightingEnabled) {
         RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
         colorState.glTarget.enable();
      }
   }

   public static void stencilMask(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != lightState.stateId) {
         lightState.stateId = var0;
         GL11.glStencilMask(var0);
      }
   }

   public static void enableLighting() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      colorMaterialDefaultState.enable();
   }

   public static void disableLighting() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      blendState.stateToggleA.enable();
   }

   public static void texParameterf(int var0, int var1, float var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glTexParameterf(var0, var1, var2);
   }

   public static void vertexAttribPointer(int var0, int var1, int var2, boolean var3, int var4, long var5) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glVertexAttribPointer(var0, var1, var2, var3, var4, var5);
   }

   public static void bindFramebuffer(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0 == 36160) {
         if (drawFramebuffer == var1 && readFramebuffer == var1) {
            return;
         }

         drawFramebuffer = var1;
         readFramebuffer = var1;
      } else if (var0 == 36008) {
         if (drawFramebuffer == var1) {
            return;
         }

         drawFramebuffer = var1;
      }

      if (var0 == 36009) {
         if (readFramebuffer == var1) {
            return;
         }

         readFramebuffer = var1;
      }

      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            GL30.glBindFramebuffer(var0, var1);
            break;
         case 2:
            ARBFramebufferObject.glBindFramebuffer(var0, var1);
            break;
         case 3:
            EXTFramebufferObject.glBindFramebufferEXT(var0, var1);
      }
   }

   public static void enableAlphaTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      blendState.stateToggleA.disable();
   }

   public static void polygonOffset(float var0, float var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != blendState.ту || var1 != blendState.т西) {
         blendState.ту = var0;
         blendState.т西 = var1;
         GL11.glPolygonOffset(var0, var1);
      }
   }

   public static void disableScissor() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      fogState.glParam.disable();
   }

   public static void enableTexGen() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      depthState.stateToggle.disable();
   }

   public static void setLightingEnabled(boolean var0) {
      colorState.glTarget.setEnabled(var0);
   }

   public static void setupSunlight(0с var0, 0с var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      Ф8 var2 = new Ф8();
      var2.setIdentity();
      var2.mul(0с.YP.rotationDegrees(62.0F));
      var2.mul(0с.XP.rotationDegrees(185.5F));
      var2.mul(Ф8.makeScale(1.0F, -1.0F, 1.0F));
      var2.mul(0с.YP.rotationDegrees(-22.5F));
      var2.mul(0с.XP.rotationDegrees(135.0F));
      setupSunlightMatrix(var0, var1, var2);
   }

   public static void genTextures(IntBuffer var0) {
      GL11.glGenTextures(var0);
   }

   public static void blitFramebuffer(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.baseExtOrdinals[alphaState.ordinal()]) {
         case 1:
            GL30.glBlitFramebuffer(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
            break;
         case 2:
            EXTFramebufferBlit.glBlitFramebufferEXT(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9);
         case 3:
      }
   }

   public static void normalPointer(int var0, int var1, long var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glNormalPointer(var0, var1, var2);
   }

   public static void enableDepthTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      blendState.stateToggleB.enable();
   }

   public static void colorPointer(int var0, int var1, int var2, long var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glColorPointer(var0, var1, var2, var3);
   }

   public static int genFramebuffer() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            return GL30.glGenFramebuffers();
         case 2:
            return ARBFramebufferObject.glGenFramebuffers();
         case 3:
            return EXTFramebufferObject.glGenFramebuffersEXT();
         default:
            return -1;
      }
   }

   public static void method9709(int var0, int var1, int var2, int var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      иц.INSTANCE.кк = var0;
      иц.INSTANCE.кф = var1;
      иц.INSTANCE.кГ = var2;
      иц.INSTANCE.ка = var3;
      GL11.glViewport(var0, var1, var2, var3);
   }

   public static void readPixelsLong(int var0, int var1, int var2, int var3, int var4, int var5, long var6) {
      GL11.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static void setLightingFlagEnabled(boolean var0) {
      lightingEnabled = var0;
   }

   public static void texGenfv(RenderPhase var0, int var1, FloatBuffer var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glTexGenfv(getTexGenState(var0).index, var1, var2);
   }

   public static int genTexture() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      return GL15.glGenBuffers();
   }

   public static void uniformMatrix2fv(int var0, boolean var1, FloatBuffer var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniformMatrix2fv(var0, var1, var2);
   }

   public static void deleteShader(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glDeleteShader(var0);
   }

   public static void method5696(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != lightState.innerCallback.keycode || var0 != lightState.innerCallback.КЧ || var0 != lightState.innerCallback.modifiers) {
         lightState.innerCallback.keycode = var0;
         lightState.innerCallback.КЧ = var1;
         lightState.innerCallback.modifiers = var2;
         GL11.glStencilFunc(var0, var1, var2);
      }
   }

   public static void method6217(int var0, int var1, int var2, int var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL14.glBlendFuncSeparate(var0, var1, var2, var3);
   }

   public static int createShader(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glCreateShader(var0);
   }

   public static void pixelStorei(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glPixelStorei(var0, var1);
   }

   public static void loadTexture() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      textureUnits[activeTextureUnit].glTarget.enable();
   }

   public static void setActiveTexture(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0 != textureUnits[activeTextureUnit].кР) {
         textureUnits[activeTextureUnit].кР = var0;
         GL11.glBindTexture(3553, var0);
         if (SmartAnimationTracker.isSmartAnimationsActive()) {
            SmartAnimationTracker.markTileActive(var0);
         }
      }
   }

   public static void texGeni(RenderPhase var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      CharModsCallbackParam var2 = getTexGenState(var0);
      if (var1 != var2.stateId) {
         var2.stateId = var1;
         GL11.glTexGeni(var2.index, 9472, var1);
      }
   }

   public static void disableClientState() {
      clientStateDisabled = false;
   }

   public static int getDrawFramebufferId() {
      return drawFramebuffer;
   }

   public static String getString(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL11.glGetString(var0);
   }

   public static void multiTexCoord2f(int var0, float var1, float var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL13.glMultiTexCoord2f(var0, var1, var2);
      if (var0 == 33986) {
         lastMultiTexX = var1;
         lastMultiTexY = var2;
      }
   }

   public static void scissor(int var0, int var1, int var2, int var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (blendFuncOverride.isLocked()) {
         blendStateOverride.setFactors(var0, var1, var2, var3);
      } else if (var0 != stencilState.pressState
         || var1 != stencilState.releaseState
         || var2 != stencilState.enabledState
         || var3 != stencilState.disabledState) {
         stencilState.pressState = var0;
         stencilState.releaseState = var1;
         stencilState.enabledState = var2;
         stencilState.disabledState = var3;
         if (Config.isShaders()) {
            ShadersRender.uniformSpriteBounds.set(var0, var1, var2, var3);
         }

         method6217(var0, var1, var2, var3);
      }
   }

   public static void uniform1fv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform1fv(var0, var1);
   }

   public static void colorMask(boolean var0, boolean var1, boolean var2, boolean var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != colorMaskState.flag0 || var1 != colorMaskState.flag1 || var2 != colorMaskState.flag2 || var3 != colorMaskState.flag3) {
         colorMaskState.flag0 = var0;
         colorMaskState.flag1 = var1;
         colorMaskState.flag2 = var2;
         colorMaskState.flag3 = var3;
         GL11.glColorMask(var0, var1, var2, var3);
      }
   }

   public static void attachShader(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glAttachShader(var0, var1);
   }

   public static void enableAlphaTestState() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (alphaFuncState.isLocked()) {
         scissorOverride.enable();
      } else {
         polygonOffsetState.delegate.enable();
      }
   }

   public static void enableBlend() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (blendFuncOverride.isLocked()) {
         blendStateOverride.disable();
      } else {
         stencilState.glStateRef.disable();
      }
   }

   public static void enableTexture2d() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      colorMaterialDefaultState.disable();
   }

   public static void blendEquation(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL14.glBlendEquation(var0);
   }

   public static void depthFunc(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (var0 != logicOpState.action) {
         logicOpState.action = var0;
         GL11.glDepthFunc(var0);
      }
   }

   public static void bufferData(int var0, long var1, int var3) {
      GL15.glBufferData(var0, var1, var3);
   }

   public static void method1865(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL15.glBindBuffer(var0, var1);
   }

   public static void disableTexture2d() {
      GL11.glBindTexture(3553, textureUnits[activeTextureUnit].кР);
   }

   public static void stencilFunc(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != lightState.callbackId0 || var1 != lightState.callbackId1 || var2 != lightState.callbackId2) {
         lightState.callbackId0 = var0;
         lightState.callbackId1 = var1;
         lightState.callbackId2 = var2;
         GL11.glStencilOp(var0, var1, var2);
      }
   }

   public static int createProgram() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glCreateProgram();
   }

   public static void pushScissor(ActionBinding var0) {
      if (!alphaFuncState.isLocked()) {
         pushAndApplyScissor(scissorOverride);
         applyScissor(var0);
         alphaFuncState.lock();
      }
   }

   public static void polygonMode(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPolygonMode(var0, var1);
   }

   public static void enableClientState(int var0) {
      if (!clientStateDisabled) {
         RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
         GL11.glEnableClientState(var0);
      }
   }

   public static void disableBlend() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      colorMaterialState.handler.disable();
   }

   public static void disableDepthTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (scissorState.isLocked()) {
         lineWidthState.disable();
      } else {
         viewportState.glCapability.disable();
      }
   }

   public static void enableColorMaterial() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPushAttrib(8256);
   }

   public static void uniformMatrix3fv(int var0, boolean var1, FloatBuffer var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniformMatrix3fv(var0, var1, var2);
   }

   public static void deleteFramebuffer(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            GL30.glDeleteFramebuffers(var0);
            break;
         case 2:
            ARBFramebufferObject.glDeleteFramebuffers(var0);
            break;
         case 3:
            EXTFramebufferObject.glDeleteFramebuffersEXT(var0);
      }
   }

   public static void enableVertexAttribArrayAlt(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glEnableVertexAttribArray(var0);
   }

   public static void alphaFunc(int var0, float var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      if (alphaFuncState.isLocked()) {
         scissorOverride.setFunction(var0, var1);
      } else if (var0 != polygonOffsetState.keycode || var1 != polygonOffsetState.floatState) {
         polygonOffsetState.keycode = var0;
         polygonOffsetState.floatState = var1;
         GL11.glAlphaFunc(var0, var1);
      }
   }

   private static void bindBuffer(int var0, int var1) {
      drawArrays(8960, 34162, var0);
      drawArrays(8960, 34184, var1);
      drawArrays(8960, 34200, 770);
   }

   public static void method6297(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glDrawArrays(var0, var1, var2);
      if (Config.isShaders() && !inRenderPass) {
         int var3 = ShadersRender.programGbuffersHandWater.getType();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               ShadersRender.uniformBlendFunc.setInt(var4);
               GL11.glDrawArrays(var0, var1, var2);
            }

            ShadersRender.uniformBlendFunc.setInt(0);
         }
      }
   }

   public static void disableColorMaterial() {
      getFloatv(2983, matrixFloatBuffer);
      multMatrixfBuffer(matrixFloatBuffer);
      getFloatv(2982, matrixFloatBuffer);
      multMatrixfBuffer(matrixFloatBuffer);
   }

   public static void disableAlphaTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      drawArrays(8960, 8704, 8448);
      viewport(8448, 5890, 34168, 34166);
   }

   public static void depthMask(boolean var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != logicOpState.enabled) {
         logicOpState.enabled = var0;
         GL11.glDepthMask(var0);
      }
   }

   public static void enableClientStateMode() {
      clientStateDisabled = true;
   }

   public static void enableClient(int var0) {
      if (!clientStateDisabled) {
         RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
         GL11.glDisableClientState(var0);
      }
   }

   public static void shaderSource(int var0, CharSequence var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glShaderSource(var0, var1);
   }

   public static int getError() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      return GL11.glGenTextures();
   }

   public static void logicOp(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != colorState.bufferSize) {
         colorState.bufferSize = var0;
         fogi(2917, var0);
         if (Config.isShaders()) {
            ShadersRender.setFogModeIdent(var0);
         }
      }
   }

   public static void blendColor(float var0, float var1, float var2, float var3) {
      GL14.glBlendColor(var0, var1, var2, var3);
   }

   public static int getBoundTexture() {
      return textureUnits[activeTextureUnit].кР;
   }

   public static void method6000(int var0, int var1, int var2, int var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL20.glScissor(var0, var1, var2, var3);
   }

   public static void deleteProgram(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glDeleteProgram(var0);
   }

   public static void disableBlendIndex(int var0) {
      clear(var0, false);
   }

   public static void applyScissor(ActionBinding var0) {
      if (alphaFuncState.isLocked()) {
         scissorOverride.method9575(var0);
      } else {
         polygonOffsetState.delegate.setEnabled(var0.isEnabled());
         alphaFunc(var0.getFunctionId(), var0.getReferenceValue());
      }
   }

   public static void applyBlend(BlendState var0) {
      if (blendFuncOverride.isLocked()) {
         var0.copyFrom(blendStateOverride);
      } else {
         var0.set(stencilState.glStateRef.enabled, stencilState.pressState, stencilState.releaseState, stencilState.enabledState, stencilState.disabledState);
      }
   }

   public static boolean isFramebufferSupported() {
      return lightingEnabled;
   }

   public static void disableColorMaterialState() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      fogState.glParam.enable();
   }

   public static void uniform4fv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform4fv(var0, var1);
   }

   public static void matrixMode(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glMatrixMode(var0);
   }

   public static void disableLightingPush() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      depthState.stateToggle.enable();
   }

   public static void applyLineWidth(DepthTestState var0) {
      if (scissorState.isLocked()) {
         var0.method7527(lineWidthState);
      } else {
         var0.setState(viewportState.glCapability.enabled, viewportState.glFace);
      }
   }

   public static void texParameteri(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glTexParameteri(var0, var1, var2);
   }

   public static void disableTexGenRST() {
      disableTexGen(RenderPhase.S);
      disableTexGen(RenderPhase.T);
      disableTexGen(RenderPhase.R);
   }

   public static void activeTexture(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL13.glActiveTexture(var0);
   }

   public static void popBlend() {
      if (alphaFuncState.unlock()) {
         applyScissor(scissorOverride);
      }
   }

   public static void uniform2iv(int var0, IntBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform2iv(var0, var1);
   }

   public static void linkProgram(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glLinkProgram(var0);
   }

   public static void unbindTexture() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      textureUnits[activeTextureUnit].glTarget.disable();
   }

   public static boolean isLightingEnabled() {
      return alphaState != е3.NONE;
   }

   public static void blendFunc(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (blendFuncOverride.isLocked()) {
         blendStateOverride.setColorFactors(var0, var1);
      } else if (var0 != stencilState.pressState
         || var1 != stencilState.releaseState
         || var0 != stencilState.enabledState
         || var1 != stencilState.disabledState) {
         stencilState.pressState = var0;
         stencilState.releaseState = var1;
         stencilState.enabledState = var0;
         stencilState.disabledState = var1;
         if (Config.isShaders()) {
            ShadersRender.uniformSpriteBounds.set(var0, var1, var0, var1);
         }

         GL11.glBlendFunc(var0, var1);
      }
   }

   public static String getProgramInfoLog(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetProgramInfoLog(var0, var1);
   }

   public static void pushAndApplyBlend(BlendState var0) {
      if (blendFuncOverride.isLocked()) {
         blendStateOverride.copyFrom(var0);
      } else {
         stencilState.glStateRef.setEnabled(var0.isEnabled());
         if (!var0.isSeparateBlend()) {
            blendFunc(var0.getSrcFactor(), var0.getDstFactor());
         } else {
            scissor(var0.getSrcFactor(), var0.getDstFactor(), var0.getSrcAlpha(), var0.getDstAlpha());
         }
      }
   }

   public static void scaled(double var0, double var2, double var4) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glScaled(var0, var2, var4);
   }

   public static void lightModelfv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glLightModelfv(var0, var1);
   }

   public static void genTexturesArray(int[] var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glGenTextures(var0);
   }

   public static void disableTextures2dDefault() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      textures2dDefaultState.enable();
   }

   public static int getGlError() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL11.glGetError();
   }

   public static void checkTexture() {
      if (Config.isMainThread()) {
         int var0 = GL11.glGetInteger(34016);
         int var1 = GL11.glGetInteger(32873);
         int var2 = getActiveTextureUnit();
         int var3 = getFramebufferDepthTexture();
         if (var3 > 0 && (var0 != var2 || var1 != var3)) {
            Config.log("checkTexture: act: " + var2 + ", glAct: " + var0 + ", tex: " + var3 + ", glTex: " + var1);
         }
      }
   }

   public static void enableTextures2dDefault() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      textures2dDefaultState.disable();
   }

   public static void copyBufferSubData(int var0, int var1, long var2, long var4, long var6) {
      if (hasOpenGL31) {
         GL31.glCopyBufferSubData(var0, var1, var2, var4, var6);
      } else {
         ARBCopyBuffer.glCopyBufferSubData(var0, var1, var2, var4, var6);
      }
   }

   public static void uniform4iv(int var0, IntBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform4iv(var0, var1);
   }

   public static void multMatrixfBuffer(FloatBuffer var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glMultMatrixf(var0);
   }

   public static void readPixelsByteBuffer(int var0, int var1, int var2, int var3, int var4, int var5, ByteBuffer var6) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glReadPixels(var0, var1, var2, var3, var4, var5, var6);
   }

   public static int checkFramebufferStatus() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            if (GL30.glGetFramebufferAttachmentParameteri(36160, 36096, 36048) == 5890) {
               return GL30.glGetFramebufferAttachmentParameteri(36160, 36096, 36049);
            }
            break;
         case 2:
            if (ARBFramebufferObject.glGetFramebufferAttachmentParameteri(36160, 36096, 36048) == 5890) {
               return ARBFramebufferObject.glGetFramebufferAttachmentParameteri(36160, 36096, 36049);
            }
            break;
         case 3:
            if (EXTFramebufferObject.glGetFramebufferAttachmentParameteriEXT(36160, 36096, 36048) == 5890) {
               return EXTFramebufferObject.glGetFramebufferAttachmentParameteriEXT(36160, 36096, 36049);
            }
      }

      return 0;
   }

   public static void pushAndApplyScissor(ActionBinding var0) {
      if (alphaFuncState.isLocked()) {
         var0.method9575(scissorOverride);
      } else {
         var0.set(polygonOffsetState.delegate.enabled, polygonOffsetState.keycode, polygonOffsetState.floatState);
      }
   }

   public static void deleteTextures(IntBuffer var0) {
      ((Buffer)var0).rewind();

      while (var0.position() < var0.limit()) {
         int var1 = var0.get();
         deleteTexture(var1);
      }

      ((Buffer)var0).rewind();
   }

   public static void enableScissor() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      logicOpState.glStateRef.enable();
   }

   public static void texImage2DInt(int var0, int var1, int var2, int var3, int var4, int var5, int var6, int var7, IntBuffer var8) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glTexImage2D(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static void getFloatv(int var0, FloatBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glGetFloatv(var0, var1);
   }

   public static void enableNormalize() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      colorState.glTarget.disable();
   }

   public static void disableNormalize() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      rescaleNormalState.red = -1.0F;
      rescaleNormalState.green = -1.0F;
      rescaleNormalState.blue = -1.0F;
      rescaleNormalState.alpha = -1.0F;
   }

   public static int getFramebufferDepthTexture() {
      return textureUnits[activeTextureUnit].кР;
   }

   public static void pushAllAttrib() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPushAttrib(270336);
   }

   public static void popBlendState() {
      if (blendFuncOverride.unlock()) {
         pushAndApplyBlend(blendStateOverride);
      }
   }

   public static void fogStart(float var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 < 0.0F) {
         var0 = 0.0F;
      }

      if (var0 != colorState.scaleX) {
         colorState.scaleX = var0;
         GL11.glFogf(2914, var0);
         if (Config.isShaders()) {
            ShadersRender.setFogFloat(var0);
         }
      }
   }

   public static void clearStencil(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != depthState.param) {
         depthState.param = var0;
         GL11.glLogicOp(var0);
      }
   }

   public static void enableTexGenAll() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      blendState.stateToggleB.disable();
   }

   public static void disableTexGenAll() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (scissorState.isLocked()) {
         lineWidthState.enable();
      } else {
         viewportState.glCapability.enable();
      }
   }

   public static void setupSunlightSimple(0с var0, 0с var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      Ф8 var2 = new Ф8();
      var2.setIdentity();
      var2.mul(Ф8.makeScale(1.0F, -1.0F, 1.0F));
      var2.mul(0с.YP.rotationDegrees(-22.5F));
      var2.mul(0с.XP.rotationDegrees(135.0F));
      setupSunlightMatrix(var0, var1, var2);
   }

   public static void disableTextureUnit(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      textureStates[var0].enable();
   }

   public static void texCoordPointer(int var0, int var1, int var2, long var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glTexCoordPointer(var0, var1, var2, var3);
   }

   public static void pixelTransferf(int var0, float var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glPixelTransferf(var0, var1);
   }

   public static void applyLineWidthState(DepthTestState var0) {
      if (scissorState.isLocked()) {
         lineWidthState.method7527(var0);
      } else {
         viewportState.glCapability.setEnabled(var0.isEnabled());
         viewportState.glFace = var0.getDepthFunc();
      }
   }

   public static void uniform1iv(int var0, IntBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform1iv(var0, var1);
   }

   public static void setupSunlightMatrix(0с var0, 0с var1, Ф8 var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      pushMatrix();
      loadIdentity();
      disableTextureUnit(0);
      disableTextureUnit(1);
      ъХ var3 = new ъХ(var0);
      var3.transform(var2);
      lightfv(16384, 4611, createFloatBuffer(var3.getX(), var3.getY(), var3.getZ(), 0.0F));
      float var4 = 0.6F;
      lightfv(16384, 4609, createFloatBuffer(0.6F, 0.6F, 0.6F, 1.0F));
      lightfv(16384, 4608, createFloatBuffer(0.0F, 0.0F, 0.0F, 1.0F));
      lightfv(16384, 4610, createFloatBuffer(0.0F, 0.0F, 0.0F, 1.0F));
      ъХ var5 = new ъХ(var1);
      var5.transform(var2);
      lightfv(16385, 4611, createFloatBuffer(var5.getX(), var5.getY(), var5.getZ(), 0.0F));
      lightfv(16385, 4609, createFloatBuffer(0.6F, 0.6F, 0.6F, 1.0F));
      lightfv(16385, 4608, createFloatBuffer(0.0F, 0.0F, 0.0F, 1.0F));
      lightfv(16385, 4610, createFloatBuffer(0.0F, 0.0F, 0.0F, 1.0F));
      setShadeModel(7424);
      float var6 = 0.4F;
      lightModelfv(2899, createFloatBuffer(0.4F, 0.4F, 0.4F, 1.0F));
      popMatrix();
   }

   public static int getShaderi(int var0, int var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetShaderi(var0, var1);
   }

   private static FloatBuffer createFloatBuffer(float var0, float var1, float var2, float var3) {
      ((Buffer)lightFloatBuffer).clear();
      lightFloatBuffer.put(var0).put(var1).put(var2).put(var3);
      ((Buffer)lightFloatBuffer).flip();
      return lightFloatBuffer;
   }

   public static void clearColor(float var0, float var1, float var2, float var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glClearColor(var0, var1, var2, var3);
   }

   public static void fogEnd(float var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != colorState.scaleY) {
         colorState.scaleY = var0;
         GL11.glFogf(2916, var0);
      }
   }

   public static void ortho(double var0, double var2, double var4, double var6, double var8, double var10) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glOrtho(var0, var2, var4, var6, var8, var10);
   }

   private static void bindTexture(int var0, int var1) {
      drawArrays(8960, 34161, var0);
      drawArrays(8960, 34176, var1);
      drawArrays(8960, 34192, 768);
   }

   public static void drawArrays(int var0, int var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glTexEnvi(var0, var1, var2);
   }

   private static CharModsCallbackParam getTexGenState(RenderPhase var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      switch (GlExtensionOrdinalMap.glTypeOrdinals[var0.ordinal()]) {
         case 1:
            return normalizeState.handler0;
         case 2:
            return normalizeState.handler1;
         case 3:
            return normalizeState.handler2;
         case 4:
            return normalizeState.handler3;
         default:
            return normalizeState.handler0;
      }
   }

   public static boolean isBlendEnabled() {
      return colorState.glTarget.enabled;
   }

   public static void applyBlendState(BlendState var0) {
      if (!blendFuncOverride.isLocked()) {
         applyBlend(blendStateOverride);
         pushAndApplyBlend(var0);
         blendFuncOverride.lock();
      }
   }

   public static int getUniformLocation(int var0, CharSequence var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      return GL20.glGetUniformLocation(var0, var1);
   }

   public static void disableStencilTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (blendFuncOverride.isLocked()) {
         blendStateOverride.enable();
      } else {
         stencilState.glStateRef.enable();
      }
   }

   public static void uniform3iv(IntBuffer var0) {
      GL11.glCallLists(var0);
      if (Config.isShaders() && !inRenderPass) {
         int var1 = ShadersRender.programGbuffersHandWater.getType();
         if (var1 > 1) {
            for (int var2 = 1; var2 < var1; var2++) {
               ShadersRender.uniformBlendFunc.setInt(var2);
               GL11.glCallLists(var0);
            }

            ShadersRender.uniformBlendFunc.setInt(0);
         }
      }
   }

   public static void enableTexGenCoord(RenderPhase var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      getTexGenState(var0).handler.enable();
   }

   public static void enableStencilTest() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      drawArrays(8960, 8704, 34160);
      bindTexture(7681, 34168);
   }

   public static void color4f(float var0, float var1, float var2, float var3) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (var0 != rescaleNormalState.red || var1 != rescaleNormalState.green || var2 != rescaleNormalState.blue || var3 != rescaleNormalState.alpha) {
         rescaleNormalState.red = var0;
         rescaleNormalState.green = var1;
         rescaleNormalState.blue = var2;
         rescaleNormalState.alpha = var3;
         GL11.glColor4f(var0, var1, var2, var3);
      }
   }

   public static void resetColor() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      colorMaterialState.handler.enable();
   }

   private static void viewport(int var0, int var1, int var2, int var3) {
      drawArrays(8960, 34161, var0);
      drawArrays(8960, 34176, var1);
      drawArrays(8960, 34192, 768);
      drawArrays(8960, 34177, var2);
      drawArrays(8960, 34193, 768);
      drawArrays(8960, 34178, var3);
      drawArrays(8960, 34194, 770);
   }

   public static void mulMatrix(Ф8 var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      var0.write(matrixFloatBuffer);
      ((Buffer)matrixFloatBuffer).rewind();
      multMatrixfBuffer(matrixFloatBuffer);
   }

   public static int checkFramebufferStatus2(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      switch (GlExtensionOrdinalMap.arbExtOrdinals[framebufferMode.ordinal()]) {
         case 1:
            return GL30.glCheckFramebufferStatus(var0);
         case 2:
            return ARBFramebufferObject.glCheckFramebufferStatus(var0);
         case 3:
            return EXTFramebufferObject.glCheckFramebufferStatusEXT(var0);
         default:
            return -1;
      }
   }

   public static void lineWidth(float var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glLineWidth(var0);
   }

   public static void uniform3ivLoc(int var0, IntBuffer var1) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL20.glUniform3iv(var0, var1);
   }

   public static void enableLogicOp() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      clearDepth(33985);
      unbindTexture();
      clearDepth(33984);
   }

   public static void disableLogicOp() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (alphaFuncState.isLocked()) {
         scissorOverride.disable();
      } else {
         polygonOffsetState.delegate.disable();
      }
   }

   public static void clearDepth(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      if (activeTextureUnit != var0 - 33984) {
         activeTextureUnit = var0 - 33984;
         activeTexture(var0);
      }
   }

   public static void enablePolygonOffset(int var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glClearStencil(var0);
   }

   public static void disablePolygonOffset() {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      logicOpState.glStateRef.disable();
   }

   public static void applyBlendArray(BlendState[] var0) {
      if (var0 != null) {
         for (int var1 = 0; var1 < var0.length; var1++) {
            BlendState var2 = var0[var1];
            if (var2 != null) {
               if (var2.isEnabled()) {
                  GL30.glEnablei(3042, var1);
               } else {
                  GL30.glDisablei(3042, var1);
               }

               ARBDrawBuffersBlend.glBlendFuncSeparateiARB(var1, var2.getSrcFactor(), var2.getDstFactor(), var2.getSrcAlpha(), var2.getDstAlpha());
            }
         }
      }
   }

   public static void clearDepthDouble(double var0) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL11.glClearDepth(var0);
   }

   public static void bufferDataByte(int var0, ByteBuffer var1, int var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderOrGameThread);
      GL15.glBufferData(var0, var1, var2);
   }

   public static void normal3f(float var0, float var1, float var2) {
      RenderSystem.assertOnRenderThread(RenderSystem::isOnRenderThread);
      GL11.glNormal3f(var0, var1, var2);
   }

   public static void multiDrawArrays(int var0, IntBuffer var1, IntBuffer var2) {
      GL14.glMultiDrawArrays(var0, var1, var2);
      if (Config.isShaders() && !inRenderPass) {
         int var3 = ShadersRender.programGbuffersHandWater.getType();
         if (var3 > 1) {
            for (int var4 = 1; var4 < var3; var4++) {
               ShadersRender.uniformBlendFunc.setInt(var4);
               GL14.glMultiDrawArrays(var0, var1, var2);
            }

            ShadersRender.uniformBlendFunc.setInt(0);
         }
      }
   }

   static {
      тБ = 0;
      тВ = 0;
      т8 = 0;
      т弟 = 0;
      тб = 0;
   }
}
