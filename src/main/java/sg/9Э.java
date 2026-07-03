package sg;

import com.google.common.base.Functions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class 9Э implements AutoCloseable {
   Map packNameToInfo = ImmutableMap.of();
   List enabled = ImmutableList.of();
   Set packFinders;
   эд$ф packInfoFactory;

   private Stream func_232620_c_(Collection var1) {
      return var1.stream().map(this.packNameToInfo::get).filter(Objects::nonNull);
   }

   @Override
   public void close() {
      this.packNameToInfo.values().forEach(эд::close);
   }

   public Collection getAllPacks() {
      return this.packNameToInfo.values();
   }

   public void setEnabledPacks(Collection var1) {
      this.enabled = this.func_232618_b_(var1);
   }

   public void reloadPacksFromFinders() {
      List var1 = this.enabled.stream().map(эд::getName).collect(ImmutableList.toImmutableList());
      this.close();
      this.packNameToInfo = this.func_232624_g_();
      this.enabled = this.func_232618_b_(var1);
   }

   public boolean func_232617_b_(String var1) {
      return this.packNameToInfo.containsKey(var1);
   }

   private List func_232618_b_(Collection var1) {
      List var2 = this.func_232620_c_(var1).collect(Collectors.toList());

      for (эд var4 : this.packNameToInfo.values()) {
         if (var4.isAlwaysEnabled() && !var2.contains(var4)) {
            var4.getPriority().insert(var2, var4, Functions.identity(), false);
         }
      }

      return ImmutableList.copyOf(var2);
   }

   public Collection func_232616_b_() {
      return this.packNameToInfo.keySet();
   }

   public Collection func_232621_d_() {
      return this.enabled.stream().map(эд::getName).collect(ImmutableSet.toImmutableSet());
   }

   public List func_232623_f_() {
      return this.enabled.stream().map(эд::getResourcePack).collect(ImmutableList.toImmutableList());
   }

   public Collection getEnabledPacks() {
      return this.enabled;
   }

   private Map func_232624_g_() {
      TreeMap var1 = Maps.newTreeMap();

      for (Ц2 var3 : this.packFinders) {
         var3.findPacks(var1x -> {
            if (var1x != null) {
               эд var2 = var1.put(var1x.getName(), var1x);
            }
         }, this.packInfoFactory);
      }

      return ImmutableMap.copyOf(var1);
   }

   public _Э/* $VF was: 9Э*/(Ц2... var1) {
      this(эд::new, var1);
   }

   public _Э/* $VF was: 9Э*/(эд$ф var1, Ц2... var2) {
      this.packInfoFactory = var1;
      this.packFinders = ImmutableSet.copyOf(var2);
   }

   public эд getPackInfo(String var1) {
      return (эд)this.packNameToInfo.get(var1);
   }
}
