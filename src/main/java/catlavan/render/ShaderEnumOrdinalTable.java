package catlavan.render;

import java.lang.constant.Constable;
import sg.Рр;
import sg.Ъ7;
import sg.рЕ;

// $VF: synthetic class
class ShaderEnumOrdinalTable implements Constable, Comparable {
   int[] SHADER_PASS_ORDINALS;
   int[] TEXTURE_TYPE_ORDINALS;
   int[] SHADER_OPTION_ORDINALS;

   public static void method5603() {
      SHADER_PASS_ORDINALS = new int[Рр.values().length];
      SHADER_PASS_ORDINALS[Рр.GBUFFERS.ordinal()] = 1;
      SHADER_PASS_ORDINALS[Рр.SHADOWCOMP.ordinal()] = 2;
      SHADER_PASS_ORDINALS[Рр.PREPARE.ordinal()] = 3;
      SHADER_PASS_ORDINALS[Рр.DEFERRED.ordinal()] = 4;
      SHADER_PASS_ORDINALS[Рр.COMPOSITE.ordinal()] = 5;
      SHADER_PASS_ORDINALS[Рр.SHADOW.ordinal()] = 6;
      TEXTURE_TYPE_ORDINALS = new int[Ъ7.values().length];
      TEXTURE_TYPE_ORDINALS[Ъ7.TEXTURE_1D.ordinal()] = 1;
      TEXTURE_TYPE_ORDINALS[Ъ7.TEXTURE_2D.ordinal()] = 2;
      TEXTURE_TYPE_ORDINALS[Ъ7.TEXTURE_3D.ordinal()] = 3;
      TEXTURE_TYPE_ORDINALS[Ъ7.TEXTURE_RECTANGLE.ordinal()] = 4;
      SHADER_OPTION_ORDINALS = new int[рЕ.values().length];
      SHADER_OPTION_ORDINALS[рЕ.ANTIALIASING.ordinal()] = 1;
      SHADER_OPTION_ORDINALS[рЕ.NORMAL_MAP.ordinal()] = 2;
      SHADER_OPTION_ORDINALS[рЕ.SPECULAR_MAP.ordinal()] = 3;
      SHADER_OPTION_ORDINALS[рЕ.RENDER_RES_MUL.ordinal()] = 4;
      SHADER_OPTION_ORDINALS[рЕ.SHADOW_RES_MUL.ordinal()] = 5;
      SHADER_OPTION_ORDINALS[рЕ.HAND_DEPTH_MUL.ordinal()] = 6;
      SHADER_OPTION_ORDINALS[рЕ.CLOUD_SHADOW.ordinal()] = 7;
      SHADER_OPTION_ORDINALS[рЕ.OLD_HAND_LIGHT.ordinal()] = 8;
      SHADER_OPTION_ORDINALS[рЕ.OLD_LIGHTING.ordinal()] = 9;
      SHADER_OPTION_ORDINALS[рЕ.SHADER_PACK.ordinal()] = 10;
      SHADER_OPTION_ORDINALS[рЕ.TWEAK_BLOCK_DAMAGE.ordinal()] = 11;
      SHADER_OPTION_ORDINALS[рЕ.SHADOW_CLIP_FRUSTRUM.ordinal()] = 12;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MIN_FIL_B.ordinal()] = 13;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MIN_FIL_N.ordinal()] = 14;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MIN_FIL_S.ordinal()] = 15;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MAG_FIL_B.ordinal()] = 16;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MAG_FIL_N.ordinal()] = 17;
      SHADER_OPTION_ORDINALS[рЕ.TEX_MAG_FIL_S.ordinal()] = 18;
   }
}
