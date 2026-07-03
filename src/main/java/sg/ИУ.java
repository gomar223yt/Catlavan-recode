package sg;

import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.io.File;
import java.util.Optional;
import java.util.OptionalLong;

public class ИУ {
   boolean hasRaids;
   0Ц magnifier;
   OptionalLong fixedTime;
   boolean hasSkyLight;
   boolean hasCeiling;
   boolean ultrawarm;
   boolean natural;
   double coordinateScale;
   boolean hasDragonFight;
   boolean piglinSafe;
   boolean bedWorks;
   boolean respawnAnchorWorks;
   int logicalHeight;
   float ambientLight;
   до infiniburn;
   до effects;
   static ИУ END_TYPE;
   до OVERWORLD_ID;
   до THE_NETHER_ID;
   до THE_END_ID;
   Codec CODEC;
   float[] MOON_PHASE_FACTORS;
   static мд OVERWORLD;
   static мд THE_NETHER;
   static мд THE_END;
   static ИУ OVERWORLD_TYPE;
   static ИУ NETHER_TYPE;
   static мд OVERWORLD_CAVES;
   static ИУ OVERWORLD_CAVES_TYPE;
   Codec DIMENSION_TYPE_CODEC;
   float[] ambientWorldLight;

   public static File getDimensionFolder(мд var0, File var1) {
      if (var0 == Вг.OVERWORLD) {
         return var1;
      } else if (var0 == Вг.THE_END) {
         return new File(var1, "DIM1");
      } else {
         return var0 == Вг.THE_NETHER
            ? new File(var1, "DIM-1")
            : new File(var1, "dimensions/" + var0.getLocation().getNamespace() + "/" + var0.getLocation().getPath());
      }
   }

   public boolean isHasRaids() {
      return this.hasRaids;
   }

   public 0Ц getMagnifier() {
      return this.magnifier;
   }

   public float getCelestrialAngleByTime(long var1) {
      double var3 = УХ.frac((double)this.fixedTime.orElse(var1) / 24000.0 - 0.25);
      double var5 = 0.5 - Math.cos(var3 * Math.PI) / 2.0;
      return (float)(var3 * 2.0 + var5) / 3.0F;
   }

   public boolean isSame(ИУ var1) {
      return this == var1
         ? true
         : this.hasSkyLight == var1.hasSkyLight
            && this.hasCeiling == var1.hasCeiling
            && this.ultrawarm == var1.ultrawarm
            && this.natural == var1.natural
            && this.coordinateScale == var1.coordinateScale
            && this.hasDragonFight == var1.hasDragonFight
            && this.piglinSafe == var1.piglinSafe
            && this.bedWorks == var1.bedWorks
            && this.respawnAnchorWorks == var1.respawnAnchorWorks
            && this.hasRaids == var1.hasRaids
            && this.logicalHeight == var1.logicalHeight
            && Float.compare(var1.ambientLight, this.ambientLight) == 0
            && this.fixedTime.equals(var1.fixedTime)
            && this.magnifier.equals(var1.magnifier)
            && this.infiniburn.equals(var1.infiniburn)
            && this.effects.equals(var1.effects);
   }

   public String getSuffix() {
      return this.isSame(END_TYPE) ? "_end" : "";
   }

