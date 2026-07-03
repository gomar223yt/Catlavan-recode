package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.longs.Long2FloatLinkedOpenHashMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class 1У implements Supplier {
   м1 effects;
   Map biomeStructures = 2У.STRUCTURE_FEATURE.stream().collect(Collectors.groupingBy(var0 -> var0.func_236396_f_().ordinal()));
   ThreadLocal temperatureCache = ThreadLocal.withInitial(() -> (Long2FloatLinkedOpenHashMap)诶У.make(() -> {
         1У$西 var1x = new 1У$西(this, 1024, 0.25F);
         var1x.defaultReturnValue(Float.NaN);
         return var1x;
      }));
   1У$Л climate;
   цО biomeGenerationSettings;
   д6 mobSpawnInfo;
   1У$ы category;
   float depth;
   float scale;
   ВЭ TEMPERATURE_NOISE;
   Logger LOGGER;
   Codec CODEC;
   Codec PACKET_CODEC;
   Codec BIOME_CODEC;
   Codec BIOMES_CODEC;
   ВЭ FROZEN_TEMPERATURE_NOISE;
   ВЭ INFO_NOISE;

   public final int getWaterFogColor() {
      return this.effects.getWaterFogColor();
   }

   private _У/* $VF was: 1У*/(1У$Л var1, 1У$ы var2, float var3, float var4, м1 var5, цО var6, д6 var7) {
      this.climate = var1;
      this.biomeGenerationSettings = var6;
      this.mobSpawnInfo = var7;
      this.category = var2;
      this.depth = var3;
      this.scale = var4;
      this.effects = var5;
   }

   public 1У$Й getPrecipitation() {
      return this.climate.precipitation;
   }

   public Optional getMoodSound() {
      return this.effects.getMoodSound();
   }

   public boolean doesWaterFreeze(да var1, цМ var2) {
      return this.doesWaterFreeze(var1, var2, true);
   }

   public boolean doesWaterFreeze(да var1, цМ var2, boolean var3) {
      if (this.getTemperature(var2) >= 0.15F) {
         return false;
      } else {
         if (var2.getY() >= 0 && var2.getY() < 256 && var1.getLightFor(ЮЦ.BLOCK, var2) < 10) {
            йщ var4 = var1.getBlockState(var2);
            Сй var5 = var1.getFluidState(var2);
            if (var5.getFluid() == яЙ.WATER && var4.getBlock() instanceof 63) {
               if (!var3) {
                  return true;
               }

               boolean var6 = var1.hasWater(var2.west()) && var1.hasWater(var2.east()) && var1.hasWater(var2.north()) && var1.hasWater(var2.south());
               if (!var6) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   public int getGrassColor(double var1, double var3) {
      int var5 = this.effects.getGrassColor().orElseGet(this::getGrassColorByClimate);
      return this.effects.getGrassColorModifier().getModifiedGrassColor(var1, var3, var5);
   }

   public boolean isHighHumidity() {
      return this.getDownfall() > 0.85F;
   }

   public д6 getMobSpawnInfo() {
      return this.mobSpawnInfo;
   }

   public Optional getBackgroundMusic() {
      return this.effects.getMusic();
   }

   public final float getDepth() {
      return this.depth;
   }

   public final int getWaterColor() {
      return this.effects.getWaterColor();
   }

   public final float getScale() {
      return this.scale;
   }

   public int getSkyColor() {
      return this.effects.getSkyColor();
   }

   private float getTemperatureAtPosition(цМ var1) {
      float var2 = this.climate.temperatureModifier.getTemperatureAtPosition(var1, this.getTemperature());
      if (var1.getY() > 64) {
         float var3 = (float)(TEMPERATURE_NOISE.noiseAt((double)((float)var1.getX() / 8.0F), (double)((float)var1.getZ() / 8.0F), false) * 4.0);
         return var2 - (var3 + (float)var1.getY() - 64.0F) * 0.05F / 30.0F;
      } else {
         return var2;
      }
   }

   private int getFoliageColorByClimate() {
      double var1 = (double)УХ.clamp(this.climate.temperature, 0.0F, 1.0F);
      double var3 = (double)УХ.clamp(this.climate.downfall, 0.0F, 1.0F);
      return Нх.get(var1, var3);
   }

   public final float getTemperature() {
      return this.climate.temperature;
   }

   private int getGrassColorByClimate() {
      double var1 = (double)УХ.clamp(this.climate.temperature, 0.0F, 1.0F);
      double var3 = (double)УХ.clamp(this.climate.downfall, 0.0F, 1.0F);
      return _р.get(var1, var3);
   }

   public Optional getAmbientParticle() {
      return this.effects.getParticle();
   }

   public final float getTemperature(цМ var1) {
      long var2 = var1.toLong();
      Long2FloatLinkedOpenHashMap var4 = (Long2FloatLinkedOpenHashMap)this.temperatureCache.get();
      float var5 = var4.get(var2);
      if (!Float.isNaN(var5)) {
         return var5;
      } else {
         float var6 = this.getTemperatureAtPosition(var1);
         if (var4.size() == 1024) {
            var4.removeFirstFloat();
         }

         var4.put(var2, var6);
         return var6;
      }
   }

   public int getFogColor() {
      return this.effects.getFogColor();
   }

   public м1 getAmbience() {
      return this.effects;
   }

   public boolean doesSnowGenerate(да var1, цМ var2) {
      if (this.getTemperature(var2) >= 0.15F) {
         return false;
      } else {
         if (var2.getY() >= 0 && var2.getY() < 256 && var1.getLightFor(ЮЦ.BLOCK, var2) < 10) {
            йщ var3 = var1.getBlockState(var2);
            if (var3.isAir() && Рщ.SNOW.getDefaultState().isValidPosition(var1, var2)) {
               return true;
            }
         }

         return false;
      }
   }

   @Override
   public String toString() {
      до var1 = кЯ.BIOME.getKey(this);
      return var1 == null ? super.toString() : var1.toString();
   }

   public Optional getAdditionalAmbientSound() {
      return this.effects.getAdditionsSound();
   }

   public цО getGenerationSettings() {
      return this.biomeGenerationSettings;
   }

   public void generateFeatures(0Т var1, Га var2, аА var3, long var4, Ъ9 var6, цМ var7) {
      List var8 = this.biomeGenerationSettings.getFeatures();
      int var9 = ДO.values().length;

      for (int var10 = 0; var10 < var9; var10++) {
         int var11 = 0;
         if (var1.func_235005_a_()) {
            for (Гь var13 : this.biomeStructures.getOrDefault(var10, Collections.emptyList())) {
               var6.setFeatureSeed(var4, var11, var10);
               int var14 = var7.getX() >> 4;
               int var15 = var7.getZ() >> 4;
               int var16 = var14 << 4;
               int var17 = var15 << 4;
               var1.func_235011_a_(Гд.from(var7), var13)
                  .forEach(var8x -> var8x.func_230366_a_(var3, var1, var2, var6, new сЮ(var16, var17, var16 + 15, var17 + 15), new ъС(var14, var15)));
               var11++;
            }
         }

         if (var8.size() > var10) {
            for (Supplier var21 : (List)var8.get(var10)) {
               ьу var22 = (ьу)var21.get();
               var6.setFeatureSeed(var4, var11, var10);
               var22.func_242765_a(var3, var2, var6, var7);
               var11++;
            }
         }
      }
   }

   public Optional getAmbientSound() {
      return this.effects.getAmbientSound();
   }

   public final 1У$ы getCategory() {
      return this.category;
   }

   public int getFoliageColor() {
      return this.effects.getFoliageColor().orElseGet(this::getFoliageColorByClimate);
   }

   public void buildSurface(Random var1, чы var2, int var3, int var4, int var5, double var6, йщ var8, йщ var9, int var10, long var11) {
      ф5 var13 = (ф5)this.biomeGenerationSettings.getSurfaceBuilder().get();
      var13.setSeed(var11);
      var13.buildSurface(var1, var2, this, var3, var4, var5, var6, var8, var9, var10, var11);
   }

   public static void ЕЕ() {
      LOGGER = LogManager.getLogger();
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  1У$Л.CODEC.forGetter(var0x -> var0x.climate),
                  1У$ы.CODEC.fieldOf("category").forGetter(var0x -> var0x.category),
                  Codec.FLOAT.fieldOf("depth").forGetter(var0x -> var0x.depth),
                  Codec.FLOAT.fieldOf("scale").forGetter(var0x -> var0x.scale),
                  м1.CODEC.fieldOf("effects").forGetter(var0x -> var0x.effects),
                  цО.CODEC.forGetter(var0x -> var0x.biomeGenerationSettings),
                  д6.CODEC.forGetter(var0x -> var0x.mobSpawnInfo)
               )
               .apply(var0, 1У::new)
      );
      PACKET_CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  1У$Л.CODEC.forGetter(var0x -> var0x.climate),
                  1У$ы.CODEC.fieldOf("category").forGetter(var0x -> var0x.category),
                  Codec.FLOAT.fieldOf("depth").forGetter(var0x -> var0x.depth),
                  Codec.FLOAT.fieldOf("scale").forGetter(var0x -> var0x.scale),
                  м1.CODEC.fieldOf("effects").forGetter(var0x -> var0x.effects)
               )
               .apply(var0, (var0x, var1, var2, var3, var4) -> new 1У(var0x, var1, var2, var3, var4, цО.DEFAULT_SETTINGS, д6.EMPTY))
      );
      BIOME_CODEC = Ял.create(2У.BIOME_KEY, CODEC);
      BIOMES_CODEC = Ял.getValueCodecs(2У.BIOME_KEY, CODEC);
      TEMPERATURE_NOISE = new ВЭ(new Ъ9(1234L), ImmutableList.of(0));
      FROZEN_TEMPERATURE_NOISE = new ВЭ(new Ъ9(3456L), ImmutableList.of(-2, -1, 0));
      INFO_NOISE = new ВЭ(new Ъ9(2345L), ImmutableList.of(0));
   }

   public final float getDownfall() {
      return this.climate.downfall;
   }
}
