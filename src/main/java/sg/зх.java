package sg;

import java.lang.constant.Constable;

public class зх implements Constable, Comparable {
   оЮ line;
   ЯФ texture = В诶.NO_TEXTURE;
   Ья diffuseLighting;
   нс target;
   ЯТ shadeModel;
   西必 transparency = В诶.NO_TRANSPARENCY;
   1Ж alpha;
   ИO depthTest;
   мй cull;
   юO lightmap;
   д0 overlay;
   Щ西 fog;
   Та layer;
   тэ texturing;
   ъЮ writeMask;

   public зх line(оЮ var1) {
      this.line = var1;
      return this;
   }

   public зх texture(ЯФ var1) {
      this.texture = var1;
      return this;
   }

   public зх diffuseLighting(Ья var1) {
      this.diffuseLighting = var1;
      return this;
   }

   public зх target(нс var1) {
      this.target = var1;
      return this;
   }

   public зх shadeModel(ЯТ var1) {
      this.shadeModel = var1;
      return this;
   }

   public Ш func_230173_a_(Би var1) {
      return new Ш(
         this.texture,
         this.transparency,
         this.diffuseLighting,
         this.shadeModel,
         this.alpha,
         this.depthTest,
         this.cull,
         this.lightmap,
         this.overlay,
         this.fog,
         this.layer,
         this.target,
         this.texturing,
         this.writeMask,
         this.line,
         var1
      );
   }

   public зх cull(мй var1) {
      this.cull = var1;
      return this;
   }

   public зх alpha(1Ж var1) {
      this.alpha = var1;
      return this;
   }

   public зх lightmap(юO var1) {
      this.lightmap = var1;
      return this;
   }

   private зх() {
      this.diffuseLighting = В诶.DIFFUSE_LIGHTING_DISABLED;
      this.shadeModel = В诶.SHADE_DISABLED;
      this.alpha = В诶.ZERO_ALPHA;
      this.depthTest = В诶.DEPTH_LEQUAL;
      this.cull = В诶.CULL_ENABLED;
      this.lightmap = В诶.LIGHTMAP_DISABLED;
      this.overlay = В诶.OVERLAY_DISABLED;
      this.fog = В诶.FOG;
      this.layer = В诶.NO_LAYERING;
      this.target = В诶.MAIN_TARGET;
      this.texturing = В诶.DEFAULT_TEXTURING;
      this.writeMask = В诶.COLOR_DEPTH_WRITE;
      this.line = В诶.DEFAULT_LINE;
   }

   public зх fog(Щ西 var1) {
      this.fog = var1;
      return this;
   }

   public зх layer(Та var1) {
      this.layer = var1;
      return this;
   }

   public зх texturing(тэ var1) {
      this.texturing = var1;
      return this;
   }

   public зх writeMask(ъЮ var1) {
      this.writeMask = var1;
      return this;
   }

   public зх depthTest(ИO var1) {
      this.depthTest = var1;
      return this;
   }

   public зх transparency(西必 var1) {
      this.transparency = var1;
      return this;
   }

   public Ш build(boolean var1) {
      return this.func_230173_a_(var1 ? Би.AFFECTS_OUTLINE : Би.NONE);
   }

   public зх overlay(д0 var1) {
      this.overlay = var1;
      return this;
   }
}
