package sg;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;

public class ФС extends уЮ implements жА, Бй {
   protected ФС(й弟 var1) {
      super(ЮЦ.BLOCK, var1, new 西西(new Long2ObjectOpenHashMap()));
   }

   @Override
   protected int getLightOrDefault(long var1) {
      long var3 = Гд.worldToSection(var1);
      1Ъ var5 = this.getArray(var3, false);
      return var5 == null ? 0 : var5.get(Гд.mask(цМ.unpackX(var1)), Гд.mask(цМ.unpackY(var1)), Гд.mask(цМ.unpackZ(var1)));
   }
}
