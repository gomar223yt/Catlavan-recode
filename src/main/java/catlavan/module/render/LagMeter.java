package catlavan.module.render;

import catlavan.lib.optifine.Config;
import catlavan.render.GlStateManager;
import catlavan.render.MatrixStack;
import catlavan.util.MemoryStatsTracker;
import catlavan.util.NanoTimer;
import java.util.function.Supplier;
import org.lwjgl.opengl.GL11;
import sg.ЖБ;
import sg.Пш;
import sg.Эъ;
import sg.Я3;
import sg.лМ;
import sg.щ6;
import sg.西ж;

public class LagMeter implements Supplier {
   static щ6 gameSettings;
   static 西ж mc;
   long[] frameTimings;
   int frameIndex;
   boolean[] lagFlags;
   long[] tickTimings;
   long[] renderTimings;
   long[] worldTimings;
   long[] guiTimings;
   long[] entityTimings;
   long[] particleTimings;
   long[] chunkTimings;
   long field_J;
   static boolean active = false;
   NanoTimer frameProfiler;
   NanoTimer chunkProfiler;
   NanoTimer particleProfiler;
   NanoTimer entityProfiler;
   NanoTimer guiProfiler;
   NanoTimer worldProfiler;
   NanoTimer renderProfiler;
   static long lastFrameTime = -1L;
   static Эъ profiler;

   public static void render(MatrixStack var0, int var1) {
      if (gameSettings != null && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
         long var2 = System.nanoTime();
         GlStateManager.disableBlendIndex(256);
         GlStateManager.matrixMode(5889);
         GlStateManager.pushMatrix();
         int var4 = mc.getMainWindow().getFramebufferWidth();
         int var5 = mc.getMainWindow().getFramebufferHeight();
         GlStateManager.resetColor();
         GlStateManager.loadIdentity();
         GlStateManager.ortho(0.0, (double)var4, (double)var5, 0.0, 1000.0, 3000.0);
         GlStateManager.matrixMode(5888);
         GlStateManager.pushMatrix();
         GlStateManager.loadIdentity();
         GlStateManager.translatef(0.0F, 0.0F, -2000.0F);
         GL11.glLineWidth(1.0F);
         GlStateManager.unbindTexture();
         Я3 var6 = Я3.getInstance();
         ЖБ var7 = var6.getBuffer();
         var7.begin(1, лМ.POSITION_COLOR);

         for (int var8 = 0; var8 < frameTimings.length; var8++) {
            int var9 = (var8 - frameIndex & frameTimings.length - 1) * 100 / frameTimings.length;
            var9 += 155;
            float var10 = (float)var5;
            long var11 = 0L;
            if (lagFlags[var8]) {
               drawBarColumn(var8, frameTimings[var8], var9, var9 / 2, 0, var10, var7);
            } else {
               drawBarColumn(var8, frameTimings[var8], var9, var9, var9, var10, var7);
               var10 -= (float)drawBarColumn(var8, tickTimings[var8], var9 / 2, var9 / 2, var9 / 2, var10, var7);
               var10 -= (float)drawBarColumn(var8, renderTimings[var8], 0, var9, 0, var10, var7);
               var10 -= (float)drawBarColumn(var8, worldTimings[var8], var9, var9, 0, var10, var7);
               var10 -= (float)drawBarColumn(var8, guiTimings[var8], var9, 0, 0, var10, var7);
               var10 -= (float)drawBarColumn(var8, entityTimings[var8], var9, 0, var9, var10, var7);
               var10 -= (float)drawBarColumn(var8, particleTimings[var8], 0, 0, var9, var10, var7);
               float var13 = var10 - (float)drawBarColumn(var8, chunkTimings[var8], 0, var9, var9, var10, var7);
            }
         }

         drawBarRange(0, frameTimings.length, 33333333L, 196, 196, 196, (float)var5, var7);
         drawBarRange(0, frameTimings.length, 16666666L, 196, 196, 196, (float)var5, var7);
         var6.draw();
         GlStateManager.loadTexture();
         int var20 = var5 - 80;
         int var22 = var5 - 160;
         String var29 = Config.isShowFrameTime() ? "33" : "30";
         String var30 = Config.isShowFrameTime() ? "17" : "60";
         mc.fontRenderer.drawString(var0, var29, 2.0F, (float)(var22 + 1), -8947849);
         mc.fontRenderer.drawString(var0, var29, 1.0F, (float)var22, -3881788);
         mc.fontRenderer.drawString(var0, var30, 2.0F, (float)(var20 + 1), -8947849);
         mc.fontRenderer.drawString(var0, var30, 1.0F, (float)var20, -3881788);
         GlStateManager.matrixMode(5889);
         GlStateManager.popMatrix();
         GlStateManager.matrixMode(5888);
         GlStateManager.popMatrix();
         GlStateManager.loadTexture();
         float var12 = 1.0F - (float)((double)(System.currentTimeMillis() - MemoryStatsTracker.getLastGcTime()) / 1000.0);
         var12 = Config.clampFloat(var12, 0.0F, 1.0F);
         int var32 = (int)(170.0F + var12 * 85.0F);
         int var14 = (int)(100.0F + var12 * 55.0F);
         int var15 = (int)(10.0F + var12 * 10.0F);
         int var16 = var32 << 16 | var14 << 8 | var15;
         int var17 = 512 / var1 + 2;
         int var18 = var5 / var1 - 8;
         Пш var19 = mc.ingameGUI;
         Пш.fill(var0, var17 - 1, var18 - 1, var17 + 50, var18 + 10, -1605349296);
         mc.fontRenderer.drawString(var0, " " + MemoryStatsTracker.getPeakAllocRateMb() + " MB/s", (float)var17, (float)var18, var16);
         field_J = System.nanoTime() - var2;
      }
   }

