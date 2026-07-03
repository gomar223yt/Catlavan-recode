package sg;

import com.google.common.collect.Maps;
import com.mojang.serialization.Codec;
import java.lang.constant.Constable;
import java.util.Map;
import java.util.function.Predicate;

public enum 必Ч$西 implements Constable, Comparable, НO {
   static 必Ч$西[] $VALUES = new 必Ч$西[]{
      必Ч$西.WORLD_SURFACE_WG, 必Ч$西.WORLD_SURFACE, 必Ч$西.OCEAN_FLOOR_WG, 必Ч$西.OCEAN_FLOOR, 必Ч$西.MOTION_BLOCKING, 必Ч$西.MOTION_BLOCKING_NO_LEAVES
   };
   String id;
   必Ч$ф usage;
   Predicate heightLimitPredicate;
   static Map BY_ID;
   必Ч$西 WORLD_SURFACE_WG;
   必Ч$西 WORLD_SURFACE;
   必Ч$西 OCEAN_FLOOR_WG;
   必Ч$西 OCEAN_FLOOR;
   必Ч$西 MOTION_BLOCKING;
   必Ч$西 MOTION_BLOCKING_NO_LEAVES;
   Codec field_236078_g_;

   private 必Ч$西(String var3, 必Ч$ф var4, Predicate var5) {
      this.id = var3;
      this.usage = var4;
      this.heightLimitPredicate = var5;
   }

   public String getId() {
      return this.id;
   }

   public boolean isUsageClient() {
      return this.usage == 必Ч$ф.CLIENT;
   }

   public boolean isUsageNotWorldgen() {
      return this.usage != 必Ч$ф.WORLDGEN;
   }

   public static 必Ч$西 getTypeFromId(String var0) {
      return (必Ч$西)BY_ID.get(var0);
   }

   public Predicate getHeightLimitPredicate() {
      return this.heightLimitPredicate;
   }

   @Override
   public String getString() {
      return this.id;
   }

   public static void Лъ() {
      WORLD_SURFACE_WG = new 必Ч$西("WORLD_SURFACE_WG", 必Ч$ф.WORLDGEN, 必Ч.IS_NOT_AIR);
      WORLD_SURFACE = new 必Ч$西("WORLD_SURFACE", 必Ч$ф.CLIENT, 必Ч.IS_NOT_AIR);
      OCEAN_FLOOR_WG = new 必Ч$西("OCEAN_FLOOR_WG", 必Ч$ф.WORLDGEN, 必Ч.BLOCKS_MOVEMENT);
      OCEAN_FLOOR = new 必Ч$西("OCEAN_FLOOR", 必Ч$ф.LIVE_WORLD, 必Ч.BLOCKS_MOVEMENT);
      MOTION_BLOCKING = new 必Ч$西("MOTION_BLOCKING", 必Ч$ф.CLIENT, var0 -> var0.getMaterial().blocksMovement() || !var0.getFluidState().isEmpty());
      MOTION_BLOCKING_NO_LEAVES = new 必Ч$西(
         "MOTION_BLOCKING_NO_LEAVES",
         必Ч$ф.LIVE_WORLD,
         var0 -> (var0.getMaterial().blocksMovement() || !var0.getFluidState().isEmpty()) && !(var0.getBlock() instanceof ац)
      );
      $VALUES = $values();
      field_236078_g_ = НO.createEnumCodec(必Ч$西::values, 必Ч$西::getTypeFromId);
      BY_ID = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         for (必Ч$西 var4 : values()) {
            var0.put(var4.id, var4);
         }
      });
   }
}
