package sg;

import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.ObjectArraySet;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;

public class лр implements Consumer {
   Map instanceMap;
   Set mapByUUID;
   Map mapByOperation = Maps.newEnumMap(ЭШ$西.class);
   double base;
   Фч genericAttribute;
   boolean requiresComputation;
   double modifiedValue;
   Consumer modifiedValueConsumer;

   public boolean hasModifier(ЭШ var1) {
      return this.instanceMap.get(var1.getID()) != null;
   }

   public Set getModifierListCopy() {
      return ImmutableSet.copyOf(this.instanceMap.values());
   }

   public boolean removePersistentModifier(UUID var1) {
      ЭШ var2 = this.getModifier(var1);
      if (var2 != null && this.mapByUUID.contains(var2)) {
         this.removeModifier(var2);
         return true;
      } else {
         return false;
      }
   }

   public Set getOrCreateModifiersByOperation(ЭШ$西 var1) {
      return this.mapByOperation.computeIfAbsent(var1, var0 -> Sets.newHashSet());
   }

   public void copyValuesFromInstance(лр var1) {
      this.base = var1.base;
      this.instanceMap.clear();
      this.instanceMap.putAll(var1.instanceMap);
      this.mapByUUID.clear();
      this.mapByUUID.addAll(var1.mapByUUID);
      this.mapByOperation.clear();
      var1.mapByOperation.forEach((var1x, var2) -> this.getOrCreateModifiersByOperation(var1x).addAll(var2));
      this.compute();
   }

   public void readInstances(ЛЛ var1) {
      this.base = var1.getDouble("Base");
      if (var1.contains("Modifiers", 9)) {
         Мк var2 = var1.getList("Modifiers", 10);

         for (int var3 = 0; var3 < var2.size(); var3++) {
            ЭШ var4 = ЭШ.read(var2.getCompound(var3));
            if (var4 != null) {
               this.instanceMap.put(var4.getID(), var4);
               this.getOrCreateModifiersByOperation(var4.getOperation()).add(var4);
               this.mapByUUID.add(var4);
            }
         }
      }

      this.compute();
   }

   public Фч getAttribute() {
      return this.genericAttribute;
   }

   public double getValue() {
      if (this.requiresComputation) {
         this.modifiedValue = this.computeValue();
         this.requiresComputation = false;
      }

      return this.modifiedValue;
   }

   public ЛЛ writeInstances() {
      ЛЛ var1 = new ЛЛ();
      var1.putString("Name", 2У.ATTRIBUTE.getKey(this.genericAttribute).toString());
      var1.putDouble("Base", this.base);
      if (!this.mapByUUID.isEmpty()) {
         Мк var2 = new Мк();

         for (ЭШ var4 : this.mapByUUID) {
            var2.add(var4.write());
         }

         var1.put("Modifiers", var2);
      }

      return var1;
   }

   public void applyPersistentModifier(ЭШ var1) {
      this.applyModifier(var1);
      this.mapByUUID.add(var1);
   }

   public void removeModifier(ЭШ var1) {
      this.getOrCreateModifiersByOperation(var1.getOperation()).remove(var1);
      this.instanceMap.remove(var1.getID());
      this.mapByUUID.remove(var1);
      this.compute();
   }

   protected void compute() {
      this.requiresComputation = true;
      this.modifiedValueConsumer.accept(this);
   }

   public void removeAllModifiers() {
      for (ЭШ var2 : this.getModifierListCopy()) {
         this.removeModifier(var2);
      }
   }

   private double computeValue() {
      double var1 = this.getBaseValue();

      for (ЭШ var4 : this.getModifiersByOperation(ЭШ$西.ADDITION)) {
         var1 += var4.getAmount();
      }

      double var7 = var1;

      for (ЭШ var6 : this.getModifiersByOperation(ЭШ$西.MULTIPLY_BASE)) {
         var7 += var1 * var6.getAmount();
      }

      for (ЭШ var9 : this.getModifiersByOperation(ЭШ$西.MULTIPLY_TOTAL)) {
         var7 *= 1.0 + var9.getAmount();
      }

      return this.genericAttribute.clampValue(var7);
   }

   public double getBaseValue() {
      return this.base;
   }

   private void applyModifier(ЭШ var1) {
      ЭШ var2 = this.instanceMap.putIfAbsent(var1.getID(), var1);
      if (var2 != null) {
         throw new IllegalArgumentException("Modifier is already applied on this attribute!");
      } else {
         this.getOrCreateModifiersByOperation(var1.getOperation()).add(var1);
         this.compute();
      }
   }

   public void setBaseValue(double var1) {
      if (var1 != this.base) {
         this.base = var1;
         this.compute();
      }
   }

   private Collection getModifiersByOperation(ЭШ$西 var1) {
      return this.mapByOperation.getOrDefault(var1, Collections.emptySet());
   }

   public лр(Фч var1, Consumer var2) {
      this.instanceMap = new Object2ObjectArrayMap();
      this.mapByUUID = new ObjectArraySet();
      this.requiresComputation = true;
      this.genericAttribute = var1;
      this.modifiedValueConsumer = var2;
      this.base = var1.getDefaultValue();
   }

   public void applyNonPersistentModifier(ЭШ var1) {
      this.applyModifier(var1);
   }

   public void removeModifier(UUID var1) {
      ЭШ var2 = this.getModifier(var1);
      if (var2 != null) {
         this.removeModifier(var2);
      }
   }

   public ЭШ getModifier(UUID var1) {
      return (ЭШ)this.instanceMap.get(var1);
   }
}
