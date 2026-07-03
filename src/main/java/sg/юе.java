package sg;

import java.util.Collection;
import java.util.List;
import java.util.SequencedCollection;

public class юе extends цВ$西 implements Iterable, Collection, SequencedCollection, List, 衣弟 {
   жЭ enchantment;
   int enchantmentLevel;

   public юе(жЭ var1, int var2) {
      super(var1.getRarity().getWeight());
      this.enchantment = var1;
      this.enchantmentLevel = var2;
   }
}
