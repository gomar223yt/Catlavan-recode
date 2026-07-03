package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class ИВ implements Шь {
   Map lastUpdate = Maps.newTreeMap(Ordering.natural().reverse());
   西ж minecraft;

   public void addUpdate(long var1, цМ var3) {
      Map var4 = this.lastUpdate.computeIfAbsent(var1, var0 -> Maps.newHashMap());
      int var5 = var4.getOrDefault(var3, 0);
      var4.put(var3, var5 + 1);
   }

   ИВ(西ж var1) {
      this.minecraft = var1;
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      long var9 = this.minecraft.world.getGameTime();
      short var11 = 200;
      double var12 = 0.0025;
      HashSet var14 = Sets.newHashSet();
      HashMap var15 = Maps.newHashMap();
      5г var16 = var2.getBuffer(Аж.getLines());
      Iterator var17 = this.lastUpdate.entrySet().iterator();

      while (var17.hasNext()) {
         Entry var18 = (Entry)var17.next();
         Long var19 = (Long)var18.getKey();
         Map var20 = (Map)var18.getValue();
         long var21 = var9 - var19;
         if (var21 > 200L) {
            var17.remove();
         } else {
            for (Entry var24 : var20.entrySet()) {
               цМ var25 = (цМ)var24.getKey();
               Integer var26 = (Integer)var24.getValue();
               if (var14.add(var25)) {
                  эл var27 = new эл(цМ.ZERO)
                     .grow(0.002)
                     .shrink(0.0025 * (double)var21)
                     .offset((double)var25.getX(), (double)var25.getY(), (double)var25.getZ())
                     .offset(-var3, -var5, -var7);
                  Б弟.drawBoundingBox(var1, var16, var27.minX, var27.minY, var27.minZ, var27.maxX, var27.maxY, var27.maxZ, 1.0F, 1.0F, 1.0F, 1.0F);
                  var15.put(var25, var26);
               }
            }
         }
      }

      for (Entry var29 : var15.entrySet()) {
         цМ var30 = (цМ)var29.getKey();
         Integer var31 = (Integer)var29.getValue();
         9в.renderText(String.valueOf(var31), var30.getX(), var30.getY(), var30.getZ(), -1);
      }
   }
}
