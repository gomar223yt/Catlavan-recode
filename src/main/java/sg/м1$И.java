package sg;

import java.lang.constant.Constable;
import java.util.Optional;
import java.util.OptionalInt;

public class м1$И implements Constable, Comparable, НO {
   Optional moodSound;
   Optional foliageColor;
   Optional grassColor;
   OptionalInt waterColor;
   Optional particle;
   OptionalInt waterFogColor;
   OptionalInt fogColor = OptionalInt.empty();
   OptionalInt skyColor;
   м1$西 grassColorModifier;
   Optional ambientSound;
   Optional additionsSound;
   Optional music;

   public м1$И setMoodSound(衣Г var1) {
      this.moodSound = Optional.of(var1);
      return this;
   }

   public м1$И withFoliageColor(int var1) {
      this.foliageColor = Optional.of(var1);
      return this;
   }

   public м1$И withGrassColor(int var1) {
      this.grassColor = Optional.of(var1);
      return this;
   }

   public м1$И setWaterColor(int var1) {
      this.waterColor = OptionalInt.of(var1);
      return this;
   }

   public м1$И setParticle(А弟 var1) {
      this.particle = Optional.of(var1);
      return this;
   }

   public м1$И setWaterFogColor(int var1) {
      this.waterFogColor = OptionalInt.of(var1);
      return this;
   }

   public м1 build() {
      return new м1(
         this.fogColor.orElseThrow(() -> new IllegalStateException("Missing 'fog' color.")),
         this.waterColor.orElseThrow(() -> new IllegalStateException("Missing 'water' color.")),
         this.waterFogColor.orElseThrow(() -> new IllegalStateException("Missing 'water fog' color.")),
         this.skyColor.orElseThrow(() -> new IllegalStateException("Missing 'sky' color.")),
         this.foliageColor,
         this.grassColor,
         this.grassColorModifier,
         this.particle,
         this.ambientSound,
         this.moodSound,
         this.additionsSound,
         this.music
      );
   }

   public м1$И setAmbientSound(бВ var1) {
      this.ambientSound = Optional.of(var1);
      return this;
   }

   public м1$И setAdditionsSound(ъф var1) {
      this.additionsSound = Optional.of(var1);
      return this;
   }

   public м1$И() {
      this.waterColor = OptionalInt.empty();
      this.waterFogColor = OptionalInt.empty();
      this.skyColor = OptionalInt.empty();
      this.foliageColor = Optional.empty();
      this.grassColor = Optional.empty();
      this.grassColorModifier = м1$西.NONE;
      this.particle = Optional.empty();
      this.ambientSound = Optional.empty();
      this.moodSound = Optional.empty();
      this.additionsSound = Optional.empty();
      this.music = Optional.empty();
   }

   public м1$И withSkyColor(int var1) {
      this.skyColor = OptionalInt.of(var1);
      return this;
   }

   public м1$И setFogColor(int var1) {
      this.fogColor = OptionalInt.of(var1);
      return this;
   }

   public м1$И setMusic(Бэ var1) {
      this.music = Optional.of(var1);
      return this;
   }

   public м1$И withGrassColorModifier(м1$西 var1) {
      this.grassColorModifier = var1;
      return this;
   }
}
