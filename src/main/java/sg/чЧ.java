package sg;

public class чЧ implements Ж弟 {
   ф5 field_244169_a;
   ф5 field_244170_b;
   ф5 field_244171_c;
   ф5 field_244172_d;
   ф5 field_244173_e;
   ф5 field_244174_f;
   ф5 field_244175_g;
   ф5 field_244176_h;
   ф5 field_244177_i;
   ф5 field_244178_j;
   ф5 field_244179_k;
   ф5 field_244180_l;
   ф5 field_244181_m;
   ф5 field_244182_n;
   ф5 field_244183_o;
   ф5 field_244184_p;
   ф5 field_244185_q;
   ф5 field_244186_r;
   ф5 field_244187_s;
   ф5 field_244188_t;
   ф5 field_244189_u;
   ф5 field_244190_v;
   ф5 field_244191_w;

   public static void цп() {
      field_244169_a = func_244192_a("badlands", Ю4.BADLANDS.func_242929_a(Ю4.RED_SAND_WHITE_TERRACOTTA_GRAVEL_CONFIG));
      field_244170_b = func_244192_a("basalt_deltas", Ю4.field_237191_af_.func_242929_a(Ю4.field_237187_R_));
      field_244171_c = func_244192_a("crimson_forest", Ю4.field_237189_ad_.func_242929_a(Ю4.field_237185_P_));
      field_244172_d = func_244192_a("desert", Ю4.DEFAULT.func_242929_a(Ю4.SAND_SAND_GRAVEL_CONFIG));
      field_244173_e = func_244192_a("end", Ю4.DEFAULT.func_242929_a(Ю4.END_STONE_CONFIG));
      field_244174_f = func_244192_a("eroded_badlands", Ю4.ERODED_BADLANDS.func_242929_a(Ю4.RED_SAND_WHITE_TERRACOTTA_GRAVEL_CONFIG));
      field_244175_g = func_244192_a("frozen_ocean", Ю4.FROZEN_OCEAN.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244176_h = func_244192_a("full_sand", Ю4.DEFAULT.func_242929_a(Ю4.SAND_CONFIG));
      field_244177_i = func_244192_a("giant_tree_taiga", Ю4.GIANT_TREE_TAIGA.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244178_j = func_244192_a("grass", Ю4.DEFAULT.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244179_k = func_244192_a("gravelly_mountain", Ю4.GRAVELLY_MOUNTAIN.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244180_l = func_244192_a(
         "ice_spikes", Ю4.DEFAULT.func_242929_a(new а7(Рщ.SNOW_BLOCK.getDefaultState(), Рщ.DIRT.getDefaultState(), Рщ.GRAVEL.getDefaultState()))
      );
      field_244181_m = func_244192_a("mountain", Ю4.MOUNTAIN.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244182_n = func_244192_a("mycelium", Ю4.DEFAULT.func_242929_a(Ю4.MYCELIUM_DIRT_GRAVEL_CONFIG));
      field_244183_o = func_244192_a("nether", Ю4.NETHER.func_242929_a(Ю4.NETHERRACK_CONFIG));
      field_244184_p = func_244192_a("nope", Ю4.NOPE.func_242929_a(Ю4.STONE_STONE_GRAVEL_CONFIG));
      field_244185_q = func_244192_a("ocean_sand", Ю4.DEFAULT.func_242929_a(Ю4.GRASS_DIRT_SAND_CONFIG));
      field_244186_r = func_244192_a("shattered_savanna", Ю4.SHATTERED_SAVANNA.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244187_s = func_244192_a("soul_sand_valley", Ю4.field_237190_ae_.func_242929_a(Ю4.field_237184_N_));
      field_244188_t = func_244192_a("stone", Ю4.DEFAULT.func_242929_a(Ю4.STONE_STONE_GRAVEL_CONFIG));
      field_244189_u = func_244192_a("swamp", Ю4.SWAMP.func_242929_a(Ю4.GRASS_DIRT_GRAVEL_CONFIG));
      field_244190_v = func_244192_a("warped_forest", Ю4.field_237189_ad_.func_242929_a(Ю4.field_237186_Q_));
      field_244191_w = func_244192_a("wooded_badlands", Ю4.WOODED_BADLANDS.func_242929_a(Ю4.RED_SAND_WHITE_TERRACOTTA_GRAVEL_CONFIG));
   }

   private static ф5 func_244192_a(String var0, ф5 var1) {
      return (ф5)кЯ.register(кЯ.CONFIGURED_SURFACE_BUILDER, var0, var1);
   }
}
