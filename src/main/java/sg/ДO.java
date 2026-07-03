package sg;

import java.lang.constant.Constable;

public enum ДO implements Constable, Comparable {
   static ДO[] $VALUES = new ДO[]{
      ДO.RAW_GENERATION,
      ДO.LAKES,
      ДO.LOCAL_MODIFICATIONS,
      ДO.UNDERGROUND_STRUCTURES,
      ДO.SURFACE_STRUCTURES,
      ДO.STRONGHOLDS,
      ДO.UNDERGROUND_ORES,
      ДO.UNDERGROUND_DECORATION,
      ДO.VEGETAL_DECORATION,
      ДO.TOP_LAYER_MODIFICATION
   };
   ДO RAW_GENERATION;
   ДO LAKES;
   ДO LOCAL_MODIFICATIONS;
   ДO UNDERGROUND_STRUCTURES;
   ДO SURFACE_STRUCTURES;
   ДO STRONGHOLDS;
   ДO UNDERGROUND_ORES;
   ДO UNDERGROUND_DECORATION;
   ДO VEGETAL_DECORATION;
   ДO TOP_LAYER_MODIFICATION;

   public static void _0/* $VF was: 70*/() {
      RAW_GENERATION = new ДO();
      LAKES = new ДO();
      LOCAL_MODIFICATIONS = new ДO();
      UNDERGROUND_STRUCTURES = new ДO();
      SURFACE_STRUCTURES = new ДO();
      STRONGHOLDS = new ДO();
      UNDERGROUND_ORES = new ДO();
      UNDERGROUND_DECORATION = new ДO();
      VEGETAL_DECORATION = new ДO();
      TOP_LAYER_MODIFICATION = new ДO();
      $VALUES = $values();
   }
}
