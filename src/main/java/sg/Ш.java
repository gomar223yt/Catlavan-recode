package sg;

import catlavan.util.HashUtil;
import com.google.common.collect.ImmutableList;
import java.lang.constant.Constable;

public final class Ш implements Constable, Comparable {
   ЯФ texture;
   西必 transparency;
   Ья diffuseLighting;
   ЯТ shadowModel;
   1Ж alpha;
   ИO depthTest;
   мй cull;
   юO lightmap;
   д0 overlay;
   Щ西 fog;
   Та layer;
   нс target;
   тэ texturing;
   ъЮ writeMask;
   оЮ line;
   Би field_230171_p_;
   ImmutableList renderStates;

   private Ш(
      ЯФ var1, 西必 var2, Ья var3, ЯТ var4, 1Ж var5, ИO var6, мй var7, юO var8, д0 var9, Щ西 var10, Та var11, нс var12, тэ var13, ъЮ var14, оЮ var15, Би var16
   ) {
      this.texture = var1;
      this.transparency = var2;
      this.diffuseLighting = var3;
      this.shadowModel = var4;
      this.alpha = var5;
      this.depthTest = var6;
      this.cull = var7;
      this.lightmap = var8;
      this.overlay = var9;
      this.fog = var10;
      this.layer = var11;
      this.target = var12;
      this.texturing = var13;
      this.writeMask = var14;
      this.line = var15;
      this.field_230171_p_ = var16;
      this.renderStates = ImmutableList.of(
         this.texture,
         this.transparency,
         this.diffuseLighting,
         this.shadowModel,
         this.alpha,
         this.depthTest,
         this.cull,
         this.lightmap,
         this.overlay,
         this.fog,
         this.layer,
         this.target,
         new В诶[]{this.texturing, this.writeMask, this.line}
      );
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Ш var2 = (Ш)var1;
         return this.field_230171_p_ == var2.field_230171_p_ && this.renderStates.equals(var2.renderStates);
      } else {
         return false;
      }
   }

   public static зх getBuilder() {
      return new зх();
   }

   @Override
   public int hashCode() {
      return HashUtil.method1508(this.renderStates, this.field_230171_p_);
   }

   public зх getCopyBuilder() {
      зх var1 = new зх();
      var1.texture(this.texture);
      var1.transparency(this.transparency);
      var1.diffuseLighting(this.diffuseLighting);
      var1.shadeModel(this.shadowModel);
      var1.alpha(this.alpha);
      var1.depthTest(this.depthTest);
      var1.cull(this.cull);
      var1.lightmap(this.lightmap);
      var1.overlay(this.overlay);
      var1.fog(this.fog);
      var1.layer(this.layer);
      var1.target(this.target);
      var1.texturing(this.texturing);
      var1.writeMask(this.writeMask);
      var1.line(this.line);
      return var1;
   }

   @Override
   public String toString() {
      return "CompositeState[" + this.renderStates + ", outlineProperty=" + this.field_230171_p_ + "]";
   }
}
