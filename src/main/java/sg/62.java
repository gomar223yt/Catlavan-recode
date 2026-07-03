package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.function.Predicate;
import org.apache.commons.lang3.tuple.Pair;

public class 62 implements Predicate, щй, _Ъ {
   List patternColors = Lists.newArrayList();

   public Мк buildNBT() {
      Мк var1 = new Мк();

      for (Pair var3 : this.patternColors) {
         ЛЛ var4 = new ЛЛ();
         var4.putString("Pattern", ((Уш)var3.getLeft()).hashname);
         var4.putInt("Color", ((лЗ)var3.getRight()).getId());
         var1.add(var4);
      }

      return var1;
   }

   public 62 setPatternWithColor(Уш var1, лЗ var2) {
      this.patternColors.add(Pair.of(var1, var2));
      return this;
   }
}
