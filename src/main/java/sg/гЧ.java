package sg;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class гЧ implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   static ею[] TYPES;

   public static void Ры() {
      TYPES = new ею[]{жу.TYPE, фI.TYPE, Эж.TYPE, Йй.TYPE, Ув.TYPE, нх.TYPE, РШ.TYPE, ИЦ.TYPE, яф.TYPE, Мк.TYPE, ЛЛ.TYPE, йь.TYPE, 7н.TYPE};
   }

   public static ею getGetTypeByID(int var0) {
      return var0 >= 0 && var0 < TYPES.length ? TYPES[var0] : ею.getEndNBT(var0);
   }
}
