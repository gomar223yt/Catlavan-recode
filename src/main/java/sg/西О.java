package sg;

import java.util.function.Supplier;

public class 西О implements Supplier {
   西О DUMMY;
   西О NEAREST_ITEMS;
   西О NEAREST_LIVING_ENTITIES;
   西О NEAREST_PLAYERS;
   西О NEAREST_BED;
   西О HURT_BY;
   西О VILLAGER_HOSTILES;
   西О VILLAGER_BABIES;
   西О SECONDARY_POIS;
   西О GOLEM_DETECTED;
   西О PIGLIN_SPECIFIC_SENSOR;
   西О PIGLIN_BRUTE_SPECIFIC_SENSOR;
   西О HOGLIN_SPECIFIC_SENSOR;
   西О NEAREST_ADULT;
   Supplier sensorSupplier;

   private static 西О register(String var0, Supplier var1) {
      return (西О)2У.register(2У.SENSOR_TYPE, new до(var0), new 西О(var1));
   }

   public static void иУ() {
      DUMMY = register("dummy", пТ::new);
      NEAREST_ITEMS = register("nearest_items", 6I::new);
      NEAREST_LIVING_ENTITIES = register("nearest_living_entities", Ая::new);
      NEAREST_PLAYERS = register("nearest_players", Iъ::new);
      NEAREST_BED = register("nearest_bed", 必Й::new);
      HURT_BY = register("hurt_by", Тг::new);
      VILLAGER_HOSTILES = register("villager_hostiles", рТ::new);
      VILLAGER_BABIES = register("villager_babies", с必::new);
      SECONDARY_POIS = register("secondary_pois", Гм::new);
      GOLEM_DETECTED = register("golem_detected", хУ::new);
      PIGLIN_SPECIFIC_SENSOR = register("piglin_specific_sensor", ед::new);
      PIGLIN_BRUTE_SPECIFIC_SENSOR = register("piglin_brute_specific_sensor", ц3::new);
      HOGLIN_SPECIFIC_SENSOR = register("hoglin_specific_sensor", ыР::new);
      NEAREST_ADULT = register("nearest_adult", Во::new);
   }

   public Щы getSensor() {
      return (Щы)this.sensorSupplier.get();
   }

   private 西О(Supplier var1) {
      this.sensorSupplier = var1;
   }
}
