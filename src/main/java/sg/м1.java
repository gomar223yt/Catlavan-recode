package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.constant.Constable;
import java.util.Optional;

public class м1 implements Constable, Comparable, НO {
   Optional music;
   Optional ambientSound;
   int skyColor;
   Optional moodSound;
   Optional additionsSound;
   Optional particle;
   int waterColor;
   м1$西 grassColorModifier;
   Optional grassColor;
   int fogColor;
   Optional foliageColor;
   int waterFogColor;
   Codec CODEC;

   public Optional getMoodSound() {
      return this.moodSound;
   }

   public Optional getAdditionsSound() {
      return this.additionsSound;
   }

   public Optional getParticle() {
      return this.particle;
   }

   public int getWaterColor() {
      return this.waterColor;
   }

   public Optional getMusic() {
      return this.music;
   }

   public Optional getGrassColor() {
      return this.grassColor;
   }

   public static void Ъч() {
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.INT.fieldOf("fog_color").forGetter(var0x -> var0x.fogColor),
                  Codec.INT.fieldOf("water_color").forGetter(var0x -> var0x.waterColor),
                  Codec.INT.fieldOf("water_fog_color").forGetter(var0x -> var0x.waterFogColor),
                  Codec.INT.fieldOf("sky_color").forGetter(var0x -> var0x.skyColor),
                  Codec.INT.optionalFieldOf("foliage_color").forGetter(var0x -> var0x.foliageColor),
                  Codec.INT.optionalFieldOf("grass_color").forGetter(var0x -> var0x.grassColor),
                  м1$西.CODEC.optionalFieldOf("grass_color_modifier", м1$西.NONE).forGetter(var0x -> var0x.grassColorModifier),
                  А弟.CODEC.optionalFieldOf("particle").forGetter(var0x -> var0x.particle),
                  бВ.CODEC.optionalFieldOf("ambient_sound").forGetter(var0x -> var0x.ambientSound),
                  衣Г.CODEC.optionalFieldOf("mood_sound").forGetter(var0x -> var0x.moodSound),
                  ъф.CODEC.optionalFieldOf("additions_sound").forGetter(var0x -> var0x.additionsSound),
                  Бэ.CODEC.optionalFieldOf("music").forGetter(var0x -> var0x.music)
               )
               .apply(var0, м1::new)
      );
   }

   public Optional getAmbientSound() {
      return this.ambientSound;
   }

   public int getWaterFogColor() {
      return this.waterFogColor;
   }

   public int getSkyColor() {
      return this.skyColor;
   }

   private м1(
      int var1,
      int var2,
      int var3,
      int var4,
      Optional var5,
      Optional var6,
      м1$西 var7,
      Optional var8,
      Optional var9,
      Optional var10,
      Optional var11,
      Optional var12
   ) {
      this.fogColor = var1;
      this.waterColor = var2;
      this.waterFogColor = var3;
      this.skyColor = var4;
      this.foliageColor = var5;
      this.grassColor = var6;
      this.grassColorModifier = var7;
      this.particle = var8;
      this.ambientSound = var9;
      this.moodSound = var10;
      this.additionsSound = var11;
      this.music = var12;
   }

   public м1$西 getGrassColorModifier() {
      return this.grassColorModifier;
   }

   public Optional getFoliageColor() {
      return this.foliageColor;
   }

   public int getFogColor() {
      return this.fogColor;
   }
}
