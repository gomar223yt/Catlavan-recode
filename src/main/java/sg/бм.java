package sg;

import catlavan.lib.optifine.Config;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.lang.constant.Constable;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class бм implements Constable, Comparable {
   List overrides = Lists.newArrayList();
   List overrideBakedModels;
   хМ itemOverrideCache;
   бм EMPTY;
   static до lastModelLocation;

   public бм(必Т var1, иЦ var2, Function var3, Function var4, List var5) {
      this.overrideBakedModels = var5.stream().map(var4x -> {
         иЦ var5x = (иЦ)var3.apply(var4x.getLocation());
         return Objects.equals(var5x, var2) ? null : var1.getBakedModel(var4x.getLocation(), Уд.X0_Y0, var4);
      }).collect(Collectors.toList());
      Collections.reverse(this.overrideBakedModels);

      for (int var6 = var5.size() - 1; var6 >= 0; var6--) {
         this.overrides.add((ь6)var5.get(var6));
      }

      if (this.overrides.size() > 65) {
         this.itemOverrideCache = хМ.ф(this.overrides);
      }
   }

   public static void ир() {
      EMPTY = new бм();
      lastModelLocation = null;
   }

   public УI getOverrideModel(УI var1, мЕ var2, Э诶 var3, ск var4) {
      boolean var5 = Config.isCustomSkyEnabled();
      if (var5) {
         lastModelLocation = null;
      }

      if (!this.overrides.isEmpty()) {
         if (this.itemOverrideCache != null) {
            Integer var6 = this.itemOverrideCache.е(var2, var3, var4);
            if (var6 != null) {
               int var10 = var6;
               if (var10 >= 0 && var10 < this.overrideBakedModels.size()) {
                  if (var5) {
                     lastModelLocation = ((ь6)this.overrides.get(var10)).getLocation();
                  }

                  УI var11 = (УI)this.overrideBakedModels.get(var10);
                  if (var11 != null) {
                     return var11;
                  }
               }

               return var1;
            }
         }

         for (int var9 = 0; var9 < this.overrides.size(); var9++) {
            ь6 var7 = (ь6)this.overrides.get(var9);
            if (var7.matchesOverride(var2, var3, var4)) {
               УI var8 = (УI)this.overrideBakedModels.get(var9);
               if (var5) {
                  lastModelLocation = var7.getLocation();
               }

               if (this.itemOverrideCache != null) {
                  this.itemOverrideCache.ф(var2, var3, var4, var9);
               }

               if (var8 == null) {
                  return var1;
               }

               return var8;
            }
         }

         if (this.itemOverrideCache != null) {
            this.itemOverrideCache.ф(var2, var3, var4, хМ.й);
         }
      }

      return var1;
   }

   public бм(必Т var1, вЬ var2, Function var3, List var4) {
      this(var1, var2, var3, var1.getSpriteMap()::getSprite, var4);
   }

   private бм() {
      this.overrideBakedModels = Collections.emptyList();
   }

   public ImmutableList getOverrides() {
      return ImmutableList.copyOf(this.overrides);
   }
}
