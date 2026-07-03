package sg;

import java.lang.constant.Constable;

public final class щЩ implements Constable, Comparable {
   Чг color;
   boolean isLiquid;
   boolean isSolid;
   boolean blocksMovement;
   boolean isOpaque;
   boolean flammable;
   boolean replaceable;
   Б9 pushReaction;
   щЩ AIR;
   щЩ STRUCTURE_VOID;
   щЩ PORTAL;
   щЩ CARPET;
   щЩ PLANTS;
   щЩ OCEAN_PLANT;
   щЩ TALL_PLANTS;
   щЩ NETHER_PLANTS;
   щЩ SEA_GRASS;
   щЩ WATER;
   щЩ BUBBLE_COLUMN;
   щЩ LAVA;
   щЩ SNOW;
   щЩ FIRE;
   щЩ MISCELLANEOUS;
   щЩ WEB;
   щЩ REDSTONE_LIGHT;
   щЩ CLAY;
   щЩ EARTH;
   щЩ ORGANIC;
   щЩ PACKED_ICE;
   щЩ SAND;
   щЩ SPONGE;
   щЩ SHULKER;
   щЩ WOOD;
   щЩ NETHER_WOOD;
   щЩ BAMBOO_SAPLING;
   щЩ BAMBOO;
   щЩ WOOL;
   щЩ TNT;
   щЩ LEAVES;
   щЩ GLASS;
   щЩ ICE;
   щЩ CACTUS;
   щЩ ROCK;
   щЩ IRON;
   щЩ SNOW_BLOCK;
   щЩ ANVIL;
   щЩ BARRIER;
   щЩ PISTON;
   щЩ CORAL;
   щЩ GOURD;
   щЩ DRAGON_EGG;
   щЩ CAKE;

   public щЩ(Чг var1, boolean var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, Б9 var8) {
      this.color = var1;
      this.isLiquid = var2;
      this.isSolid = var3;
      this.blocksMovement = var4;
      this.isOpaque = var5;
      this.flammable = var6;
      this.replaceable = var7;
      this.pushReaction = var8;
   }

   public boolean blocksMovement() {
      return this.blocksMovement;
   }

   public Б9 getPushReaction() {
      return this.pushReaction;
   }

   public boolean isSolid() {
      return this.isSolid;
   }

   public boolean isFlammable() {
      return this.flammable;
   }

   public boolean isOpaque() {
      return this.isOpaque;
   }

   public Чг getColor() {
      return this.color;
   }

   public boolean isLiquid() {
      return this.isLiquid;
   }

   public boolean isReplaceable() {
      return this.replaceable;
   }

   public static void юЖТ() {
      AIR = new щЩ$西(Чг.AIR).doesNotBlockMovement().notOpaque().notSolid().replaceable().build();
      STRUCTURE_VOID = new щЩ$西(Чг.AIR).doesNotBlockMovement().notOpaque().notSolid().replaceable().build();
      PORTAL = new щЩ$西(Чг.AIR).doesNotBlockMovement().notOpaque().notSolid().pushBlocks().build();
      CARPET = new щЩ$西(Чг.WOOL).doesNotBlockMovement().notOpaque().notSolid().flammable().build();
      PLANTS = new щЩ$西(Чг.FOLIAGE).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().build();
      OCEAN_PLANT = new щЩ$西(Чг.WATER).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().build();
      TALL_PLANTS = new щЩ$西(Чг.FOLIAGE).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().flammable().build();
      NETHER_PLANTS = new щЩ$西(Чг.FOLIAGE).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().build();
      SEA_GRASS = new щЩ$西(Чг.WATER).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().build();
      WATER = new щЩ$西(Чг.WATER).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().liquid().build();
      BUBBLE_COLUMN = new щЩ$西(Чг.WATER).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().liquid().build();
      LAVA = new щЩ$西(Чг.TNT).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().liquid().build();
      SNOW = new щЩ$西(Чг.SNOW).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().build();
      FIRE = new щЩ$西(Чг.AIR).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().replaceable().build();
      MISCELLANEOUS = new щЩ$西(Чг.AIR).doesNotBlockMovement().notOpaque().notSolid().pushDestroys().build();
      WEB = new щЩ$西(Чг.WOOL).doesNotBlockMovement().notOpaque().pushDestroys().build();
      REDSTONE_LIGHT = new щЩ$西(Чг.AIR).build();
      CLAY = new щЩ$西(Чг.CLAY).build();
      EARTH = new щЩ$西(Чг.DIRT).build();
      ORGANIC = new щЩ$西(Чг.GRASS).build();
      PACKED_ICE = new щЩ$西(Чг.ICE).build();
      SAND = new щЩ$西(Чг.SAND).build();
      SPONGE = new щЩ$西(Чг.YELLOW).build();
      SHULKER = new щЩ$西(Чг.PURPLE).build();
      WOOD = new щЩ$西(Чг.WOOD).flammable().build();
      NETHER_WOOD = new щЩ$西(Чг.WOOD).build();
      BAMBOO_SAPLING = new щЩ$西(Чг.WOOD).flammable().pushDestroys().doesNotBlockMovement().build();
      BAMBOO = new щЩ$西(Чг.WOOD).flammable().pushDestroys().build();
      WOOL = new щЩ$西(Чг.WOOL).flammable().build();
      TNT = new щЩ$西(Чг.TNT).flammable().notOpaque().build();
      LEAVES = new щЩ$西(Чг.FOLIAGE).flammable().notOpaque().pushDestroys().build();
      GLASS = new щЩ$西(Чг.AIR).notOpaque().build();
      ICE = new щЩ$西(Чг.ICE).notOpaque().build();
      CACTUS = new щЩ$西(Чг.FOLIAGE).notOpaque().pushDestroys().build();
      ROCK = new щЩ$西(Чг.STONE).build();
      IRON = new щЩ$西(Чг.IRON).build();
      SNOW_BLOCK = new щЩ$西(Чг.SNOW).build();
      ANVIL = new щЩ$西(Чг.IRON).pushBlocks().build();
      BARRIER = new щЩ$西(Чг.AIR).pushBlocks().build();
      PISTON = new щЩ$西(Чг.STONE).pushBlocks().build();
      CORAL = new щЩ$西(Чг.FOLIAGE).pushDestroys().build();
      GOURD = new щЩ$西(Чг.FOLIAGE).pushDestroys().build();
      DRAGON_EGG = new щЩ$西(Чг.FOLIAGE).pushDestroys().build();
      CAKE = new щЩ$西(Чг.AIR).pushDestroys().build();
   }
}
