package sg;

import com.google.common.collect.ImmutableMap;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.UnboundedMapCodec;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public final class п1$ф extends п1 implements Supplier {
   Codec registryCodec;
   Map keyToSimpleRegistryMap;

   public static void зв() {
      registryCodec = getCodec();
   }

   private static Codec getCodec() {
      Codec var0 = до.CODEC.xmap(мд::getOrCreateRootKey, мд::getLocation);
      Codec var1 = var0.partialDispatch(
         "type",
         var0x -> DataResult.success(var0x.getRegistryKey()),
         var0x -> serializeRegistry(var0x).map(var1x -> 弟Ш.createSimpleRegistryCodec(var0x, Lifecycle.experimental(), var1x))
      );
      UnboundedMapCodec var2 = Codec.unboundedMap(var0, var1);
      return getSerializableCodec(var2);
   }

   private static Codec getSerializableCodec(UnboundedMapCodec var0) {
      return var0.xmap(
         п1$ф::new,
         var0x -> var0x.keyToSimpleRegistryMap
               .entrySet()
               .stream()
               .filter(var0xx -> ((п1$西)п1.registryCodecMap.get(var0xx.getKey())).hasPacketCodec())
               .collect(ImmutableMap.toImmutableMap(Entry::getKey, Entry::getValue))
      );
   }

   private static DataResult serializeRegistry(мд var0) {
      return Optional.ofNullable((п1$西)п1.registryCodecMap.get(var0))
         .map(var0x -> ((п1$西)var0x).getPacketCodec())
         .<DataResult>map(DataResult::success)
         .orElseGet(() -> DataResult.error("Unknown or not serializable registry: " + var0));
   }

   private п1$ф(Map var1) {
      this.keyToSimpleRegistryMap = var1;
   }

   public п1$ф() {
      this(п1.registryCodecMap.keySet().stream().collect(Collectors.toMap(Function.identity(), п1$ф::createStableRegistry)));
   }

   @Override
   public Optional func_230521_a_(мд var1) {
      return Optional.ofNullable((ДХ)this.keyToSimpleRegistryMap.get(var1)).map(var0 -> (ДХ)var0);
   }

   private static 弟Ш createStableRegistry(мд var0) {
      return new 弟Ш(var0, Lifecycle.stable());
   }
}
