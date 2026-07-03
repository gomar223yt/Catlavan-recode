package sg;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Stream;

public class Щу implements Яе {
   static Map idToRegistryMap;

   public static Multimap validateTags(ца var0) {
      HashMultimap var1 = HashMultimap.create();
      idToRegistryMap.forEach((var2, var3) -> var1.putAll(var2, var3.getTagIdsFromSupplier(var0)));
      return var1;
   }

   public static void БГ() {
      idToRegistryMap = Maps.newHashMap();
   }

   public static зю create(до var0, Function var1) {
      зю var2 = new зю(var1);
      зю var3 = idToRegistryMap.putIfAbsent(var0, var2);
      if (var3 != null) {
         throw new IllegalStateException("Duplicate entry for static tag collection: " + var0);
      } else {
         return var2;
      }
   }

   public static void fetchTags() {
      idToRegistryMap.values().forEach(зю::fetchTags);
   }

   public static void fetchTags(ца var0) {
      idToRegistryMap.values().forEach(var1 -> var1.fetchTags(var0));
   }

   public static void checkHelperRegistrations() {
      зю[] var0 = new зю[]{Еи.collection, П_.collection, оI.collection, 7ч.tagCollection};
      boolean var1 = Stream.of(var0).anyMatch(var0x -> !idToRegistryMap.containsValue(var0x));
      if (var1) {
         throw new IllegalStateException("Missing helper registrations");
      }
   }
}
