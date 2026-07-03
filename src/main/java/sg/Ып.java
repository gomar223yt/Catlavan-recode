package sg;

import com.google.common.collect.Maps;
import it.unimi.dsi.fastutil.objects.Object2BooleanMap;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.Map;
import java.util.function.Predicate;

public class Ып implements Predicate, щй, _Ъ {
   еу level = еу.UNBOUNDED;
   ТШ gameType = ТШ.NOT_SET;
   Map statValues = Maps.newHashMap();
   Object2BooleanMap recipes = new Object2BooleanOpenHashMap();
   Map advancements = Maps.newHashMap();

   public Цг create() {
      return new Цг(this.level, this.gameType, this.statValues, this.recipes, this.advancements);
   }
}
