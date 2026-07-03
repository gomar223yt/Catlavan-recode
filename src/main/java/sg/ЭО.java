package sg;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList.Builder;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Compressable;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapDecoder;
import com.mojang.serialization.MapEncoder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Supplier;
import java.util.stream.Stream;
import org.apache.commons.lang3.mutable.MutableObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ЭО implements Keyable, Compressable, MapDecoder, MapEncoder {
   Map taskPriorityMap;
   Set activities;
   Set defaultActivities;
   Map requiredMemoryStates;
   Map memories = Maps.newHashMap();
   Map sensors = Maps.newLinkedHashMap();
   Supplier brainCodec;
   必б fallbackActivity;
   long lastGameTime;
   С8 schedule;
   Map memoryMap;
   Logger LOGGER;

   public List getRunningTasks() {
      ObjectArrayList var1 = new ObjectArrayList();

      for (Map var3 : this.taskPriorityMap.values()) {
         for (Set var5 : var3.values()) {
            for (Юо var7 : var5) {
               if (var7.getStatus() == Юо$西.RUNNING) {
                  var1.add(var7);
               }
            }
         }
      }

      return var1;
   }

   private boolean isEmptyCollection(Object var1) {
      return var1 instanceof Collection && ((Collection)var1).isEmpty();
   }

   public Optional getTemporaryActivity() {
      for (必б var2 : this.activities) {
         if (!this.defaultActivities.contains(var2)) {
            return Optional.of(var2);
         }
      }

      return Optional.empty();
   }

   private boolean hasRequiredMemories(必б var1) {
      if (!this.requiredMemoryStates.containsKey(var1)) {
         return false;
      } else {
         for (Pair var3 : (Set)this.requiredMemoryStates.get(var1)) {
            кы var4 = (кы)var3.getFirst();
            ро var5 = (ро)var3.getSecond();
            if (!this.hasMemory(var4, var5)) {
               return false;
            }
         }

         return true;
      }
   }

   public void setMemory(кы var1, Optional var2) {
      this.replaceMemory(var1, var2.map(П衣::create));
   }

   public void registerActivity(必б var1, ImmutableList var2) {
      this.registerActivity(var1, var2, ImmutableSet.of(), Sets.newHashSet());
   }

   public boolean hasMemory(кы var1, ро var2) {
      Optional var3 = (Optional)this.memories.get(var1);
      return var3 == null ? false : var2 == ро.REGISTERED || var2 == ро.VALUE_PRESENT && var3.isPresent() || var2 == ро.VALUE_ABSENT && !var3.isPresent();
   }

   private void switchActivity(必б var1) {
      if (!this.hasActivity(var1)) {
         this.removeUnassociatedMemories(var1);
         this.activities.clear();
         this.activities.addAll(this.defaultActivities);
         this.activities.add(var1);
      }
   }

   private void tickSensors(Oм var1, ск var2) {
      for (Щы var4 : this.sensors.values()) {
         var4.tick(var1, var2);
      }
   }

   public void tick(Oм var1, ск var2) {
      this.tickMemories();
      this.tickSensors(var1, var2);
      this.startTasks(var1, var2);
      this.tickTasks(var1, var2);
   }

   public void setDefaultActivities(Set var1) {
      this.defaultActivities = var1;
   }

   public void removeMemory(кы var1) {
      this.setMemory(var1, Optional.empty());
   }

   public void replaceMemory(кы var1, Object var2, long var3) {
      this.replaceMemory(var1, Optional.of(П衣.create(var2, var3)));
   }

   public ЭО copy() {
      ЭО var1 = new ЭО(this.memories.keySet(), this.sensors.keySet(), ImmutableList.of(), this.brainCodec);

      for (Entry var3 : this.memories.entrySet()) {
         кы var4 = (кы)var3.getKey();
         if (((Optional)var3.getValue()).isPresent()) {
            var1.memories.put(var4, (Optional)var3.getValue());
         }
      }

      return var1;
   }

   public static ЭО$ф createCodec(Collection var0, Collection var1) {
      return new ЭО$ф(var0, var1);
   }

   public Optional getMemory(кы var1) {
      return ((Optional)this.memories.get(var1)).map(П衣::getValue);
   }

   private void tickMemories() {
      for (Entry var2 : this.memories.entrySet()) {
         if (((Optional)var2.getValue()).isPresent()) {
            П衣 var3 = (П衣)((Optional)var2.getValue()).get();
            var3.tick();
            if (var3.isForgotten()) {
               this.removeMemory((кы)var2.getKey());
            }
         }
      }
   }

   private void tickTasks(Oм var1, ск var2) {
      long var3 = var1.getGameTime();

      for (Юо var6 : this.getRunningTasks()) {
         var6.tick(var1, var2, var3);
      }
   }

   public void switchToFallbackActivity() {
      this.switchActivity(this.fallbackActivity);
   }

   public void setMemory(кы var1, Object var2) {
      this.setMemory(var1, Optional.ofNullable(var2));
   }

   public void registerActivity(必б var1, ImmutableList var2, Set var3) {
      this.registerActivity(var1, var2, var3, Sets.newHashSet());
   }

   public void updateActivity(long var1, long var3) {
      if (var3 - this.lastGameTime > 20L) {
         this.lastGameTime = var3;
         必б var5 = this.getSchedule().getScheduledActivity((int)(var1 % 24000L));
         if (!this.activities.contains(var5)) {
            this.switchTo(var5);
         }
      }
   }

   private void replaceMemory(кы var1, Optional var2) {
      if (this.memories.containsKey(var1)) {
         if (var2.isPresent() && this.isEmptyCollection(((П衣)var2.get()).getValue())) {
            this.removeMemory(var1);
         } else {
            this.memories.put(var1, var2);
         }
      }
   }

   public void switchActivities(List var1) {
      for (必б var3 : var1) {
         if (this.hasRequiredMemories(var3)) {
            this.switchActivity(var3);
            break;
         }
      }
   }

   public boolean hasActivity(必б var1) {
      return this.activities.contains(var1);
   }

   public void registerActivity(必б var1, int var2, ImmutableList var3) {
      this.registerActivity(var1, this.getTaskPriorityList(var2, var3));
   }

   public С8 getSchedule() {
      return this.schedule;
   }

   private void removeUnassociatedMemories(必б var1) {
      for (必б var3 : this.activities) {
         if (var3 != var1) {
            Set var4 = (Set)this.memoryMap.get(var3);
            if (var4 != null) {
               for (кы var6 : var4) {
                  this.removeMemory(var6);
               }
            }
         }
      }
   }

   public DataResult encode(DynamicOps var1) {
      return ((Codec)this.brainCodec.get()).encodeStart(var1, this);
   }

   public void registerActivity(必б var1, int var2, ImmutableList var3, кы var4) {
      ImmutableSet var5 = ImmutableSet.of(Pair.of(var4, ро.VALUE_PRESENT));
      ImmutableSet var6 = ImmutableSet.of(var4);
      this.registerActivity(var1, this.getTaskPriorityList(var2, var3), var5, var6);
   }

   private Stream createMemoryCodecs() {
      return this.memories.entrySet().stream().map(var0 -> ЭО$西.createCodec((кы)var0.getKey(), (Optional)var0.getValue()));
   }

   public boolean hasMemory(кы var1) {
      return this.hasMemory(var1, ро.VALUE_PRESENT);
   }

   public void stopAllTasks(Oм var1, ск var2) {
      long var3 = var2.world.getGameTime();

      for (Юо var6 : this.getRunningTasks()) {
         var6.stop(var1, var2, var3);
      }
   }

   private void startTasks(Oм var1, ск var2) {
      long var3 = var1.getGameTime();

      for (Map var6 : this.taskPriorityMap.values()) {
         for (Entry var8 : var6.entrySet()) {
            必б var9 = (必б)var8.getKey();
            if (this.activities.contains(var9)) {
               for (Юо var11 : (Set)var8.getValue()) {
                  if (var11.getStatus() == Юо$西.STOPPED) {
                     var11.start(var1, var2, var3);
                  }
               }
            }
         }
      }
   }

   public void switchTo(必б var1) {
      if (this.hasRequiredMemories(var1)) {
         this.switchActivity(var1);
      } else {
         this.switchToFallbackActivity();
      }
   }

   ImmutableList getTaskPriorityList(int var1, ImmutableList var2) {
      int var3 = var1;
      Builder var4 = ImmutableList.builder();
      UnmodifiableIterator var5 = var2.iterator();

      while (var5.hasNext()) {
         Юо var6 = (Юо)var5.next();
         var4.add(Pair.of(var3++, var6));
      }

      return var4.build();
   }

   public void setFallbackActivity(必б var1) {
      this.fallbackActivity = var1;
   }

   public void setSchedule(С8 var1) {
      this.schedule = var1;
   }

   public static Codec getBrainCodec(Collection var0, Collection var1) {
      MutableObject var2 = new MutableObject();
      var2.setValue(new ЭО$Л(var0, var1, var2).fieldOf("memories").codec());
      return (Codec)var2.getValue();
   }

   public boolean hasMemory(кы var1, Object var2) {
      return !this.hasMemory(var1) ? false : this.getMemory(var1).filter(var1x -> var1x.equals(var2)).isPresent();
   }

   public ЭО(Collection var1, Collection var2, ImmutableList var3, Supplier var4) {
      this.taskPriorityMap = Maps.newTreeMap();
      this.schedule = С8.EMPTY;
      this.requiredMemoryStates = Maps.newHashMap();
      this.memoryMap = Maps.newHashMap();
      this.defaultActivities = Sets.newHashSet();
      this.activities = Sets.newHashSet();
      this.fallbackActivity = 必б.IDLE;
      this.lastGameTime = -9999L;
      this.brainCodec = var4;

      for (кы var6 : var1) {
         this.memories.put(var6, Optional.empty());
      }

      for (西О var12 : var2) {
         this.sensors.put(var12, var12.getSensor());
      }

      for (Щы var13 : this.sensors.values()) {
         for (кы var8 : var13.getUsedMemories()) {
            this.memories.put(var8, Optional.empty());
         }
      }

      UnmodifiableIterator var11 = var3.iterator();

      while (var11.hasNext()) {
         ЭО$西 var14 = (ЭО$西)var11.next();
         var14.refreshMemory(this);
      }
   }

   public static void _з/* $VF was: 0з*/() {
      LOGGER = LogManager.getLogger();
   }

   private void registerActivity(必б var1, ImmutableList var2, Set var3, Set var4) {
      this.requiredMemoryStates.put(var1, var3);
      if (!var4.isEmpty()) {
         this.memoryMap.put(var1, var4);
      }

      UnmodifiableIterator var5 = var2.iterator();

      while (var5.hasNext()) {
         Pair var6 = (Pair)var5.next();
         this.taskPriorityMap
            .computeIfAbsent((Integer)var6.getFirst(), var0 -> Maps.newHashMap())
            .computeIfAbsent(var1, var0 -> Sets.newLinkedHashSet())
            .add((Юо)var6.getSecond());
      }
   }
}