   public static void жl() {
      OVERWORLD_ID = new до("overworld");
      THE_NETHER_ID = new до("the_nether");
      THE_END_ID = new до("the_end");
      CODEC = RecordCodecBuilder.create(
         var0 -> var0.group(
                  Codec.LONG
                     .optionalFieldOf("fixed_time")
                     .xmap(
                        var0x -> var0x.map(OptionalLong::of).orElseGet(OptionalLong::empty),
                        var0x -> var0x.isPresent() ? Optional.of(var0x.getAsLong()) : Optional.empty()
                     )
                     .forGetter(var0x -> var0x.fixedTime),
                  Codec.BOOL.fieldOf("has_skylight").forGetter(ИУ::hasSkyLight),
                  Codec.BOOL.fieldOf("has_ceiling").forGetter(ИУ::getHasCeiling),
                  Codec.BOOL.fieldOf("ultrawarm").forGetter(ИУ::isUltrawarm),
                  Codec.BOOL.fieldOf("natural").forGetter(ИУ::isNatural),
                  Codec.doubleRange(1.0E-5F, 3.0E7).fieldOf("coordinate_scale").forGetter(ИУ::getCoordinateScale),
                  Codec.BOOL.fieldOf("piglin_safe").forGetter(ИУ::isPiglinSafe),
                  Codec.BOOL.fieldOf("bed_works").forGetter(ИУ::doesBedWork),
                  Codec.BOOL.fieldOf("respawn_anchor_works").forGetter(ИУ::doesRespawnAnchorWorks),
                  Codec.BOOL.fieldOf("has_raids").forGetter(ИУ::isHasRaids),
                  Codec.intRange(0, 256).fieldOf("logical_height").forGetter(ИУ::getLogicalHeight),
                  до.CODEC.fieldOf("infiniburn").forGetter(var0x -> var0x.infiniburn),
                  до.CODEC.fieldOf("effects").orElse(OVERWORLD_ID).forGetter(var0x -> var0x.effects),
                  Codec.FLOAT.fieldOf("ambient_light").forGetter(var0x -> var0x.ambientLight)
               )
               .apply(var0, ИУ::new)
      );
      MOON_PHASE_FACTORS = new float[]{1.0F, 0.75F, 0.5F, 0.25F, 0.0F, 0.25F, 0.5F, 0.75F};
      OVERWORLD = мд.getOrCreateKey(2У.DIMENSION_TYPE_KEY, new до("overworld"));
      THE_NETHER = мд.getOrCreateKey(2У.DIMENSION_TYPE_KEY, new до("the_nether"));
      THE_END = мд.getOrCreateKey(2У.DIMENSION_TYPE_KEY, new до("the_end"));
      OVERWORLD_TYPE = new ИУ(
         OptionalLong.empty(),
         true,
         false,
         false,
         true,
         1.0,
         false,
         false,
         true,
         false,
         true,
         256,
         ЛЕ.INSTANCE,
         Еи.INFINIBURN_OVERWORLD.getName(),
         OVERWORLD_ID,
         0.0F
      );
      NETHER_TYPE = new ИУ(
         OptionalLong.of(18000L),
         false,
         true,
         true,
         false,
         8.0,
         false,
         true,
         false,
         true,
         false,
         128,
         8ч.INSTANCE,
         Еи.INFINIBURN_NETHER.getName(),
         THE_NETHER_ID,
         0.1F
      );
      END_TYPE = new ИУ(
         OptionalLong.of(6000L),
         false,
         false,
         false,
         false,
         1.0,
         true,
         false,
         false,
         false,
         true,
         256,
         8ч.INSTANCE,
         Еи.INFINIBURN_END.getName(),
         THE_END_ID,
         0.0F
      );
      OVERWORLD_CAVES = мд.getOrCreateKey(2У.DIMENSION_TYPE_KEY, new до("overworld_caves"));
      OVERWORLD_CAVES_TYPE = new ИУ(
         OptionalLong.empty(),
         true,
         true,
         false,
         true,
         1.0,
         false,
         false,
         true,
         false,
         true,
         256,
         ЛЕ.INSTANCE,
         Еи.INFINIBURN_OVERWORLD.getName(),
         OVERWORLD_ID,
         0.0F
      );
      DIMENSION_TYPE_CODEC = Ял.create(2У.DIMENSION_TYPE_KEY, CODEC);
   }

   public int getMoonPhase(long var1) {
      return (int)(var1 / 24000L % 8L + 8L) % 8;
   }

   protected ИУ(
      OptionalLong var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      double var6,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      int var13,
      0Ц var14,
      до var15,
      до var16,
      float var17
   ) {
      this.fixedTime = var1;
      this.hasSkyLight = var2;
      this.hasCeiling = var3;
      this.ultrawarm = var4;
      this.natural = var5;
      this.coordinateScale = var6;
      this.hasDragonFight = var8;
      this.piglinSafe = var9;
      this.bedWorks = var10;
      this.respawnAnchorWorks = var11;
      this.hasRaids = var12;
      this.logicalHeight = var13;
      this.magnifier = var14;
      this.infiniburn = var15;
      this.effects = var16;
      this.ambientLight = var17;
      this.ambientWorldLight = defaultAmbientLightWorld(var17);
   }

