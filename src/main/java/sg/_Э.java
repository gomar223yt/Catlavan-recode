package sg;

import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Optional;
import java.util.Random;

public class _Э implements 0_ {
   float darknessAmbienceChance;
   Random random;
   а9 soundHandler;
   Object2ObjectArrayMap activeBiomeSoundsMap = new Object2ObjectArrayMap();
   Иц player;
   ют biomeManager;
   1У currentBiome;
   Optional currentAmbientMoodSound = Optional.empty();
   Optional currentAmbientAdditionalSound = Optional.empty();

   public float getDarknessAmbienceChance() {
      return this.darknessAmbienceChance;
   }

   @Override
   public void tick() {
      this.activeBiomeSoundsMap.values().removeIf(вЙ::isDonePlaying);
      1У var1 = this.biomeManager.getBiomeAtPosition(this.player.getPosX(), this.player.getPosY(), this.player.getPosZ());
      if (var1 != this.currentBiome) {
         this.currentBiome = var1;
         this.currentAmbientMoodSound = var1.getMoodSound();
         this.currentAmbientAdditionalSound = var1.getAdditionalAmbientSound();
         this.activeBiomeSoundsMap.values().forEach(9К::fadeOutSound);
         var1.getAmbientSound().ifPresent(var2 -> {
            9К var3 = (9К)this.activeBiomeSoundsMap.compute(var1, (var2x, var3x) -> {
               if (var3x == null) {
                  var3x = new 9К(var2);
                  this.soundHandler.play(var3x);
               }

               var3x.fadeInSound();
               return var3x;
            });
         });
      }

      this.currentAmbientAdditionalSound.ifPresent(var1x -> {
         if (this.random.nextDouble() < var1x.getChancePerTick()) {
            this.soundHandler.play(цъ.ambient(var1x.getSound()));
         }
      });
      this.currentAmbientMoodSound
         .ifPresent(
            var1x -> {
               Вг var2 = this.player.world;
               int var3 = var1x.getSearchRadius() * 2 + 1;
               цМ var4 = new цМ(
                  this.player.getPosX() + (double)this.random.nextInt(var3) - (double)var1x.getSearchRadius(),
                  this.player.getPosYEye() + (double)this.random.nextInt(var3) - (double)var1x.getSearchRadius(),
                  this.player.getPosZ() + (double)this.random.nextInt(var3) - (double)var1x.getSearchRadius()
               );
               int var5 = var2.getLightFor(ЮЦ.SKY, var4);
               if (var5 > 0) {
                  this.darknessAmbienceChance = this.darknessAmbienceChance - (float)var5 / (float)var2.getMaxLightLevel() * 0.001F;
               } else {
                  this.darknessAmbienceChance = this.darknessAmbienceChance - (float)(var2.getLightFor(ЮЦ.BLOCK, var4) - 1) / (float)var1x.getTickDelay();
               }

               if (this.darknessAmbienceChance >= 1.0F) {
                  double var6 = (double)var4.getX() + 0.5;
                  double var8 = (double)var4.getY() + 0.5;
                  double var10 = (double)var4.getZ() + 0.5;
                  double var12 = var6 - this.player.getPosX();
                  double var14 = var8 - this.player.getPosYEye();
                  double var16 = var10 - this.player.getPosZ();
                  double var18 = (double)УХ.sqrt(var12 * var12 + var14 * var14 + var16 * var16);
                  double var20 = var18 + var1x.getOffset();
                  цъ var22 = цъ.ambientWithAttenuation(
                     var1x.getSound(),
                     this.player.getPosX() + var12 / var18 * var20,
                     this.player.getPosYEye() + var14 / var18 * var20,
                     this.player.getPosZ() + var16 / var18 * var20
                  );
                  this.soundHandler.play(var22);
                  this.darknessAmbienceChance = 0.0F;
               } else {
                  this.darknessAmbienceChance = Math.max(this.darknessAmbienceChance, 0.0F);
               }
            }
         );
   }

   public _Э(Иц var1, а9 var2, ют var3) {
      this.random = var1.world.getRandom();
      this.player = var1;
      this.soundHandler = var2;
      this.biomeManager = var3;
   }
}
