package sg;

import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum вЦ implements Constable, Comparable, НO {
   static вЦ[] $VALUES = new вЦ[]{вЦ.MONSTER, вЦ.CREATURE, вЦ.AMBIENT, вЦ.WATER_CREATURE, вЦ.WATER_AMBIENT, вЦ.MISC};
   int randomDespawnDistance = 32;
   String name;
   int maxNumberOfCreature;
   boolean isPeacefulCreature;
   boolean isAnimal;
   int instantDespawnDistance;
   static Map VALUES_MAP;
   вЦ MONSTER;
   вЦ CREATURE;
   вЦ AMBIENT;
   вЦ WATER_CREATURE;
   вЦ WATER_AMBIENT;
   вЦ MISC;
   Codec CODEC;

   private вЦ(String var3, int var4, boolean var5, boolean var6, int var7) {
      this.name = var3;
      this.maxNumberOfCreature = var4;
      this.isPeacefulCreature = var5;
      this.isAnimal = var6;
      this.instantDespawnDistance = var7;
   }

   public String getName() {
      return this.name;
   }

   @Override
   public String getString() {
      return this.name;
   }

   public static вЦ getClassificationByName(String var0) {
      return (вЦ)VALUES_MAP.get(var0);
   }

   public int getMaxNumberOfCreature() {
      return this.maxNumberOfCreature;
   }

   public boolean getPeacefulCreature() {
      return this.isPeacefulCreature;
   }

   public boolean getAnimal() {
      return this.isAnimal;
   }

   public int getInstantDespawnDistance() {
      return this.instantDespawnDistance;
   }

   public int getRandomDespawnDistance() {
      return 32;
   }

   public static void т4() {
      MONSTER = new вЦ("monster", 70, false, false, 128);
      CREATURE = new вЦ("creature", 10, true, true, 128);
      AMBIENT = new вЦ("ambient", 15, true, false, 128);
      WATER_CREATURE = new вЦ("water_creature", 5, true, false, 128);
      WATER_AMBIENT = new вЦ("water_ambient", 20, true, false, 64);
      MISC = new вЦ("misc", -1, true, true, 128);
      $VALUES = $values();
      CODEC = НO.createEnumCodec(вЦ::values, вЦ::getClassificationByName);
      VALUES_MAP = Arrays.stream(values()).collect(Collectors.toMap(вЦ::getName, var0 -> (вЦ)var0));
   }
}
