package catlavan.util;

import java.util.function.Supplier;
import sg.1У;
import sg.цМ;

public interface EntitySpawnInfoProvider extends Supplier {
   цМ getSpawnPos();

   1У getSpawnBiome();

   String getName();

   int getHealth();

   int getUuidIndex();

   int getMaxHealth();
}
