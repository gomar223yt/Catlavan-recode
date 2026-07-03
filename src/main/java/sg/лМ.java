package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.ShaderVertexFormatExtensions;
import com.google.common.collect.ImmutableList;

public class лМ implements Runnable {
   лп POSITION_3F;
   лп COLOR_4UB;
   лп TEX_2F;
   лп TEX_2S;
   лп TEX_2SB;
   лп NORMAL_3B;
   лп PADDING_1B;
   К衣 BLOCK;
   К衣 ENTITY;
   К衣 BLOCK_VANILLA;
   К衣 BLOCK_SHADERS;
   int BLOCK_VANILLA_SIZE;
   int BLOCK_SHADERS_SIZE;
   К衣 ENTITY_VANILLA;
   К衣 ENTITY_SHADERS;
   int ENTITY_VANILLA_SIZE;
   int ENTITY_SHADERS_SIZE;
   К衣 PARTICLE_POSITION_TEX_COLOR_LMAP;
   К衣 POSITION;
   К衣 POSITION_COLOR;
   К衣 POSITION_COLOR_LIGHTMAP;
   К衣 POSITION_TEX;
   К衣 POSITION_COLOR_TEX;
   К衣 POSITION_TEX_COLOR;
   К衣 POSITION_COLOR_TEX_LIGHTMAP;
   К衣 POSITION_TEX_LIGHTMAP_COLOR;
   К衣 POSITION_TEX_COLOR_NORMAL;

   public static void _8/* $VF was: 28*/() {
      POSITION_3F = new лп(0, уй.FLOAT, Же.POSITION, 3);
      COLOR_4UB = new лп(0, уй.UBYTE, Же.COLOR, 4);
      TEX_2F = new лп(0, уй.FLOAT, Же.UV, 2);
      TEX_2S = new лп(1, уй.SHORT, Же.UV, 2);
      TEX_2SB = new лп(2, уй.SHORT, Же.UV, 2);
      NORMAL_3B = new лп(0, уй.BYTE, Же.NORMAL, 3);
      PADDING_1B = new лп(0, уй.BYTE, Же.PADDING, 1);
      BLOCK = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).add(TEX_2F).add(TEX_2SB).add(NORMAL_3B).add(PADDING_1B).build());
      ENTITY = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).add(TEX_2F).add(TEX_2S).add(TEX_2SB).add(NORMAL_3B).add(PADDING_1B).build());
      BLOCK_VANILLA = BLOCK.duplicate();
      BLOCK_SHADERS = ShaderVertexFormatExtensions.method4560(BLOCK_VANILLA);
      BLOCK_VANILLA_SIZE = BLOCK_VANILLA.getSize();
      BLOCK_SHADERS_SIZE = BLOCK_SHADERS.getSize();
      ENTITY_VANILLA = ENTITY.duplicate();
      ENTITY_SHADERS = ShaderVertexFormatExtensions.addShadersElements(ENTITY_VANILLA);
      ENTITY_VANILLA_SIZE = ENTITY_VANILLA.getSize();
      ENTITY_SHADERS_SIZE = ENTITY_SHADERS.getSize();
      PARTICLE_POSITION_TEX_COLOR_LMAP = new К衣(ImmutableList.builder().add(POSITION_3F).add(TEX_2F).add(COLOR_4UB).add(TEX_2SB).build());
      POSITION = new К衣(ImmutableList.builder().add(POSITION_3F).build());
      POSITION_COLOR = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).build());
      POSITION_COLOR_LIGHTMAP = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).add(TEX_2SB).build());
      POSITION_TEX = new К衣(ImmutableList.builder().add(POSITION_3F).add(TEX_2F).build());
      POSITION_COLOR_TEX = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).add(TEX_2F).build());
      POSITION_TEX_COLOR = new К衣(ImmutableList.builder().add(POSITION_3F).add(TEX_2F).add(COLOR_4UB).build());
      POSITION_COLOR_TEX_LIGHTMAP = new К衣(ImmutableList.builder().add(POSITION_3F).add(COLOR_4UB).add(TEX_2F).add(TEX_2SB).build());
      POSITION_TEX_LIGHTMAP_COLOR = new К衣(ImmutableList.builder().add(POSITION_3F).add(TEX_2F).add(TEX_2SB).add(COLOR_4UB).build());
      POSITION_TEX_COLOR_NORMAL = new К衣(ImmutableList.builder().add(POSITION_3F).add(TEX_2F).add(COLOR_4UB).add(NORMAL_3B).add(PADDING_1B).build());
      POSITION_3F.setName("POSITION_3F");
      COLOR_4UB.setName("COLOR_4UB");
      TEX_2F.setName("TEX_2F");
      TEX_2S.setName("TEX_2S");
      TEX_2SB.setName("TEX_2SB");
      NORMAL_3B.setName("NORMAL_3B");
      PADDING_1B.setName("PADDING_1B");
      BLOCK.setName("BLOCK");
      ENTITY.setName("ENTITY");
      BLOCK_SHADERS.setName("BLOCK_SHADERS");
      ENTITY_SHADERS.setName("ENTITY_SHADERS");
      PARTICLE_POSITION_TEX_COLOR_LMAP.setName("PARTICLE_POSITION_TEX_COLOR_LMAP");
      POSITION.setName("POSITION");
      POSITION_COLOR.setName("POSITION_COLOR");
      POSITION_COLOR_LIGHTMAP.setName("POSITION_COLOR_LIGHTMAP");
      POSITION_TEX.setName("POSITION_TEX");
      POSITION_COLOR_TEX.setName("POSITION_COLOR_TEX");
      POSITION_TEX_COLOR.setName("POSITION_TEX_COLOR");
      POSITION_COLOR_TEX_LIGHTMAP.setName("POSITION_COLOR_TEX_LIGHTMAP");
      POSITION_TEX_LIGHTMAP_COLOR.setName("POSITION_TEX_LIGHTMAP_COLOR");
      POSITION_TEX_COLOR_NORMAL.setName("POSITION_TEX_COLOR_NORMAL");
   }

   public static void updateVertexFormats() {
      if (Config.isShaders()) {
         BLOCK.copyFrom(BLOCK_SHADERS);
         ENTITY.copyFrom(ENTITY_SHADERS);
      } else {
         BLOCK.copyFrom(BLOCK_VANILLA);
         ENTITY.copyFrom(ENTITY_VANILLA);
      }
   }
}
