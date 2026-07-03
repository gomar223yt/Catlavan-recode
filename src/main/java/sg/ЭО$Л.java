package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.serialization.Compressable;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import com.mojang.serialization.MapLike;
import com.mojang.serialization.RecordBuilder;
import java.util.Collection;
import java.util.Optional;
import java.util.stream.Stream;
import org.apache.commons.lang3.mutable.MutableObject;

class ЭО$Л extends MapCodec implements Keyable, Compressable, MapDecoder, MapEncoder {
   Collection val$memoryTypes;
   Collection val$sensorTypes;
   MutableObject val$mutableobject;

   public Stream keys(DynamicOps var1) {
      return this.val$memoryTypes
         .stream()
         .flatMap(var0 -> 诶У.streamOptional(var0.getMemoryCodec().map(var1x -> 2У.MEMORY_MODULE_TYPE.getKey(var0))))
         .map(var1x -> var1.createString(var1x.toString()));
   }

   private DataResult decodeMemory(кы var1, DynamicOps var2, Object var3) {
      return var1.getMemoryCodec()
         .<DataResult>map(DataResult::success)
         .orElseGet(() -> DataResult.error("No codec for memory: " + var1))
         .flatMap(var2x -> var2x.parse(var2, var3))
         .map(var1x -> new ЭО$西(var1, Optional.of(var1x)));
   }

   public DataResult decode(DynamicOps var1, MapLike var2) {
      MutableObject var3 = new MutableObject(DataResult.success(ImmutableList.builder()));
      var2.entries().forEach(var3x -> {
         DataResult var4x = 2У.MEMORY_MODULE_TYPE.parse(var1, var3x.getFirst());
         DataResult var5 = var4x.flatMap(var3xx -> this.decodeMemory(var3xx, var1, var3x.getSecond()));
         var3.setValue(((DataResult)var3.getValue()).apply2(Builder::add, var5));
      });
      ImmutableList var4 = ((DataResult)var3.getValue()).resultOrPartial(ЭО.LOGGER::error).<ImmutableList>map(Builder::build).orElseGet(ImmutableList::of);
      return DataResult.success(new ЭО(this.val$memoryTypes, this.val$sensorTypes, var4, this.val$mutableobject::getValue));
   }

   public RecordBuilder encode(ЭО var1, DynamicOps var2, RecordBuilder var3) {
      var1.createMemoryCodecs().forEach(var2x -> var2x.encode(var2, var3));
      return var3;
   }

   ЭО$Л(Collection var1, Collection var2, MutableObject var3) {
      this.val$memoryTypes = var1;
      this.val$sensorTypes = var2;
      this.val$mutableobject = var3;
      super();
   }
}