   public static void reset() {
      active = false;
      frameProfiler = new NanoTimer();
      chunkProfiler = new NanoTimer();
      particleProfiler = new NanoTimer();
      entityProfiler = new NanoTimer();
      guiProfiler = new NanoTimer();
      worldProfiler = new NanoTimer();
      renderProfiler = new NanoTimer();
      frameTimings = new long[512];
      chunkTimings = new long[512];
      particleTimings = new long[512];
      entityTimings = new long[512];
      guiTimings = new long[512];
      worldTimings = new long[512];
      renderTimings = new long[512];
      tickTimings = new long[512];
      lagFlags = new boolean[512];
      frameIndex = 0;
      lastFrameTime = -1L;
      field_J = 0L;
   }

   private static long drawBarRange(int var0, int var1, long var2, int var4, int var5, int var6, float var7, ЖБ var8) {
      long var9 = var2 / 200000L;
      if (var9 < 3L) {
         return 0L;
      } else {
         var8.pos((double)((float)var0 + 0.5F), (double)(var7 - (float)var9 + 0.5F), 0.0).color(var4, var5, var6, 255).endVertex();
         var8.pos((double)((float)var1 + 0.5F), (double)(var7 - (float)var9 + 0.5F), 0.0).color(var4, var5, var6, 255).endVertex();
         return var9;
      }
   }

   public static void update() {
      if (mc == null) {
         mc = 西ж.getInstance();
         gameSettings = mc.gameSettings;
         profiler = mc.getProfiler();
      }

      if (gameSettings.showDebugInfo && (gameSettings.ofLagometer || gameSettings.showLagometer)) {
         active = true;
         long var0 = System.nanoTime();
         if (lastFrameTime == -1L) {
            lastFrameTime = var0;
         } else {
            int var2 = frameIndex & frameTimings.length - 1;
            frameIndex++;
            boolean var3 = MemoryStatsTracker.isGcOccurred();
            frameTimings[var2] = var0 - lastFrameTime - field_J;
            chunkTimings[var2] = frameProfiler.accumulatedTime;
            particleTimings[var2] = chunkProfiler.accumulatedTime;
            entityTimings[var2] = particleProfiler.accumulatedTime;
            guiTimings[var2] = entityProfiler.accumulatedTime;
            worldTimings[var2] = guiProfiler.accumulatedTime;
            renderTimings[var2] = worldProfiler.accumulatedTime;
            tickTimings[var2] = renderProfiler.accumulatedTime;
            lagFlags[var2] = var3;
            frameProfiler.reset();
            chunkProfiler.reset();
            guiProfiler.reset();
            entityProfiler.reset();
            particleProfiler.reset();
            worldProfiler.reset();
            renderProfiler.reset();
            lastFrameTime = System.nanoTime();
         }
      } else {
         active = false;
         lastFrameTime = -1L;
      }
   }

   public static boolean isActive() {
      return active;
   }

   private static long drawBarColumn(int var0, long var1, int var3, int var4, int var5, float var6, ЖБ var7) {
      long var8 = var1 / 200000L;
      if (var8 < 3L) {
         return 0L;
      } else {
         var7.pos((double)((float)var0 + 0.5F), (double)(var6 - (float)var8 + 0.5F), 0.0).color(var3, var4, var5, 255).endVertex();
         var7.pos((double)((float)var0 + 0.5F), (double)(var6 + 0.5F), 0.0).color(var3, var4, var5, 255).endVertex();
         return var8;
      }
   }
}
