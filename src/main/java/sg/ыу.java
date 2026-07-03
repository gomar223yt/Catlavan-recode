package sg;

import com.mojang.serialization.Codec;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public abstract class ыу implements Supplier {
   Codec codec;
   ыу NOPE;
   ыу field_242898_b;
   ыу field_242899_c;
   ыу field_242900_d;
   ыу field_242901_e;
   ыу field_242902_f;
   ыу field_242903_g;
   ыу field_242904_h;
   ыу field_242905_i;
   ыу TOP_SOLID_HEIGHTMAP;
   ыу field_242906_k;
   ыу field_242907_l;
   ыу field_242908_m;
   ыу field_242909_n;
   ыу field_242910_o;
   ыу field_242911_p;
   ыу CARVING_MASK;
   ыу FIRE;
   ыу MAGMA;
   ыу EMERALD_ORE;
   ыу LAVA_LAKE;
   ыу WATER_LAKE;
   ыу field_242912_w;
   ыу END_GATEWAY;
   ыу DARK_OAK_TREE;
   ыу ICEBERG;
   ыу END_ISLAND;
   ыу field_242896_B;
   ыу field_242897_C;

   private static ыу register(String var0, ыу var1) {
      return (ыу)2У.register(2У.DECORATOR, var0, var1);
   }

   public Codec getCodec() {
      return this.codec;
   }

   public ыу(Codec var1) {
      this.codec = var1.fieldOf("config").xmap(var1x -> new ч9(this, var1x), ч9::func_242877_b).codec();
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName() + "@" + Integer.toHexString(this.hashCode());
   }

   public ч9 configure(ЙO var1) {
      return new ч9(this, var1);
   }

   public static void ыт() {
      NOPE = register("nope", new Вж(45.field_236555_a_));
      field_242898_b = register("chance", new ыН(ФЧ.field_236950_a_));
      field_242899_c = register("count", new къ(аэ.field_242797_a));
      field_242900_d = register("count_noise", new Дп(_т.field_236550_a_));
      field_242901_e = register("count_noise_biased", new юй(ЩВ.field_236978_a_));
      field_242902_f = register("count_extra", new ви(6l.field_236973_a_));
      field_242903_g = register("square", new Тн(45.field_236555_a_));
      field_242904_h = register("heightmap", new к2(45.field_236555_a_));
      field_242905_i = register("heightmap_spread_double", new ъз(45.field_236555_a_));
      TOP_SOLID_HEIGHTMAP = register("top_solid_heightmap", new Жз(45.field_236555_a_));
      field_242906_k = register("heightmap_world_surface", new эЮ(45.field_236555_a_));
      field_242907_l = register("range", new мо(ач.field_236985_a_));
      field_242908_m = register("range_biased", new лТ(ач.field_236985_a_));
      field_242909_n = register("range_very_biased", new жв(ач.field_236985_a_));
      field_242910_o = register("depth_average", new дl(ве.field_236955_a_));
      field_242911_p = register("spread_32_above", new КИ(45.field_236555_a_));
      CARVING_MASK = register("carving_mask", new бБ(мГ.field_236946_a_));
      FIRE = register("fire", new хз(аэ.field_242797_a));
      MAGMA = register("magma", new ЙЧ(45.field_236555_a_));
      EMERALD_ORE = register("emerald_ore", new 4ж(45.field_236555_a_));
      LAVA_LAKE = register("lava_lake", new Б5(ФЧ.field_236950_a_));
      WATER_LAKE = register("water_lake", new 8ю(ФЧ.field_236950_a_));
      field_242912_w = register("glowstone", new оИ(аэ.field_242797_a));
      END_GATEWAY = register("end_gateway", new ЕЗ(45.field_236555_a_));
      DARK_OAK_TREE = register("dark_oak_tree", new 7Л(45.field_236555_a_));
      ICEBERG = register("iceberg", new 衣М(45.field_236555_a_));
      END_ISLAND = register("end_island", new l弟(45.field_236555_a_));
      field_242896_B = register("decorated", new Oя(7Я.field_242883_a));
      field_242897_C = register("count_multilayer", new я(аэ.field_242797_a));
   }

   public abstract Stream func_241857_a(9Б var1, Random var2, ЙO var3, цМ var4);
}
