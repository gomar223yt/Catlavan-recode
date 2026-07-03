package sg;

import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.Encoder;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenCustomHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Random;
import java.util.Set;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import sg.弟Ш.西;

public class 弟Ш extends ДХ implements Encoder, Decoder, Iterable, Codec, Keyable, йй {
   BiMap registryObjects;
   BiMap keyToObjectMap;
   int nextFreeId;
   Object2IntMap entryIndexMap;
   Map objectToLifecycleMap;
   Lifecycle lifecycle;
   ObjectList entryList = new ObjectArrayList(256);
   Object[] values;
   Logger LOGGER0;

   @Override
   public Object getOrDefault(до var1) {
      return this.registryObjects.get(var1);
   }

   @Override
   public Set keySet() {
      return Collections.unmodifiableSet(this.registryObjects.keySet());
   }

   public Object validateAndRegister(OptionalInt var1, мд var2, Object var3, Lifecycle var4) {
      Validate.notNull(var2);
      Validate.notNull(var3);
      Object var5 = this.keyToObjectMap.get(var2);
      int var6;
      if (var5 == null) {
         var6 = var1.isPresent() ? var1.getAsInt() : this.nextFreeId;
      } else {
         var6 = this.entryIndexMap.getInt(var5);
         if (var1.isPresent() && var1.getAsInt() != var6) {
            throw new IllegalStateException("ID mismatch");
         }

         this.entryIndexMap.removeInt(var5);
         this.objectToLifecycleMap.remove(var5);
      }

      return this.register(var6, var2, var3, var4, false);
   }

   @Override
   public Lifecycle getLifecycle() {
      return this.lifecycle;
   }

   public Object register(мд var1, Object var2, Lifecycle var3) {
      return this.register(this.nextFreeId, var1, var2, var3);
   }

   public Object register(int var1, мд var2, Object var3, Lifecycle var4) {
      return this.register(var1, var2, var3, var4, true);
   }

   @Override
   public Lifecycle getLifecycleByRegistry(Object var1) {
      return (Lifecycle)this.objectToLifecycleMap.get(var1);
   }

   public static Codec getSimpleRegistryCodec(мд var0, Lifecycle var1, Codec var2) {
      return фР.create(var0, var1, var2);
   }

   @Override
   public Optional getOptionalKey(Object var1) {
      return Optional.ofNullable((мд)this.keyToObjectMap.inverse().get(var1));
   }

   @Override
   public Object getValueForKey(мд var1) {
      return this.keyToObjectMap.get(var1);
   }

   private Object register(int var1, мд var2, Object var3, Lifecycle var4, boolean var5) {
      Validate.notNull(var2);
      Validate.notNull(var3);
      this.entryList.size(Math.max(this.entryList.size(), var1 + 1));
      this.entryList.set(var1, var3);
      this.entryIndexMap.put(var3, var1);
      this.values = null;
      if (var5 && this.keyToObjectMap.containsKey(var2)) {
         LOGGER0.debug("Adding duplicate key '{}' to registry", var2);
      }

      if (this.registryObjects.containsValue(var3)) {
         LOGGER0.error("Adding duplicate value '{}' to registry", var3);
      }

      this.registryObjects.put(var2.getLocation(), var3);
      this.keyToObjectMap.put(var2, var3);
      this.objectToLifecycleMap.put(var3, var4);
      this.lifecycle = this.lifecycle.add(var4);
      if (this.nextFreeId <= var1) {
         this.nextFreeId = var1 + 1;
      }

      return var3;
   }

   public static void Ъс() {
      LOGGER0 = LogManager.getLogger();
   }

   @Override
   public int getId(Object var1) {
      return this.entryIndexMap.getInt(var1);
   }

   @Override
   public Object getByValue(int var1) {
      return var1 >= 0 && var1 < this.entryList.size() ? this.entryList.get(var1) : null;
   }

   public static Codec getUnboundedRegistryCodec(мд var0, Lifecycle var1, Codec var2) {
      return Codec.unboundedMap(до.CODEC.xmap(мд.getKeyCreator(var0), мд::getLocation), var2).xmap(var2x -> {
         弟Ш var3 = new 弟Ш(var0, var1);
         var2x.forEach((var2xx, var3x) -> var3.register(var2xx, var3x, var1));
         return var3;
      }, var0x -> ImmutableMap.copyOf(var0x.keyToObjectMap));
   }

   public static Codec createSimpleRegistryCodec(мд var0, Lifecycle var1, Codec var2) {
      return getRegistryEntryCodec(var0, var2.fieldOf("element")).codec().listOf().xmap(var2x -> {
         弟Ш var3 = new 弟Ш(var0, var1);

         for (西 var5 : var2x) {
            var3.register(var5.index, var5.name, var5.value, var1);
         }

         return var3;
      }, var0x -> {
         Builder var1x = ImmutableList.builder();

         for (Object var3 : var0x) {
            var1x.add(new 西((мд)var0x.getOptionalKey(var3).get(), var0x.getId(var3), var3));
         }

         return var1x.build();
      });
   }

   @Override
   public Iterator iterator() {
      return Iterators.filter(this.entryList.iterator(), Objects::nonNull);
   }

   @Override
   public до getKey(Object var1) {
      return (до)this.registryObjects.inverse().get(var1);
   }

   public static MapCodec getRegistryEntryCodec(мд var0, MapCodec var1) {
      return RecordCodecBuilder.mapCodec(
         var2 -> var2.group(
                  до.CODEC.xmap(мд.getKeyCreator(var0), мд::getLocation).fieldOf("name").forGetter(var0xx -> var0xx.name),
                  Codec.INT.fieldOf("id").forGetter(var0xx -> var0xx.index),
                  var1.forGetter(var0xx -> var0xx.value)
               )
               .apply(var2, 西::new)
      );
   }

   @Override
   public Set getEntries() {
      return Collections.unmodifiableMap(this.keyToObjectMap).entrySet();
   }

   @Override
   public boolean containsKey(до var1) {
      return this.registryObjects.containsKey(var1);
   }

   public Object getRandom(Random var1) {
      if (this.values == null) {
         Set var2 = this.registryObjects.values();
         if (var2.isEmpty()) {
            return null;
         }

         this.values = var2.toArray(new Object[var2.size()]);
      }

      return 诶У.getRandomObject(this.values, var1);
   }

   public 弟Ш(мд var1, Lifecycle var2) {
      super(var1, var2);
      this.entryIndexMap = new Object2IntOpenCustomHashMap(诶У.identityHashStrategy());
      this.entryIndexMap.defaultReturnValue(-1);
      this.registryObjects = HashBiMap.create();
      this.keyToObjectMap = HashBiMap.create();
      this.objectToLifecycleMap = Maps.newIdentityHashMap();
      this.lifecycle = var2;
   }
}