   protected ИУ(
      OptionalLong var1,
      boolean var2,
      boolean var3,
      boolean var4,
      boolean var5,
      double var6,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      int var12,
      до var13,
      до var14,
      float var15
   ) {
      this(var1, var2, var3, var4, var5, var6, false, var8, var9, var10, var11, var12, 8ч.INSTANCE, var13, var14, var15);
   }

   public boolean doesHasDragonFight() {
      return this.hasDragonFight;
   }

   public static п1$ф registerTypes(п1$ф var0) {
      ДХ var1 = var0.getRegistry(2У.DIMENSION_TYPE_KEY);
      var1.register(OVERWORLD, OVERWORLD_TYPE, Lifecycle.stable());
      var1.register(OVERWORLD_CAVES, OVERWORLD_CAVES_TYPE, Lifecycle.stable());
      var1.register(THE_NETHER, NETHER_TYPE, Lifecycle.stable());
      var1.register(THE_END, END_TYPE, Lifecycle.stable());
      return var0;
   }

   public до getEffects() {
      return this.effects;
   }

   public boolean doesRespawnAnchorWorks() {
      return this.respawnAnchorWorks;
   }

   private static float[] defaultAmbientLightWorld(float var0) {
      float[] var1 = new float[16];

      for (int var2 = 0; var2 <= 15; var2++) {
         float var3 = (float)var2 / 15.0F;
         float var4 = var3 / (4.0F - 3.0F * var3);
         var1[var2] = УХ.lerp(var0, var4, 1.0F);
      }

      return var1;
   }

   public double getCoordinateScale() {
      return this.coordinateScale;
   }

   public boolean getHasCeiling() {
      return this.hasCeiling;
   }

   public boolean doesFixedTimeExist() {
      return this.fixedTime.isPresent();
   }

   public boolean doesBedWork() {
      return this.bedWorks;
   }

   public boolean isUltrawarm() {
      return this.ultrawarm;
   }

   public static double getCoordinateDifference(ИУ var0, ИУ var1) {
      double var2 = var0.getCoordinateScale();
      double var4 = var1.getCoordinateScale();
      return var2 / var4;
   }

   public float getAmbientLight(int var1) {
      return this.ambientWorldLight[var1];
   }

   public static 弟Ш getDefaultSimpleRegistry(2У var0, 2У var1, 2У var2, long var3) {
      弟Ш var5 = new 弟Ш(2У.DIMENSION_KEY, Lifecycle.experimental());
      var5.register(ф1.THE_NETHER, new ф1(() -> (ИУ)var0.getOrThrow(THE_NETHER), getNetherChunkGenerator(var1, var2, var3)), Lifecycle.stable());
      var5.register(ф1.THE_END, new ф1(() -> (ИУ)var0.getOrThrow(THE_END), getEndChunkGenerator(var1, var2, var3)), Lifecycle.stable());
      return var5;
   }

   public boolean isNatural() {
      return this.natural;
   }

   public boolean hasSkyLight() {
      return this.hasSkyLight;
   }

   public еъ isInfiniBurn() {
      еъ var1 = Еи.getCollection().get(this.infiniburn);
      return (еъ)(var1 != null ? var1 : Еи.INFINIBURN_OVERWORLD);
   }

   private static Га getEndChunkGenerator(2У var0, 2У var1, long var2) {
      return new Оя(new йЪ(var0, var2), var2, () -> (л4)var1.getOrThrow(л4.field_242737_f));
   }

   public boolean isPiglinSafe() {
      return this.piglinSafe;
   }

   private static Га getNetherChunkGenerator(2У var0, 2У var1, long var2) {
      return new Оя(Вl.DEFAULT_NETHER_PROVIDER_PRESET.build(var0, var2), var2, () -> (л4)var1.getOrThrow(л4.field_242736_e));
   }

   public int getLogicalHeight() {
      return this.logicalHeight;
   }

   public static DataResult decodeWorldKey(Dynamic var0) {
      Optional var1 = var0.asNumber().result();
      if (var1.isPresent()) {
         int var2 = ((Number)var1.get()).intValue();
         if (var2 == -1) {
            return DataResult.success(Вг.THE_NETHER);
         }

         if (var2 == 0) {
            return DataResult.success(Вг.OVERWORLD);
         }

         if (var2 == 1) {
            return DataResult.success(Вг.THE_END);
         }
      }

      return Вг.CODEC.parse(var0);
   }
}
