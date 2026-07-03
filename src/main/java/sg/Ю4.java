package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;

public abstract class Ю4 implements Supplier {
   Codec field_237188_a_;
   йщ DIRT;
   йщ GRASS_BLOCK;
   йщ PODZOL;
   йщ GRAVEL;
   йщ STONE;
   йщ COARSE_DIRT;
   йщ SAND;
   йщ RED_SAND;
   йщ WHITE_TERRACOTTA;
   йщ MYCELIUM;
   йщ field_237192_q_;
   йщ NETHERRACK;
   йщ END_STONE;
   йщ field_237193_t_;
   йщ field_237194_u_;
   йщ field_237195_v_;
   йщ field_237196_w_;
   йщ field_237197_x_;
   йщ field_237198_y_;
   йщ field_237199_z_;
   а7 PODZOL_DIRT_GRAVEL_CONFIG;
   а7 GRAVEL_CONFIG;
   а7 GRASS_DIRT_GRAVEL_CONFIG;
   а7 STONE_STONE_GRAVEL_CONFIG;
   а7 CORASE_DIRT_DIRT_GRAVEL_CONFIG;
   а7 SAND_SAND_GRAVEL_CONFIG;
   а7 GRASS_DIRT_SAND_CONFIG;
   а7 SAND_CONFIG;
   а7 RED_SAND_WHITE_TERRACOTTA_GRAVEL_CONFIG;
   а7 MYCELIUM_DIRT_GRAVEL_CONFIG;
   а7 NETHERRACK_CONFIG;
   а7 field_237184_N_;
   а7 END_STONE_CONFIG;
   а7 field_237185_P_;
   а7 field_237186_Q_;
   а7 field_237187_R_;
   Ю4 DEFAULT;
   Ю4 MOUNTAIN;
   Ю4 SHATTERED_SAVANNA;
   Ю4 GRAVELLY_MOUNTAIN;
   Ю4 GIANT_TREE_TAIGA;
   Ю4 SWAMP;
   Ю4 BADLANDS;
   Ю4 WOODED_BADLANDS;
   Ю4 ERODED_BADLANDS;
   Ю4 FROZEN_OCEAN;
   Ю4 NETHER;
   Ю4 field_237189_ad_;
   Ю4 field_237190_ae_;
   Ю4 field_237191_af_;
   Ю4 NOPE;

   private static Ю4 register(String var0, Ю4 var1) {
      return (Ю4)2У.register(2У.SURFACE_BUILDER, var0, var1);
   }

   public Codec func_237202_d_() {
      return this.field_237188_a_;
   }

