package sg;

import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 诶6 implements Consumer {
   Map instanceMap = Maps.newHashMap();
   Set instanceSet = Sets.newHashSet();
   西0 attributeMap;
   Logger LOGGER;

   public void reapplyModifiers(Multimap var1) {
      var1.forEach((var1x, var2) -> {
         лр var3 = this.createInstanceIfAbsent(var1x);
         if (var3 != null) {
            var3.removeModifier(var2);
            var3.applyNonPersistentModifier(var2);
         }
      });
   }

   public 诶6(西0 var1) {
      this.attributeMap = var1;
   }

   public void removeModifiers(Multimap var1) {
      var1.asMap().forEach((var1x, var2) -> {
         лр var3 = (лр)this.instanceMap.get(var1x);
         if (var3 != null) {
            var2.forEach(var3::removeModifier);
         }
      });
   }

   public void refreshOnRespawn(诶6 var1) {
      var1.instanceMap.values().forEach(var1x -> {
         лр var2 = this.createInstanceIfAbsent(var1x.getAttribute());
         if (var2 != null) {
            var2.copyValuesFromInstance(var1x);
         }
      });
   }

   public Set getInstances() {
      return this.instanceSet;
   }

   public double getAttributeValue(Фч var1) {
      лр var2 = (лр)this.instanceMap.get(var1);
      return var2 != null ? var2.getValue() : this.attributeMap.getAttributeValue(var1);
   }

   public void deserialize(Мк var1) {
      for (int var2 = 0; var2 < var1.size(); var2++) {
         ЛЛ var3 = var1.getCompound(var2);
         String var4 = var3.getString("Name");
         诶У.acceptOrElse(2У.ATTRIBUTE.getOptional(до.tryCreate(var4)), var2x -> {
            лр var3x = this.createInstanceIfAbsent(var2x);
            if (var3x != null) {
               var3x.readInstances(var3);
            }
         }, () -> LOGGER.warn("Ignoring unknown attribute '{}'", var4));
      }
   }

   public boolean hasModifier(Фч var1, UUID var2) {
      лр var3 = (лр)this.instanceMap.get(var1);
      return var3 != null ? var3.getModifier(var2) != null : this.attributeMap.hasModifier(var1, var2);
   }

   public boolean hasAttributeInstance(Фч var1) {
      return this.instanceMap.get(var1) != null || this.attributeMap.hasAttribute(var1);
   }

   public Мк serialize() {
      Мк var1 = new Мк();

      for (лр var3 : this.instanceMap.values()) {
         var1.add(var3.writeInstances());
      }

      return var1;
   }

   public double getAttributeBaseValue(Фч var1) {
      лр var2 = (лр)this.instanceMap.get(var1);
      return var2 != null ? var2.getBaseValue() : this.attributeMap.getAttributeBaseValue(var1);
   }

   public Collection getWatchedInstances() {
      return this.instanceMap.values().stream().filter(var0 -> var0.getAttribute().getShouldWatch()).collect(Collectors.toList());
   }

   public double getModifierValue(Фч var1, UUID var2) {
      лр var3 = (лр)this.instanceMap.get(var1);
      return var3 != null ? var3.getModifier(var2).getAmount() : this.attributeMap.getAttributeModifierValue(var1, var2);
   }

   private void addInstance(лр var1) {
      if (var1.getAttribute().getShouldWatch()) {
         this.instanceSet.add(var1);
      }
   }

   public лр createInstanceIfAbsent(Фч var1) {
      return this.instanceMap.computeIfAbsent(var1, var1x -> this.attributeMap.createImmutableAttributeInstance(this::addInstance, var1x));
   }

   public static void ЯО() {
      LOGGER = LogManager.getLogger();
   }
}
