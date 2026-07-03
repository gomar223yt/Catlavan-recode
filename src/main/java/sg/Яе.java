package sg;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.ImmutableSet.Builder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public interface Яе extends Ж弟 {
   static Яе getTagCollectionFromMap(Map var0) {
      ImmutableBiMap var1 = ImmutableBiMap.copyOf(var0);
      return new Яе$西(var1);
   }

   Map getIDTagMap();

   default Collection getOwningTags(Object var1) {
      ArrayList var2 = Lists.newArrayList();

      for (Entry var4 : this.getIDTagMap().entrySet()) {
         if (((еъ)var4.getValue()).contains(var1)) {
            var2.add((до)var4.getKey());
         }
      }

      return var2;
   }

   static Яе getEmptyTagCollection() {
      return getTagCollectionFromMap(ImmutableBiMap.of());
   }

   static Яе readTagCollectionFromBuffer(6д var0, 2У var1) {
      HashMap var2 = Maps.newHashMap();
      int var3 = var0.readVarInt();

      for (int var4 = 0; var4 < var3; var4++) {
         до var5 = var0.readResourceLocation();
         int var6 = var0.readVarInt();
         Builder var7 = ImmutableSet.builder();

         for (int var8 = 0; var8 < var6; var8++) {
            var7.add(var1.getByValue(var0.readVarInt()));
         }

         var2.put(var5, еъ.getTagOf(var7.build()));
      }

      return getTagCollectionFromMap(var2);
   }

   default еъ get(до var1) {
      return (еъ)this.getIDTagMap().get(var1);
   }

   default Collection getRegisteredTags() {
      return this.getIDTagMap().keySet();
   }

   еъ getTagByID(до var1);

   default void writeTagCollectionToBuffer(6д var1, Ыъ var2) {
      Map var3 = this.getIDTagMap();
      var1.writeVarInt(var3.size());

      for (Entry var5 : var3.entrySet()) {
         var1.writeResourceLocation((до)var5.getKey());
         var1.writeVarInt(((еъ)var5.getValue()).getAllElements().size());

         for (Object var7 : ((еъ)var5.getValue()).getAllElements()) {
            var1.writeVarInt(var2.getId(var7));
         }
      }
   }

   default до getValidatedIdFromTag(еъ var1) {
      до var2 = this.getDirectIdFromTag(var1);
      if (var2 == null) {
         throw new IllegalStateException("Unrecognized tag");
      } else {
         return var2;
      }
   }

   до getDirectIdFromTag(еъ var1);
}
