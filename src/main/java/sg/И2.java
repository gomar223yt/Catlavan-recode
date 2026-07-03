package sg;

import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableSet;
import com.google.gson.JsonObject;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalLong;
import java.util.Properties;
import java.util.Random;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class И2 implements Function {
   long seed;
   boolean generateFeatures;
   boolean bonusChest;
   弟Ш field_236208_h_;
   Optional field_236209_i_;
   Logger LOGGER;
   Codec field_236201_a_;

   public boolean func_236227_h_() {
      return this.func_236225_f_() instanceof 诶诶;
   }

   public И2(long var1, boolean var3, boolean var4, 弟Ш var5) {
      this(var1, var3, var4, var5, Optional.empty());
      ф1 var6 = (ф1)var5.getValueForKey(ф1.OVERWORLD);
      if (var6 == null) {
         throw new IllegalStateException("Overworld settings missing");
      }
   }

   public static Оя func_242750_a(2У var0, 2У var1, long var2) {
      return new Оя(new Д4(var2, false, false, var0), var2, () -> (л4)var1.getOrThrow(л4.field_242734_c));
   }

   public И2 func_236232_m_() {
      return new И2(this.seed, this.generateFeatures, !this.bonusChest, this.field_236208_h_);
   }

   public boolean func_236229_j_() {
      return this.field_236209_i_.isPresent();
   }

   public И2 func_236230_k_() {
      return new И2(this.seed, this.generateFeatures, true, this.field_236208_h_, this.field_236209_i_);
   }

   public static И2 func_242751_a(2У var0, 2У var1, 2У var2) {
      long var3 = new Random().nextLong();
      return new И2(var3, true, false, func_242749_a(var0, ИУ.getDefaultSimpleRegistry(var0, var1, var2, var3), func_242750_a(var1, var2, var3)));
   }

   private И2(long var1, boolean var3, boolean var4, 弟Ш var5, Optional var6) {
      this.seed = var1;
      this.generateFeatures = var3;
      this.bonusChest = var4;
      this.field_236208_h_ = var5;
      this.field_236209_i_ = var6;
   }

   private DataResult func_236233_n_() {
      ф1 var1 = (ф1)this.field_236208_h_.getValueForKey(ф1.OVERWORLD);
      if (var1 == null) {
         return DataResult.error("Overworld settings missing");
      } else {
         return this.func_236234_o_() ? DataResult.success(this, Lifecycle.stable()) : DataResult.success(this);
      }
   }

   public Га func_236225_f_() {
      ф1 var1 = (ф1)this.field_236208_h_.getValueForKey(ф1.OVERWORLD);
      if (var1 == null) {
         throw new IllegalStateException("Overworld settings missing");
      } else {
         return var1.getChunkGenerator();
      }
   }

   public static И2 func_242752_a(п1 var0) {
      ДХ var1 = var0.getRegistry(2У.BIOME_KEY);
      int var2 = "North Carolina".hashCode();
      ДХ var3 = var0.getRegistry(2У.DIMENSION_TYPE_KEY);
      ДХ var4 = var0.getRegistry(2У.NOISE_SETTINGS_KEY);
      return new И2(
         (long)var2, true, true, func_242749_a(var3, ИУ.getDefaultSimpleRegistry(var3, var1, var4, (long)var2), func_242750_a(var1, var4, (long)var2))
      );
   }

   public static 弟Ш func_242749_a(2У var0, 弟Ш var1, Га var2) {
      ф1 var3 = (ф1)var1.getValueForKey(ф1.OVERWORLD);
      Supplier var4 = () -> var3 == null ? (ИУ)var0.getOrThrow(ИУ.OVERWORLD) : var3.getDimensionType();
      return func_241520_a_(var1, var4, var2);
   }

   public long getSeed() {
      return this.seed;
   }

   public boolean hasBonusChest() {
      return this.bonusChest;
   }

   public boolean doesGenerateFeatures() {
      return this.generateFeatures;
   }

   public И2 create(boolean var1, OptionalLong var2) {
      long var3 = var2.orElse(this.seed);
      弟Ш var5;
      if (var2.isPresent()) {
         var5 = new 弟Ш(2У.DIMENSION_KEY, Lifecycle.experimental());
         long var6 = var2.getAsLong();

         for (Entry var9 : this.field_236208_h_.getEntries()) {
            мд var10 = (мд)var9.getKey();
            var5.register(
               var10,
               new ф1(((ф1)var9.getValue()).getDimensionTypeSupplier(), ((ф1)var9.getValue()).getChunkGenerator().func_230349_a_(var6)),
               this.field_236208_h_.getLifecycleByRegistry((ф1)var9.getValue())
            );
         }
      } else {
         var5 = this.field_236208_h_;
      }

      И2 var11;
      if (this.func_236227_h_()) {
         var11 = new И2(var3, false, false, var5);
      } else {
         var11 = new И2(var3, this.doesGenerateFeatures(), this.hasBonusChest() && !var1, var5);
      }

      return var11;
   }

   public static 弟Ш func_241520_a_(弟Ш var0, Supplier var1, Га var2) {
      弟Ш var3 = new 弟Ш(2У.DIMENSION_KEY, Lifecycle.experimental());
      var3.register(ф1.OVERWORLD, new ф1(var1, var2), Lifecycle.stable());

      for (Entry var5 : var0.getEntries()) {
         мд var6 = (мд)var5.getKey();
         if (var6 != ф1.OVERWORLD) {
            var3.register(var6, (ф1)var5.getValue(), var0.getLifecycleByRegistry((ф1)var5.getValue()));
         }
      }

      return var3;
   }

   public И2 func_236231_l_() {
      return new И2(this.seed, !this.generateFeatures, this.bonusChest, this.field_236208_h_);
   }

   public ImmutableSet func_236226_g_() {
      return this.func_236224_e_()
         .getEntries()
         .stream()
         .map(var0 -> мд.getOrCreateKey(2У.WORLD_KEY, ((мд)var0.getKey()).getLocation()))
         .collect(ImmutableSet.toImmutableSet());
   }

   public boolean func_236228_i_() {
      return this.func_236225_f_() instanceof сВ;
   }

   public static И2 func_242753_a(п1 var0, Properties var1) {
      String var2 = (String)MoreObjects.firstNonNull((String)var1.get("generator-settings"), "");
      var1.put("generator-settings", var2);
      String var3 = (String)MoreObjects.firstNonNull((String)var1.get("level-seed"), "");
      var1.put("level-seed", var3);
      String var4 = (String)var1.get("generate-structures");
      boolean var5 = var4 == null || Boolean.parseBoolean(var4);
      var1.put("generate-structures", Objects.toString(var5));
      String var6 = (String)var1.get("level-type");
      String var7 = Optional.ofNullable(var6).map(var0x -> var0x.toLowerCase(Locale.ROOT)).orElse("default");
      var1.put("level-type", var7);
      long var8 = new Random().nextLong();
      if (!var3.isEmpty()) {
         long var10 = Long.parseLong(var3);
         if (var10 != 0L) {
            var8 = var10;
         }
      }

      ДХ var17 = var0.getRegistry(2У.DIMENSION_TYPE_KEY);
      ДХ var11 = var0.getRegistry(2У.BIOME_KEY);
      ДХ var12 = var0.getRegistry(2У.NOISE_SETTINGS_KEY);
      弟Ш var13 = ИУ.getDefaultSimpleRegistry(var17, var11, var12, var8);
      switch (var7) {
         case "flat":
            JsonObject var15 = !var2.isEmpty() ? 必Ь.fromJson(var2) : new JsonObject();
            Dynamic var16 = new Dynamic(JsonOps.INSTANCE, var15);
            return new И2(
               var8,
               var5,
               false,
               func_242749_a(var17, var13, new сВ(щт.field_236932_a_.parse(var16).resultOrPartial(LOGGER::error).orElseGet(() -> щт.func_242869_a(var11))))
            );
         case "debug_all_block_states":
            return new И2(var8, var5, false, func_242749_a(var17, var13, new 诶诶(var11)));
         case "amplified":
            return new И2(
               var8, var5, false, func_242749_a(var17, var13, new Оя(new Д4(var8, false, false, var11), var8, () -> (л4)var12.getOrThrow(л4.field_242735_d)))
            );
         case "largebiomes":
            return new И2(
               var8, var5, false, func_242749_a(var17, var13, new Оя(new Д4(var8, false, true, var11), var8, () -> (л4)var12.getOrThrow(л4.field_242734_c)))
            );
         default:
            return new И2(var8, var5, false, func_242749_a(var17, var13, func_242750_a(var11, var12, var8)));
      }
   }

   public static void ъй() {
      field_236201_a_ = RecordCodecBuilder.create(
            var0 -> var0.group(
                     Codec.LONG.fieldOf("seed").stable().forGetter(И2::getSeed),
                     Codec.BOOL.fieldOf("generate_features").orElse(true).stable().forGetter(И2::doesGenerateFeatures),
                     Codec.BOOL.fieldOf("bonus_chest").orElse(false).stable().forGetter(И2::hasBonusChest),
                     弟Ш.getSimpleRegistryCodec(2У.DIMENSION_KEY, Lifecycle.stable(), ф1.CODEC)
                        .xmap(ф1::func_236062_a_, Function.identity())
                        .fieldOf("dimensions")
                        .forGetter(И2::func_236224_e_),
                     Codec.STRING.optionalFieldOf("legacy_custom_options").stable().forGetter(var0x -> var0x.field_236209_i_)
                  )
                  .apply(var0, var0.stable(И2::new))
         )
         .comapFlatMap(И2::func_236233_n_, Function.identity());
      LOGGER = LogManager.getLogger();
   }

   private boolean func_236234_o_() {
      return ф1.func_236060_a_(this.seed, this.field_236208_h_);
   }

   public 弟Ш func_236224_e_() {
      return this.field_236208_h_;
   }
}
