package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;

public class ъ2 extends Гь implements МЖ {
   List SPAWN_LIST;
   List CREATURE_SPAWN_LIST;

   @Override
   public Гь$西 getStartFactory() {
      return 西к::new;
   }

   public ъ2(Codec var1) {
      super(var1);
   }

   @Override
   public List getSpawnList() {
      return SPAWN_LIST;
   }

   @Override
   public List getCreatureSpawnList() {
      return CREATURE_SPAWN_LIST;
   }

   public static void дЩ() {
      SPAWN_LIST = ImmutableList.of(new д6$ф(1Х.WITCH, 1, 1, 1));
      CREATURE_SPAWN_LIST = ImmutableList.of(new д6$ф(1Х.CAT, 1, 1, 1));
   }
}
