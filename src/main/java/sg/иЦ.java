package sg;

import it.unimi.dsi.fastutil.objects.Object2ObjectFunction;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectSortedMap;
import java.util.Collection;
import java.util.Map;
import java.util.SequencedMap;
import java.util.Set;
import java.util.SortedMap;
import java.util.function.Function;

public interface иЦ
   extends Function,
   it.unimi.dsi.fastutil.Function,
   Object2ObjectFunction,
   Map,
   Object2ObjectMap,
   SequencedMap,
   SortedMap,
   Object2ObjectSortedMap {
   Collection getDependencies();

   УI bakeModel(必Т var1, Function var2, мМ var3, до var4);

   Collection getTextures(Function var1, Set var2);
}
