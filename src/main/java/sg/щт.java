package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class щт implements Function {
   Supplier biomeToUse;
   boolean field_236935_l_;
   List flatLayers = Lists.newArrayList();
   Logger LOGGER;
   Codec field_236932_a_;
   static Map STRUCTURES;
   йщ[] states = new йщ[256];
   boolean allAir;
   ТЬ field_236933_f_;
   2У field_242867_d;
   boolean field_236934_k_ = false;

   public щт func_236937_a_(ТЬ var1) {
      return this.func_241527_a_(this.flatLayers, var1);
   }

   public void func_236941_b_() {
      this.field_236935_l_ = true;
   }

   public 1У getBiome() {
      return (1У)this.biomeToUse.get();
   }

   public щт func_241527_a_(List var1, ТЬ var2) {
      щт var3 = new щт(var2, this.field_242867_d);

      for (ко var5 : var1) {
         var3.flatLayers.add(new ко(var5.getLayerCount(), var5.getLayerMaterial().getBlock()));
         var3.updateLayers();
      }

      var3.func_242870_a(this.biomeToUse);
      if (this.field_236934_k_) {
         var3.func_236936_a_();
      }

      if (this.field_236935_l_) {
         var3.func_236941_b_();
      }

      return var3;
   }

   public 1У func_236942_c_() {
      1У var1 = this.getBiome();
      цО var2 = var1.getGenerationSettings();
      цО$西 var3 = new цО$西().withSurfaceBuilder(var2.getSurfaceBuilder());
      if (this.field_236935_l_) {
         var3.withFeature(ДO.LAKES, 西С.LAKE_WATER);
         var3.withFeature(ДO.LAKES, 西С.LAKE_LAVA);
      }

      for (Entry var5 : this.field_236933_f_.func_236195_a_().entrySet()) {
         var3.withStructure(var2.getStructure((сI)STRUCTURES.get(var5.getKey())));
      }

      boolean var9 = (!this.allAir || this.field_242867_d.getOptionalKey(var1).equals(Optional.of(Бк.THE_VOID))) && this.field_236934_k_;
      if (var9) {
         List var10 = var2.getFeatures();

         for (int var6 = 0; var6 < var10.size(); var6++) {
            if (var6 != ДO.UNDERGROUND_STRUCTURES.ordinal() && var6 != ДO.SURFACE_STRUCTURES.ordinal()) {
               for (Supplier var8 : (List)var10.get(var6)) {
                  var3.withFeature(var6, var8);
               }
            }
         }
      }

      йщ[] var11 = this.getStates();

      for (int var12 = 0; var12 < var11.length; var12++) {
         йщ var13 = var11[var12];
         if (var13 != null && !必Ч$西.MOTION_BLOCKING.getHeightLimitPredicate().test(var13)) {
            this.states[var12] = null;
            var3.withFeature(ДO.TOP_LAYER_MODIFICATION, нЧ.FILL_LAYER.withConfiguration(new ЩХ(var12, var13)));
         }
      }

      return new 1У$И()
         .precipitation(var1.getPrecipitation())
         .category(var1.getCategory())
         .depth(var1.getDepth())
         .scale(var1.getScale())
         .temperature(var1.getTemperature())
         .downfall(var1.getDownfall())
         .setEffects(var1.getAmbience())
         .withGenerationSettings(var3.build())
         .withMobSpawnSettings(var1.getMobSpawnInfo())
         .build();
   }

   public йщ[] getStates() {
      return this.states;
   }

   public void func_242870_a(Supplier var1) {
      this.biomeToUse = var1;
   }

   public щт(ТЬ var1, 2У var2) {
      this.field_236935_l_ = false;
      this.field_242867_d = var2;
      this.field_236933_f_ = var1;
      this.biomeToUse = () -> (1У)var2.getOrThrow(Бк.PLAINS);
   }

   public void func_236936_a_() {
      this.field_236934_k_ = true;
   }

   public static щт func_242869_a(2У var0) {
      ТЬ var1 = new ТЬ(Optional.of(ТЬ.field_236192_c_), Maps.newHashMap(ImmutableMap.of(Гь.field_236381_q_, (у7)ТЬ.field_236191_b_.get(Гь.field_236381_q_))));
      щт var2 = new щт(var1, var0);
      var2.biomeToUse = () -> (1У)var0.getOrThrow(Бк.PLAINS);
      var2.getFlatLayers().add(new ко(1, Рщ.BEDROCK));
      var2.getFlatLayers().add(new ко(2, Рщ.DIRT));
      var2.getFlatLayers().add(new ко(1, Рщ.GRASS_BLOCK));
      var2.updateLayers();
      return var2;
   }

   public щт(2У var1, ТЬ var2, List var3, boolean var4, boolean var5, Optional var6) {
      this(var2, var1);
      if (var4) {
         this.func_236941_b_();
      }

      if (var5) {
         this.func_236936_a_();
      }

      this.flatLayers.addAll(var3);
      this.updateLayers();
      if (!var6.isPresent()) {
         LOGGER.error("Unknown biome, defaulting to plains");
         this.biomeToUse = () -> (1У)var1.getOrThrow(Бк.PLAINS);
      } else {
         this.biomeToUse = (Supplier)var6.get();
      }
   }

   public static void 必у() {
      LOGGER = LogManager.getLogger();
      field_236932_a_ = RecordCodecBuilder.create(
            var0 -> var0.group(
                     ьЗ.getLookUpCodec(2У.BIOME_KEY).forGetter(var0x -> var0x.field_242867_d),
                     ТЬ.field_236190_a_.fieldOf("structures").forGetter(щт::func_236943_d_),
                     ко.field_236929_a_.listOf().fieldOf("layers").forGetter(щт::getFlatLayers),
                     Codec.BOOL.fieldOf("lakes").orElse(false).forGetter(var0x -> var0x.field_236935_l_),
                     Codec.BOOL.fieldOf("features").orElse(false).forGetter(var0x -> var0x.field_236934_k_),
                     1У.BIOME_CODEC.optionalFieldOf("biome").orElseGet(Optional::empty).forGetter(var0x -> Optional.of(var0x.biomeToUse))
                  )
                  .apply(var0, щт::new)
         )
         .stable();
      STRUCTURES = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         var0.put(Гь.field_236367_c_, фФ.field_244136_b);
         var0.put(Гь.field_236381_q_, фФ.field_244154_t);
         var0.put(Гь.field_236375_k_, фФ.field_244145_k);
         var0.put(Гь.field_236374_j_, фФ.field_244144_j);
         var0.put(Гь.field_236370_f_, фФ.field_244140_f);
         var0.put(Гь.field_236369_e_, фФ.field_244139_e);
         var0.put(Гь.field_236371_g_, фФ.field_244141_g);
         var0.put(Гь.field_236377_m_, фФ.field_244147_m);
         var0.put(Гь.field_236373_i_, фФ.field_244142_h);
         var0.put(Гь.field_236376_l_, фФ.field_244146_l);
         var0.put(Гь.field_236379_o_, фФ.field_244151_q);
         var0.put(Гь.field_236368_d_, фФ.field_244138_d);
         var0.put(Гь.field_236378_n_, фФ.field_244149_o);
         var0.put(Гь.field_236366_b_, фФ.field_244135_a);
         var0.put(Гь.field_236372_h_, фФ.field_244159_y);
         var0.put(Гь.field_236383_s_, фФ.field_244153_s);
      });
   }

   public void updateLayers() {
      Arrays.fill(this.states, 0, this.states.length, null);
      int var1 = 0;

      for (ко var3 : this.flatLayers) {
         var3.setMinY(var1);
         var1 += var3.getLayerCount();
      }

      this.allAir = true;

      for (ко var7 : this.flatLayers) {
         for (int var4 = var7.getMinY(); var4 < var7.getMinY() + var7.getLayerCount(); var4++) {
            йщ var5 = var7.getLayerMaterial();
            if (!var5.isIn(Рщ.AIR)) {
               this.allAir = false;
               this.states[var4] = var5;
            }
         }
      }
   }

   public ТЬ func_236943_d_() {
      return this.field_236933_f_;
   }

   public List getFlatLayers() {
      return this.flatLayers;
   }
}
