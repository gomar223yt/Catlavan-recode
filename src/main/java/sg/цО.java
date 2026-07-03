package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class цО implements Supplier {
   List structures;
   Logger LOGGER;
   List features;
   Supplier surfaceBuilder;
   Map carvers;
   List flowerFeatures;
   цО DEFAULT_SETTINGS;
   MapCodec CODEC;

   public boolean hasStructure(Гь var1) {
      return this.structures.stream().anyMatch(var1x -> ((сI)var1x.get()).field_236268_b_ == var1);
   }

   private цО(Supplier var1, Map var2, List var3, List var4) {
      this.surfaceBuilder = var1;
      this.carvers = var2;
      this.features = var3;
      this.structures = var4;
      this.flowerFeatures = var3.stream()
         .flatMap(Collection::stream)
         .map(Supplier::get)
         .flatMap(ьу::func_242768_d)
         .filter(var0 -> var0.feature == нЧ.FLOWER)
         .collect(ImmutableList.toImmutableList());
   }

   public List getFlowerFeatures() {
      return this.flowerFeatures;
   }

   public List getFeatures() {
      return this.features;
   }

   public Supplier getSurfaceBuilder() {
      return this.surfaceBuilder;
   }

   public List getCarvers(Ъ5$西 var1) {
      return (List)this.carvers.getOrDefault(var1, ImmutableList.of());
   }

   public 西Т getSurfaceBuilderConfig() {
      return ((ф5)this.surfaceBuilder.get()).getConfig();
   }

   public сI getStructure(сI var1) {
      return (сI)DataFixUtils.orElse(this.structures.stream().map(Supplier::get).filter(var1x -> var1x.field_236268_b_ == var1.field_236268_b_).findAny(), var1);
   }

   public Collection getStructures() {
      return this.structures;
   }

   public static void рЭ() {
      LOGGER = LogManager.getLogger();
      DEFAULT_SETTINGS = new цО(() -> чЧ.field_244184_p, ImmutableMap.of(), ImmutableList.of(), ImmutableList.of());
      CODEC = RecordCodecBuilder.mapCodec(
         var0 -> var0.group(
                  ф5.field_244393_b_.fieldOf("surface_builder").forGetter(var0x -> var0x.surfaceBuilder),
                  Codec.simpleMap(
                        Ъ5$西.field_236074_c_, 0Л.field_242759_c.promotePartial(诶У.func_240982_a_("Carver: ", LOGGER::error)), НO.createKeyable(Ъ5$西.values())
                     )
                     .fieldOf("carvers")
                     .forGetter(var0x -> var0x.carvers),
                  ьу.field_242764_c
                     .promotePartial(诶У.func_240982_a_("Feature: ", LOGGER::error))
                     .listOf()
                     .fieldOf("features")
                     .forGetter(var0x -> var0x.features),
                  сI.field_242770_c
                     .promotePartial(诶У.func_240982_a_("Structure start: ", LOGGER::error))
                     .fieldOf("starts")
                     .forGetter(var0x -> var0x.structures)
               )
               .apply(var0, цО::new)
      );
   }
}
