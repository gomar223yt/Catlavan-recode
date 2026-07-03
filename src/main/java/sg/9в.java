package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import java.util.Optional;
import java.util.function.Predicate;

public class 9в {
   boolean chunkBorderEnabled;
   Шь chunkBorder;
   Нт field_229018_q_;
   иб pathfinding = new иб();
   Шь water;
   Шь heightMap;
   Шь collisionBox;
   Шь neighborsUpdate;
   Йя cave;
   тК structure;
   Шь light;
   Шь worldGenAttempts;
   Шь solidFace;
   Шь field_217740_l;
   Рп field_239371_m_;
   Бщ field_239372_n_;
   必О field_229017_n_;
   弟у field_222927_n;
   OЦ field_217742_n;

   public boolean toggleChunkBorders() {
      this.chunkBorderEnabled = !this.chunkBorderEnabled;
      return this.chunkBorderEnabled;
   }

   public void render(MatrixStack var1, _щ var2, double var3, double var5, double var7) {
      if (this.chunkBorderEnabled && !西ж.getInstance().isReducedDebug()) {
         this.chunkBorder.render(var1, var2, var3, var5, var7);
      }

      this.field_229018_q_.render(var1, var2, var3, var5, var7);
   }

   public static void renderBox(
      double var0, double var2, double var4, double var6, double var8, double var10, float var12, float var13, float var14, float var15
   ) {
      Я3 var16 = Я3.getInstance();
      ЖБ var17 = var16.getBuffer();
      var17.begin(5, лМ.POSITION_COLOR);
      Б弟.addChainedFilledBoxVertices(var17, var0, var2, var4, var6, var8, var10, var12, var13, var14, var15);
      var16.draw();
   }

   public void clear() {
      this.pathfinding.clear();
      this.water.clear();
      this.chunkBorder.clear();
      this.heightMap.clear();
      this.collisionBox.clear();
      this.neighborsUpdate.clear();
      this.cave.clear();
      this.structure.clear();
      this.light.clear();
      this.worldGenAttempts.clear();
      this.solidFace.clear();
      this.field_217740_l.clear();
      this.field_239371_m_.clear();
      this.field_239372_n_.clear();
      this.field_229017_n_.clear();
      this.field_222927_n.clear();
      this.field_217742_n.clear();
      this.field_229018_q_.clear();
   }

   public static void renderBox(цМ var0, float var1, float var2, float var3, float var4, float var5) {
      П诶 var6 = 西ж.getInstance().gameRenderer.getActiveRenderInfo();
      if (var6.isValid()) {
         Ды var7 = var6.getProjectedView().inverse();
         эл var8 = new эл(var0).offset(var7).grow((double)var1);
         renderBox(var8, var2, var3, var4, var5);
      }
   }

   public static Optional getTargetEntity(ЪЮ var0, int var1) {
      if (var0 == null) {
         return Optional.empty();
      } else {
         Ды var2 = var0.getEyePosition(1.0F);
         Ды var3 = var0.getLook(1.0F).scale((double)var1);
         Ды var4 = var2.add(var3);
         эл var5 = var0.getBoundingBox().expand(var3).grow(1.0);
         int var6 = var1 * var1;
         Predicate var7 = var0x -> !var0x.isSpectator() && var0x.canBeCollidedWith();
         пк var8 = Хя.rayTraceEntities(var0, var2, var4, var5, var7, (double)var6);
         if (var8 == null) {
            return Optional.empty();
         } else {
            return var2.squareDistanceTo(var8.getHitVec()) > (double)var6 ? Optional.empty() : Optional.of(var8.getEntity());
         }
      }
   }

   public static void renderText(String var0, double var1, double var3, double var5, int var7) {
      renderText(var0, var1, var3, var5, var7, 0.02F);
   }

   public static void renderText(String var0, double var1, double var3, double var5, int var7, float var8) {
      renderText(var0, var1, var3, var5, var7, var8, true, 0.0F, false);
   }

   public static void renderText(String var0, double var1, double var3, double var5, int var7, float var8, boolean var9, float var10, boolean var11) {
      西ж var12 = 西ж.getInstance();
      П诶 var13 = var12.gameRenderer.getActiveRenderInfo();
      if (var13.isValid() && var12.getRenderManager().options != null) {
         бщ var14 = var12.fontRenderer;
         double var15 = var13.getProjectedView().x;
         double var17 = var13.getProjectedView().y;
         double var19 = var13.getProjectedView().z;
         RenderSystem.disableDepthMask();
         RenderSystem.translate3f((float)(var1 - var15), (float)(var3 - var17) + 0.07F, (float)(var5 - var19));
         RenderSystem.rotate3f(0.0F, 1.0F, 0.0F);
         RenderSystem.uniformSampler(new Ф8(var13.getRotation()));
         RenderSystem.scale3f(var8, -var8, var8);
         RenderSystem.disableScissorTest();
         if (var11) {
            RenderSystem.enableLineSmooth();
         } else {
            RenderSystem.enableScissor();
         }

         RenderSystem.setLineSmooth(true);
         RenderSystem.scale3f(-1.0F, 1.0F, 1.0F);
         float var21 = var9 ? (float)(-var14.getStringWidth(var0)) / 2.0F : 0.0F;
         var21 -= var10 / var8;
         RenderSystem.clearBuffer();
         _щ var22 = ЫК.getImpl(Я3.getInstance().getBuffer());
         var14.renderString(var0, var21, 0.0F, var7, false, АЫ.identity().getMatrix(), var22, var11, 0, 15728880);
         var22.finish();
         RenderSystem.clearColor(1.0F, 1.0F, 1.0F, 1.0F);
         RenderSystem.enableScissor();
         RenderSystem.disablePolygonOffset();
      }
   }

   public static void renderText(String var0, int var1, int var2, int var3, int var4) {
      renderText(var0, (double)var1 + 0.5, (double)var2 + 0.5, (double)var3 + 0.5, var4);
   }

   public static void renderBox(цМ var0, цМ var1, float var2, float var3, float var4, float var5) {
      П诶 var6 = 西ж.getInstance().gameRenderer.getActiveRenderInfo();
      if (var6.isValid()) {
         Ды var7 = var6.getProjectedView().inverse();
         эл var8 = new эл(var0, var1).offset(var7);
         renderBox(var8, var2, var3, var4, var5);
      }
   }

   public _в/* $VF was: 9в*/(西ж var1) {
      this.water = new 4С(var1);
      this.chunkBorder = new ТТ(var1);
      this.heightMap = new ъм(var1);
      this.collisionBox = new бl(var1);
      this.neighborsUpdate = new ИВ(var1);
      this.cave = new Йя();
      this.structure = new тК(var1);
      this.light = new 西ъ(var1);
      this.worldGenAttempts = new 4Ш();
      this.solidFace = new 1Ф(var1);
      this.field_217740_l = new 1西(var1);
      this.field_239371_m_ = new Рп(var1);
      this.field_239372_n_ = new Бщ();
      this.field_229017_n_ = new 必О(var1);
      this.field_222927_n = new 弟у(var1);
      this.field_217742_n = new OЦ(var1);
      this.field_229018_q_ = new Нт();
   }

   public static void renderBox(эл var0, float var1, float var2, float var3, float var4) {
      renderBox(var0.minX, var0.minY, var0.minZ, var0.maxX, var0.maxY, var0.maxZ, var1, var2, var3, var4);
   }
}
