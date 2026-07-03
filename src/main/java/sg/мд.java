package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Collections;
import java.util.Map;
import java.util.function.Function;

public class мд implements Constable, Comparable, НO {
   static Map UNIVERSAL_KEY_MAP;
   до parent;
   до location;

   public static мд getOrCreateRootKey(до var0) {
      return getOrCreateKey(2У.ROOT, var0);
   }

   public static Function getKeyCreator(мд var0) {
      return var1 -> getOrCreateKey(var0, var1);
   }

   public static void ЭТР() {
      UNIVERSAL_KEY_MAP = Collections.synchronizedMap(Maps.newIdentityHashMap());
   }

   private мд(до var1, до var2) {
      this.parent = var1;
      this.location = var2;
   }

   public static мд getOrCreateKey(мд var0, до var1) {
      return getOrCreateKey(var0.location, var1);
   }

   public до getLocation() {
      return this.location;
   }

   private static мд getOrCreateKey(до var0, до var1) {
      String var2 = (var0 + ":" + var1).intern();
      return UNIVERSAL_KEY_MAP.computeIfAbsent(var2, var2x -> new мд(var0, var1));
   }

   public boolean isParent(мд var1) {
      return this.parent.equals(var1.getLocation());
   }

   @Override
   public String toString() {
      return "ResourceKey[" + this.parent + " / " + this.location + "]";
   }
}
