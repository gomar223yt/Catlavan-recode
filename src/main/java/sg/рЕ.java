package sg;

import java.lang.constant.Constable;

public enum рЕ implements Constable, Comparable {
   static рЕ[] $VALUES = new рЕ[]{
      рЕ.ANTIALIASING,
      рЕ.NORMAL_MAP,
      рЕ.SPECULAR_MAP,
      рЕ.RENDER_RES_MUL,
      рЕ.SHADOW_RES_MUL,
      рЕ.HAND_DEPTH_MUL,
      рЕ.CLOUD_SHADOW,
      рЕ.OLD_HAND_LIGHT,
      рЕ.OLD_LIGHTING,
      рЕ.SHADER_PACK,
      рЕ.TWEAK_BLOCK_DAMAGE,
      рЕ.SHADOW_CLIP_FRUSTRUM,
      рЕ.TEX_MIN_FIL_B,
      рЕ.TEX_MIN_FIL_N,
      рЕ.TEX_MIN_FIL_S,
      рЕ.TEX_MAG_FIL_B,
      рЕ.TEX_MAG_FIL_N,
      рЕ.TEX_MAG_FIL_S
   };
   String Фэ = null;
   String ФБ = null;
   String ФВ = null;
   рЕ ANTIALIASING;
   рЕ NORMAL_MAP;
   рЕ SPECULAR_MAP;
   рЕ RENDER_RES_MUL;
   рЕ SHADOW_RES_MUL;
   рЕ HAND_DEPTH_MUL;
   рЕ CLOUD_SHADOW;
   рЕ OLD_HAND_LIGHT;
   рЕ OLD_LIGHTING;
   рЕ SHADER_PACK;
   рЕ TWEAK_BLOCK_DAMAGE;
   рЕ SHADOW_CLIP_FRUSTRUM;
   рЕ TEX_MIN_FIL_B;
   рЕ TEX_MIN_FIL_N;
   рЕ TEX_MIN_FIL_S;
   рЕ TEX_MAG_FIL_B;
   рЕ TEX_MAG_FIL_N;
   рЕ TEX_MAG_FIL_S;

   private рЕ(String var3, String var4, String var5) {
      this.Фэ = var3;
      this.ФБ = var4;
      this.ФВ = var5;
   }

   public String ЧЯ() {
      return this.Фэ;
   }

   public String Ч8() {
      return this.ФБ;
   }

   public String ЧЮ() {
      return this.ФВ;
   }

   public static void ЧРщ() {
      ANTIALIASING = new рЕ("of.options.shaders.ANTIALIASING", "antialiasingLevel", "0");
      NORMAL_MAP = new рЕ("of.options.shaders.NORMAL_MAP", "normalMapEnabled", "true");
      SPECULAR_MAP = new рЕ("of.options.shaders.SPECULAR_MAP", "specularMapEnabled", "true");
      RENDER_RES_MUL = new рЕ("of.options.shaders.RENDER_RES_MUL", "renderResMul", "1.0");
      SHADOW_RES_MUL = new рЕ("of.options.shaders.SHADOW_RES_MUL", "shadowResMul", "1.0");
      HAND_DEPTH_MUL = new рЕ("of.options.shaders.HAND_DEPTH_MUL", "handDepthMul", "0.125");
      CLOUD_SHADOW = new рЕ("of.options.shaders.CLOUD_SHADOW", "cloudShadow", "true");
      OLD_HAND_LIGHT = new рЕ("of.options.shaders.OLD_HAND_LIGHT", "oldHandLight", "default");
      OLD_LIGHTING = new рЕ("of.options.shaders.OLD_LIGHTING", "oldLighting", "default");
      SHADER_PACK = new рЕ("of.options.shaders.SHADER_PACK", "shaderPack", "");
      TWEAK_BLOCK_DAMAGE = new рЕ("of.options.shaders.TWEAK_BLOCK_DAMAGE", "tweakBlockDamage", "false");
      SHADOW_CLIP_FRUSTRUM = new рЕ("of.options.shaders.SHADOW_CLIP_FRUSTRUM", "shadowClipFrustrum", "true");
      TEX_MIN_FIL_B = new рЕ("of.options.shaders.TEX_MIN_FIL_B", "TexMinFilB", "0");
      TEX_MIN_FIL_N = new рЕ("of.options.shaders.TEX_MIN_FIL_N", "TexMinFilN", "0");
      TEX_MIN_FIL_S = new рЕ("of.options.shaders.TEX_MIN_FIL_S", "TexMinFilS", "0");
      TEX_MAG_FIL_B = new рЕ("of.options.shaders.TEX_MAG_FIL_B", "TexMagFilB", "0");
      TEX_MAG_FIL_N = new рЕ("of.options.shaders.TEX_MAG_FIL_N", "TexMagFilN", "0");
      TEX_MAG_FIL_S = new рЕ("of.options.shaders.TEX_MAG_FIL_S", "TexMagFilS", "0");
      $VALUES = $values();
   }
}
