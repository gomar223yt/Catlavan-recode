package sg;

import catlavan.render.EmissiveTextureManager;
import catlavan.render.MatrixStack;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.function.Function;

public class АЗ implements Function {
   Map renderers = Maps.newHashMap();
   ЖБ fixedRenderBuffer = new ЖБ(256);
   бщ fontRenderer;
   Вг world;
   П诶 renderInfo;
   static ев tileEntityRendered;
   АЗ instance;
   цЩ textureManager;
   фУ cameraHitResult;

   private АЗ() {
      this.register(ЮЮ.SIGN, new Ищ(this));
      this.register(ЮЮ.MOB_SPAWNER, new 西ч(this));
      this.register(ЮЮ.PISTON, new РО(this));
      this.register(ЮЮ.CHEST, new Фы(this));
      this.register(ЮЮ.ENDER_CHEST, new Фы(this));
      this.register(ЮЮ.TRAPPED_CHEST, new Фы(this));
      this.register(ЮЮ.ENCHANTING_TABLE, new ге(this));
      this.register(ЮЮ.LECTERN, new 66(this));
      this.register(ЮЮ.END_PORTAL, new хl(this));
      this.register(ЮЮ.END_GATEWAY, new Км(this));
      this.register(ЮЮ.BEACON, new 必и(this));
      this.register(ЮЮ.SKULL, new БТ(this));
      this.register(ЮЮ.BANNER, new 8ц(this));
      this.register(ЮЮ.STRUCTURE_BLOCK, new дю(this));
      this.register(ЮЮ.SHULKER_BOX, new АЖ(new ОВ(), this));
      this.register(ЮЮ.BED, new кг(this));
      this.register(ЮЮ.CONDUIT, new Н弟(this));
      this.register(ЮЮ.BELL, new цб(this));
      this.register(ЮЮ.CAMPFIRE, new 衣Ь(this));
   }

   public бщ getFontRenderer() {
      return this.fontRenderer;
   }

   private void register(ЮЮ var1, 衣Б var2) {
      this.renderers.put(var1, var2);
   }

   public void setWorld(Вг var1) {
      this.world = var1;
      if (var1 == null) {
         this.renderInfo = null;
      }
   }

   public static void ГТЫ() {
      instance = new АЗ();
   }

   public void prepare(Вг var1, цЩ var2, бщ var3, П诶 var4, фУ var5) {
      if (this.world != var1) {
         this.setWorld(var1);
      }

      this.textureManager = var2;
      this.renderInfo = var4;
      this.fontRenderer = var3;
      this.cameraHitResult = var5;
   }

   private static void runCrashReportable(ев var0, Runnable var1) {
      var1.run();
   }

   public synchronized void setSpecialRendererInternal(ЮЮ var1, 衣Б var2) {
      this.renderers.put(var1, var2);
   }

   public 衣Б getRenderer(ЮЮ var1) {
      return (衣Б)this.renderers.get(var1);
   }

   public void renderTileEntity(ев var1, float var2, MatrixStack var3, ЫК var4) {
      if (Ды.copyCentered(var1.getPos()).isWithinDistanceOf(this.renderInfo.getProjectedView(), var1.getMaxRenderDistanceSquared())) {
         衣Б var5 = this.getRenderer(var1);
         if (var5 != null && var1.hasWorld() && var1.getType().isValidBlock(var1.getBlockState().getBlock())) {
            runCrashReportable(var1, () -> render(var5, var1, var2, var3, var4));
         }
      }
   }

   public 衣Б getRenderer(ев var1) {
      return (衣Б)this.renderers.get(var1.getType());
   }

   private static void render(衣Б var0, ев var1, float var2, MatrixStack var3, ЫК var4) {
      Вг var5 = var1.getWorld();
      int var6;
      if (var5 != null) {
         var6 = Б弟.getCombinedLight(var5, var1.getPos());
      } else {
         var6 = 15728880;
      }

      tileEntityRendered = var1;
      if (EmissiveTextureManager.isEmissiveEnabled()) {
         EmissiveTextureManager.pushRenderDepth();
      }

      var0.render(var1, var2, var3, var4, var6, Ощ.NO_OVERLAY);
      if (EmissiveTextureManager.isEmissiveEnabled()) {
         if (EmissiveTextureManager.hasEmissiveSprite()) {
            EmissiveTextureManager.beginEmissivePass();
            var0.render(var1, var2, var3, var4, 4Щ.MAX_BRIGHTNESS, Ощ.NO_OVERLAY);
            EmissiveTextureManager.clear();
         }

         EmissiveTextureManager.endEmissivePass();
      }

      tileEntityRendered = null;
   }

   public boolean renderItem(ев var1, MatrixStack var2, ЫК var3, int var4, int var5) {
      衣Б var6 = this.getRenderer(var1);
      if (var6 == null) {
         return true;
      } else {
         runCrashReportable(var1, () -> {
            tileEntityRendered = var1;
            var6.render(var1, 0.0F, var2, var3, var4, var5);
            tileEntityRendered = null;
         });
         return false;
      }
   }
}
