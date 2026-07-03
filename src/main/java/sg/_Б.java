package sg;

import com.google.common.base.Splitter;
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFix;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.TypeRewriteRule;
import com.mojang.datafixers.schemas.Schema;
import com.mojang.serialization.Dynamic;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;
import org.apache.commons.lang3.math.NumberUtils;

public class _Б extends DataFix implements BiFunction {
   Splitter field_199185_e;
   Splitter field_199181_a;
   Splitter field_199183_c;
   Splitter field_199184_d;
   Splitter field_199182_b;

   public _Б(Schema var1, boolean var2) {
      super(var1, var2);
   }

   String fixString(String var1) {
      if (var1.isEmpty()) {
         return "minecraft:bedrock,2*minecraft:dirt,minecraft:grass_block;1;village";
      } else {
         Iterator var2 = field_199181_a.split(var1).iterator();
         String var3 = (String)var2.next();
         int var4;
         String var5;
         if (var2.hasNext()) {
            var4 = NumberUtils.toInt(var3, 0);
            var5 = (String)var2.next();
         } else {
            var4 = 0;
            var5 = var3;
         }

         if (var4 >= 0 && var4 <= 3) {
            StringBuilder var6 = new StringBuilder();
            Splitter var7 = var4 < 3 ? field_199183_c : field_199184_d;
            var6.append(StreamSupport.<String>stream(field_199182_b.split(var5).spliterator(), false).map(var2x -> {
               List var3x = var7.splitToList(var2x);
               int var4x;
               String var5x;
               if (var3x.size() == 2) {
                  var4x = NumberUtils.toInt((String)var3x.get(0));
                  var5x = (String)var3x.get(1);
               } else {
                  var4x = 1;
                  var5x = (String)var3x.get(0);
               }

               List var6x = field_199185_e.splitToList(var5x);
               int var7x = ((String)var6x.get(0)).equals("minecraft") ? 1 : 0;
               String var8 = (String)var6x.get(var7x);
               int var9 = var4 == 3 ? Ч必.getBlockId("minecraft:" + var8) : NumberUtils.toInt(var8, 0);
               int var10 = var7x + 1;
               int var11 = var6x.size() > var10 ? NumberUtils.toInt((String)var6x.get(var10), 0) : 0;
               return (var4x == 1 ? "" : var4x + "*") + бO.getFixedNBTForID(var9 << 4 | var11).get("Name").asString("");
            }).collect(Collectors.joining(",")));

            while (var2.hasNext()) {
               var6.append(';').append((String)var2.next());
            }

            return var6.toString();
         } else {
            return "minecraft:bedrock,2*minecraft:dirt,minecraft:grass_block;1;village";
         }
      }
   }

   public TypeRewriteRule makeRule() {
      return this.fixTypeEverywhereTyped(
         "LevelFlatGeneratorInfoFix", this.getInputSchema().getType(7з.LEVEL), var1 -> var1.update(DSL.remainderFinder(), this::fix)
      );
   }

   private Dynamic fix(Dynamic var1) {
      return var1.get("generatorName").asString("").equalsIgnoreCase("flat")
         ? var1.update(
            "generatorOptions",
            var1x -> (Dynamic)DataFixUtils.orElse(var1x.asString().map(this::fixString).map(var1xx -> var1x.createString(var1xx)).result(), var1x)
         )
         : var1;
   }

   public static void Ые() {
      field_199181_a = Splitter.on(';').limit(5);
      field_199182_b = Splitter.on(',');
      field_199183_c = Splitter.on('x').limit(2);
      field_199184_d = Splitter.on('*').limit(2);
      field_199185_e = Splitter.on(':').limit(3);
   }
}
