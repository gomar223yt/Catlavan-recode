package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.HashMap;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;

public final class л4 implements Supplier {
   static л4 field_242740_q;
   boolean field_236106_j_;
   ТЬ structures;
   9о noise;
   йщ defaultBlock;
   йщ defaultFluid;
   int field_236103_g_;
   int field_236104_h_;
   int field_236105_i_;
   Codec field_236097_a_;
   Codec field_236098_b_;
   мд field_242734_c;
   мд field_242735_d;
   мд field_242736_e;
   мд field_242737_f;
   мд field_242738_g;
   мд field_242739_h;

   private static л4 func_242741_a(ТЬ var0, йщ var1, йщ var2, до var3) {
      HashMap var4 = Maps.newHashMap(ТЬ.field_236191_b_);
      var4.put(Гь.field_236372_h_, new у7(25, 10, 34222645));
      return new л4(
         new ТЬ(Optional.ofNullable(var0.func_236199_b_()), var4),
         new 9о(128, new 9Ъ(1.0, 3.0, 80.0, 60.0), new А0(120, 3, 0), new А0(320, 4, -1), 1, 2, 0.0, 0.019921875, false, false, false, false),
         var1,
         var2,
         0,
         0,
         32,
         false
      );
   }

   public static л4 func_242746_i() {
      return field_242740_q;
   }

   protected boolean func_236120_h_() {
      return this.field_236106_j_;
   }

   private static л4 func_242743_a(ТЬ var0, boolean var1, до var2) {
      double var3 = 0.9999999814507745;
      return new л4(
         var0,
         new 9о(
            256,
            new 9Ъ(0.9999999814507745, 0.9999999814507745, 80.0, 160.0),
            new А0(-10, 3, 0),
            new А0(-30, 0, 0),
            1,
            2,
            1.0,
            -0.46875,
            true,
            true,
            false,
            var1
         ),
         Рщ.STONE.getDefaultState(),
         Рщ.WATER.getDefaultState(),
         -10,
         0,
         63,
         false
      );
   }

   private л4(ТЬ var1, 9о var2, йщ var3, йщ var4, int var5, int var6, int var7, boolean var8) {
      this.structures = var1;
      this.noise = var2;
      this.defaultBlock = var3;
      this.defaultFluid = var4;
      this.field_236103_g_ = var5;
      this.field_236104_h_ = var6;
      this.field_236105_i_ = var7;
      this.field_236106_j_ = var8;
   }

   public static void УЪ() {
      field_236097_a_ = RecordCodecBuilder.create(
         var0 -> var0.group(
                  ТЬ.field_236190_a_.fieldOf("structures").forGetter(л4::getStructures),
                  9о.field_236156_a_.fieldOf("noise").forGetter(л4::getNoise),
                  йщ.CODEC.fieldOf("default_block").forGetter(л4::getDefaultBlock),
                  йщ.CODEC.fieldOf("default_fluid").forGetter(л4::getDefaultFluid),
                  Codec.intRange(-20, 276).fieldOf("bedrock_roof_position").forGetter(л4::func_236117_e_),
                  Codec.intRange(-20, 276).fieldOf("bedrock_floor_position").forGetter(л4::func_236118_f_),
                  Codec.intRange(0, 255).fieldOf("sea_level").forGetter(л4::func_236119_g_),
                  Codec.BOOL.fieldOf("disable_mob_generation").forGetter(л4::func_236120_h_)
               )
               .apply(var0, л4::new)
      );
      field_236098_b_ = Ял.create(2У.NOISE_SETTINGS_KEY, field_236097_a_);
      field_242734_c = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("overworld"));
      field_242735_d = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("amplified"));
      field_242736_e = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("nether"));
      field_242737_f = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("end"));
      field_242738_g = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("caves"));
      field_242739_h = мд.getOrCreateKey(2У.NOISE_SETTINGS_KEY, new до("floating_islands"));
      field_242740_q = func_242745_a(field_242734_c, func_242743_a(new ТЬ(true), false, field_242734_c.getLocation()));
      func_242745_a(field_242735_d, func_242743_a(new ТЬ(true), true, field_242735_d.getLocation()));
      func_242745_a(field_242736_e, func_242741_a(new ТЬ(false), Рщ.NETHERRACK.getDefaultState(), Рщ.LAVA.getDefaultState(), field_242736_e.getLocation()));
      func_242745_a(
         field_242737_f, func_242742_a(new ТЬ(false), Рщ.END_STONE.getDefaultState(), Рщ.AIR.getDefaultState(), field_242737_f.getLocation(), true, true)
      );
      func_242745_a(field_242738_g, func_242741_a(new ТЬ(true), Рщ.STONE.getDefaultState(), Рщ.WATER.getDefaultState(), field_242738_g.getLocation()));
      func_242745_a(
         field_242739_h, func_242742_a(new ТЬ(true), Рщ.STONE.getDefaultState(), Рщ.WATER.getDefaultState(), field_242739_h.getLocation(), false, false)
      );
   }

   public ТЬ getStructures() {
      return this.structures;
   }

   private static л4 func_242742_a(ТЬ var0, йщ var1, йщ var2, до var3, boolean var4, boolean var5) {
      return new л4(
         var0,
         new 9о(128, new 9Ъ(2.0, 1.0, 80.0, 160.0), new А0(-3000, 64, -46), new А0(-30, 7, 1), 2, 1, 0.0, 0.0, true, false, var5, false),
         var1,
         var2,
         -10,
         -10,
         0,
         var4
      );
   }

   public int func_236119_g_() {
      return this.field_236105_i_;
   }

   public йщ getDefaultBlock() {
      return this.defaultBlock;
   }

   private static л4 func_242745_a(мд var0, л4 var1) {
      кЯ.register(кЯ.NOISE_SETTINGS, var0.getLocation(), var1);
      return var1;
   }

   public int func_236117_e_() {
      return this.field_236103_g_;
   }

   public boolean func_242744_a(мд var1) {
      return Objects.equals(this, кЯ.NOISE_SETTINGS.getValueForKey(var1));
   }

   public йщ getDefaultFluid() {
      return this.defaultFluid;
   }

   public int func_236118_f_() {
      return this.field_236104_h_;
   }

   public 9о getNoise() {
      return this.noise;
   }
}