   public static void вЦБ() {
      DIRT = Рщ.DIRT.getDefaultState();
      GRASS_BLOCK = Рщ.GRASS_BLOCK.getDefaultState();
      PODZOL = Рщ.PODZOL.getDefaultState();
      GRAVEL = Рщ.GRAVEL.getDefaultState();
      STONE = Рщ.STONE.getDefaultState();
      COARSE_DIRT = Рщ.COARSE_DIRT.getDefaultState();
      SAND = Рщ.SAND.getDefaultState();
      RED_SAND = Рщ.RED_SAND.getDefaultState();
      WHITE_TERRACOTTA = Рщ.WHITE_TERRACOTTA.getDefaultState();
      MYCELIUM = Рщ.MYCELIUM.getDefaultState();
      field_237192_q_ = Рщ.SOUL_SAND.getDefaultState();
      NETHERRACK = Рщ.NETHERRACK.getDefaultState();
      END_STONE = Рщ.END_STONE.getDefaultState();
      field_237193_t_ = Рщ.CRIMSON_NYLIUM.getDefaultState();
      field_237194_u_ = Рщ.WARPED_NYLIUM.getDefaultState();
      field_237195_v_ = Рщ.NETHER_WART_BLOCK.getDefaultState();
      field_237196_w_ = Рщ.WARPED_WART_BLOCK.getDefaultState();
      field_237197_x_ = Рщ.BLACKSTONE.getDefaultState();
      field_237198_y_ = Рщ.BASALT.getDefaultState();
      field_237199_z_ = Рщ.MAGMA_BLOCK.getDefaultState();
      PODZOL_DIRT_GRAVEL_CONFIG = new а7(PODZOL, DIRT, GRAVEL);
      GRAVEL_CONFIG = new а7(GRAVEL, GRAVEL, GRAVEL);
      GRASS_DIRT_GRAVEL_CONFIG = new а7(GRASS_BLOCK, DIRT, GRAVEL);
      STONE_STONE_GRAVEL_CONFIG = new а7(STONE, STONE, GRAVEL);
      CORASE_DIRT_DIRT_GRAVEL_CONFIG = new а7(COARSE_DIRT, DIRT, GRAVEL);
      SAND_SAND_GRAVEL_CONFIG = new а7(SAND, SAND, GRAVEL);
      GRASS_DIRT_SAND_CONFIG = new а7(GRASS_BLOCK, DIRT, SAND);
      SAND_CONFIG = new а7(SAND, SAND, SAND);
      RED_SAND_WHITE_TERRACOTTA_GRAVEL_CONFIG = new а7(RED_SAND, WHITE_TERRACOTTA, GRAVEL);
      MYCELIUM_DIRT_GRAVEL_CONFIG = new а7(MYCELIUM, DIRT, GRAVEL);
      NETHERRACK_CONFIG = new а7(NETHERRACK, NETHERRACK, NETHERRACK);
      field_237184_N_ = new а7(field_237192_q_, field_237192_q_, field_237192_q_);
      END_STONE_CONFIG = new а7(END_STONE, END_STONE, END_STONE);
      field_237185_P_ = new а7(field_237193_t_, NETHERRACK, field_237195_v_);
      field_237186_Q_ = new а7(field_237194_u_, NETHERRACK, field_237196_w_);
      field_237187_R_ = new а7(field_237197_x_, field_237198_y_, field_237199_z_);
      DEFAULT = register("default", new Й9(а7.field_237203_a_));
      MOUNTAIN = register("mountain", new 8п(а7.field_237203_a_));
      SHATTERED_SAVANNA = register("shattered_savanna", new жO(а7.field_237203_a_));
      GRAVELLY_MOUNTAIN = register("gravelly_mountain", new лл(а7.field_237203_a_));
      GIANT_TREE_TAIGA = register("giant_tree_taiga", new Ф0(а7.field_237203_a_));
      SWAMP = register("swamp", new 诶Е(а7.field_237203_a_));
      BADLANDS = register("badlands", new Ъж(а7.field_237203_a_));
      WOODED_BADLANDS = register("wooded_badlands", new ЩЭ(а7.field_237203_a_));
      ERODED_BADLANDS = register("eroded_badlands", new лР(а7.field_237203_a_));
      FROZEN_OCEAN = register("frozen_ocean", new АI(а7.field_237203_a_));
      NETHER = register("nether", new дз(а7.field_237203_a_));
      field_237189_ad_ = register("nether_forest", new нО(а7.field_237203_a_));
      field_237190_ae_ = register("soul_sand_valley", new рЮ(а7.field_237203_a_));
      field_237191_af_ = register("basalt_deltas", new Йщ(а7.field_237203_a_));
      NOPE = register("nope", new н2(а7.field_237203_a_));
   }

   public void setSeed(long var1) {
   }

   public Ю4(Codec var1) {
      this.field_237188_a_ = var1.fieldOf("config").xmap(this::func_242929_a, ф5::getConfig).codec();
   }

   public abstract void buildSurface(
      Random var1, чы var2, 1У var3, int var4, int var5, int var6, double var7, йщ var9, йщ var10, int var11, long var12, 西Т var14
   );

   public ф5 func_242929_a(西Т var1) {
      return new ф5(this, var1);
   }
}
