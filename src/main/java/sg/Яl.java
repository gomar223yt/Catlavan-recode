package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class Яl extends Лм implements Ж弟 {
   Лм mimickedBlock;
   static Map normalToInfectedMap;

   public Лм getMimickedBlock() {
      return this.mimickedBlock;
   }

   public static void мя() {
      normalToInfectedMap = Maps.newIdentityHashMap();
   }

   public Яl(Лм var1, щя$ф var2) {
      super(var2);
      this.mimickedBlock = var1;
      normalToInfectedMap.put(var1, this);
   }

   @Override
   public void onExplosionDestroy(Вг var1, цМ var2, 6ю var3) {
      if (var1 instanceof Oм) {
         this.spawnSilverFish((Oм)var1, var2);
      }
   }

   public static boolean canContainSilverfish(йщ var0) {
      return normalToInfectedMap.containsKey(var0.getBlock());
   }

   private void spawnSilverFish(Oм var1, цМ var2) {
      必ж var3 = (必ж)1Х.SILVERFISH.create(var1);
      var3.setLocationAndAngles((double)var2.getX() + 0.5, (double)var2.getY(), (double)var2.getZ() + 0.5, 0.0F, 0.0F);
      var1.addEntity(var3);
      var3.spawnExplosionParticle();
   }

   @Override
   public void spawnAdditionalDrops(йщ var1, Oм var2, цМ var3, мЕ var4) {
      super.spawnAdditionalDrops(var1, var2, var3, var4);
      if (var2.getGameRules().getBoolean(вЯ.DO_TILE_DROPS) && ЯО.getEnchantmentLevel(Пъ.SILK_TOUCH, var4) == 0) {
         this.spawnSilverFish(var2, var3);
      }
   }

   public static йщ infest(Лм var0) {
      return ((Лм)normalToInfectedMap.get(var0)).getDefaultState();
   }
}
