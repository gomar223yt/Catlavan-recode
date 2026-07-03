package sg;

import catlavan.render.MatrixStack;
import com.google.common.collect.Maps;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class тК implements Шь {
   西ж minecraft;
   Map mainBoxes = Maps.newIdentityHashMap();
   Map subBoxes = Maps.newIdentityHashMap();
   Map subBoxFlags = Maps.newIdentityHashMap();

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      П诶 var9 = this.minecraft.gameRenderer.getActiveRenderInfo();
      Э诶 var10 = this.minecraft.world;
      ИУ var11 = var10.getDimensionType();
      цМ var12 = new цМ(var9.getProjectedView().x, 0.0, var9.getProjectedView().z);
      5г var13 = var2.getBuffer(Аж.getLines());
      if (this.mainBoxes.containsKey(var11)) {
         for (сЮ var15 : ((Map)this.mainBoxes.get(var11)).values()) {
            if (var12.withinDistance(var15.func_215126_f(), 500.0)) {
               Б弟.drawBoundingBox(
                  var1,
                  var13,
                  (double)var15.minX - var3,
                  (double)var15.minY - var5,
                  (double)var15.minZ - var7,
                  (double)(var15.maxX + 1) - var3,
                  (double)(var15.maxY + 1) - var5,
                  (double)(var15.maxZ + 1) - var7,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F,
                  1.0F
               );
            }
         }
      }

      if (this.subBoxes.containsKey(var11)) {
         for (Entry var20 : ((Map)this.subBoxes.get(var11)).entrySet()) {
            String var16 = (String)var20.getKey();
            сЮ var17 = (сЮ)var20.getValue();
            Boolean var18 = (Boolean)((Map)this.subBoxFlags.get(var11)).get(var16);
            if (var12.withinDistance(var17.func_215126_f(), 500.0)) {
               if (var18) {
                  Б弟.drawBoundingBox(
                     var1,
                     var13,
                     (double)var17.minX - var3,
                     (double)var17.minY - var5,
                     (double)var17.minZ - var7,
                     (double)(var17.maxX + 1) - var3,
                     (double)(var17.maxY + 1) - var5,
                     (double)(var17.maxZ + 1) - var7,
                     0.0F,
                     1.0F,
                     0.0F,
                     1.0F,
                     0.0F,
                     1.0F,
                     0.0F
                  );
               } else {
                  Б弟.drawBoundingBox(
                     var1,
                     var13,
                     (double)var17.minX - var3,
                     (double)var17.minY - var5,
                     (double)var17.minZ - var7,
                     (double)(var17.maxX + 1) - var3,
                     (double)(var17.maxY + 1) - var5,
                     (double)(var17.maxZ + 1) - var7,
                     0.0F,
                     0.0F,
                     1.0F,
                     1.0F,
                     0.0F,
                     0.0F,
                     1.0F
                  );
               }
            }
         }
      }
   }

   public void func_223454_a(сЮ var1, List var2, List var3, ИУ var4) {
      if (!this.mainBoxes.containsKey(var4)) {
         this.mainBoxes.put(var4, Maps.newHashMap());
      }

      if (!this.subBoxes.containsKey(var4)) {
         this.subBoxes.put(var4, Maps.newHashMap());
         this.subBoxFlags.put(var4, Maps.newHashMap());
      }

      ((Map)this.mainBoxes.get(var4)).put(var1.toString(), var1);

      for (int var5 = 0; var5 < var2.size(); var5++) {
         сЮ var6 = (сЮ)var2.get(var5);
         Boolean var7 = (Boolean)var3.get(var5);
         ((Map)this.subBoxes.get(var4)).put(var6.toString(), var6);
         ((Map)this.subBoxFlags.get(var4)).put(var6.toString(), var7);
      }
   }

   public тК(西ж var1) {
      this.minecraft = var1;
   }

   @Override
   public void clear() {
      this.mainBoxes.clear();
      this.subBoxes.clear();
      this.subBoxFlags.clear();
   }
}
