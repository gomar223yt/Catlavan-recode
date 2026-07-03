package sg;

import java.util.function.Function;
import java.util.function.ToIntFunction;

public class щя$ф implements Function {
   float jumpFactor;
   boolean blocksMovement = true;
   boolean isSolid;
   до lootTable;
   щя$ж allowsSpawn;
   boolean requiresTool;
   щя$ы emmissiveRendering;
   щя$ы suffocates;
   boolean variableOpacity;
   щя$ы isOpaque;
   float slipperiness;
   float hardness;
   float resistance;
   boolean ticksRandomly;
   Function blockColors;
   щЩ material;
   ToIntFunction lightLevel;
   诶ш soundType = 诶ш.STONE;
   float speedFactor;
   boolean isAir;
   щя$ы needsPostProcessing;
   щя$ы blocksVision;

   public щя$ф jumpFactor(float var1) {
      this.jumpFactor = var1;
      return this;
   }

   public щя$ф doesNotBlockMovement() {
      this.blocksMovement = false;
      this.isSolid = false;
      return this;
   }

   public щя$ф hardnessAndResistance(float var1) {
      this.hardnessAndResistance(var1, var1);
      return this;
   }

   public static щя$ф create(щЩ var0, Function var1) {
      return new щя$ф(var0, var1);
   }

   public щя$ф zeroHardnessAndResistance() {
      return this.hardnessAndResistance(0.0F);
   }

   public щя$ф lootFrom(Лм var1) {
      this.lootTable = var1.getLootTable();
      return this;
   }

   public щя$ф setAllowsSpawn(щя$ж var1) {
      this.allowsSpawn = var1;
      return this;
   }

   public щя$ф setRequiresTool() {
      this.requiresTool = true;
      return this;
   }

   public щя$ф setEmmisiveRendering(щя$ы var1) {
      this.emmissiveRendering = var1;
      return this;
   }

   public щя$ф setSuffocates(щя$ы var1) {
      this.suffocates = var1;
      return this;
   }

   public щя$ф variableOpacity() {
      this.variableOpacity = true;
      return this;
   }

   public щя$ф notSolid() {
      this.isSolid = false;
      return this;
   }

   public щя$ф setOpaque(щя$ы var1) {
      this.isOpaque = var1;
      return this;
   }

   public щя$ф slipperiness(float var1) {
      this.slipperiness = var1;
      return this;
   }

   public щя$ф hardnessAndResistance(float var1, float var2) {
      this.hardness = var1;
      this.resistance = Math.max(0.0F, var2);
      return this;
   }

   public щя$ф noDrops() {
      this.lootTable = У2.EMPTY;
      return this;
   }

   public щя$ф tickRandomly() {
      this.ticksRandomly = true;
      return this;
   }

   public static щя$ф from(щя var0) {
      щя$ф var1 = new щя$ф(var0.material, var0.properties.blockColors);
      var1.material = var0.properties.material;
      var1.hardness = var0.properties.hardness;
      var1.resistance = var0.properties.resistance;
      var1.blocksMovement = var0.properties.blocksMovement;
      var1.ticksRandomly = var0.properties.ticksRandomly;
      var1.lightLevel = var0.properties.lightLevel;
      var1.blockColors = var0.properties.blockColors;
      var1.soundType = var0.properties.soundType;
      var1.slipperiness = var0.properties.slipperiness;
      var1.speedFactor = var0.properties.speedFactor;
      var1.variableOpacity = var0.properties.variableOpacity;
      var1.isSolid = var0.properties.isSolid;
      var1.isAir = var0.properties.isAir;
      var1.requiresTool = var0.properties.requiresTool;
      return var1;
   }

   private щя$ф(щЩ var1, Чг var2) {
      this(var1, var1x -> var2);
   }

   public щя$ф setLightLevel(ToIntFunction var1) {
      this.lightLevel = var1;
      return this;
   }

   public static щя$ф create(щЩ var0, лЗ var1) {
      return create(var0, var1.getMapColor());
   }

   public щя$ф setNeedsPostProcessing(щя$ы var1) {
      this.needsPostProcessing = var1;
      return this;
   }

   public щя$ф setAir() {
      this.isAir = true;
      return this;
   }

   public static щя$ф create(щЩ var0) {
      return create(var0, var0.getColor());
   }

   public щя$ф setBlocksVision(щя$ы var1) {
      this.blocksVision = var1;
      return this;
   }

   public static щя$ф create(щЩ var0, Чг var1) {
      return new щя$ф(var0, var1);
   }

   private щя$ф(щЩ var1, Function var2) {
      this.lightLevel = var0 -> 0;
      this.slipperiness = 0.6F;
      this.speedFactor = 1.0F;
      this.jumpFactor = 1.0F;
      this.isSolid = true;
      this.allowsSpawn = (var0, var1x, var2x, var3) -> var0.isSolidSide(var1x, var2x, 弟l.UP) && var0.getLightValue() < 14;
      this.isOpaque = (var0, var1x, var2x) -> var0.getMaterial().isOpaque() && var0.hasOpaqueCollisionShape(var1x, var2x);
      this.suffocates = (var1x, var2x, var3) -> this.material.blocksMovement() && var1x.hasOpaqueCollisionShape(var2x, var3);
      this.blocksVision = this.suffocates;
      this.needsPostProcessing = (var0, var1x, var2x) -> false;
      this.emmissiveRendering = (var0, var1x, var2x) -> false;
      this.material = var1;
      this.blockColors = var2;
   }

   public щя$ф sound(诶ш var1) {
      this.soundType = var1;
      return this;
   }

   public щя$ф speedFactor(float var1) {
      this.speedFactor = var1;
      return this;
   }
}
