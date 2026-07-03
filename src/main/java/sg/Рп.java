package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Рп implements Шь {
   Map field_239313_d_;
   Map field_217713_c = Maps.newHashMap();
   西ж client;
   UUID field_217716_f;
   Logger LOGGER;

   private void func_217705_b(Ор var1) {
      int var2 = 0;
      Set var3 = this.func_217696_c(var1);
      if (var3.size() < 4) {
         func_217695_a("Owners: " + var3, var1, var2, -256);
      } else {
         func_217695_a(var3.size() + " ticket holders", var1, var2, -256);
      }

      var2++;
      Set var4 = this.func_239342_d_(var1);
      if (var4.size() < 4) {
         func_217695_a("Candidates: " + var4, var1, var2, -23296);
      } else {
         func_217695_a(var4.size() + " potential owners", var1, var2, -23296);
      }

      func_217695_a("Free tickets: " + var1.field_217757_c, var1, ++var2, -256);
      func_217695_a(var1.field_217756_b, var1, ++var2, -1);
   }

   private Set func_217696_c(Ор var1) {
      return this.func_239340_c_(var1.field_217755_a).stream().map(Ф_::getRandomObjectDescriptor).collect(Collectors.toSet());
   }

   private static void func_217695_a(String var0, Ор var1, int var2, int var3) {
      цМ var4 = var1.field_217755_a;
      func_222923_a(var0, var4, var2, var3);
   }

   public void func_217692_a(Гз var1) {
      this.field_239313_d_.put(var1.field_217747_a, var1);
   }

   private void func_229035_a_(double var1, double var3, double var5) {
      цМ var7 = new цМ(var1, var3, var5);
      this.field_239313_d_.values().forEach(var7x -> {
         if (this.func_217694_d(var7x)) {
            this.func_229038_b_(var7x, var1, var3, var5);
         }
      });

      for (цМ var9 : this.field_217713_c.keySet()) {
         if (var7.withinDistance(var9, 30.0)) {
            func_217699_b(var9);
         }
      }

      this.field_217713_c.values().forEach(var2 -> {
         if (var7.withinDistance(var2.field_217755_a, 30.0)) {
            this.func_217705_b(var2);
         }
      });
      this.func_222915_d().forEach((var2, var3x) -> {
         if (var7.withinDistance(var2, 30.0)) {
            this.func_222921_a(var2, var3x);
         }
      });
   }

   private void func_229038_b_(Гз var1, double var2, double var4, double var6) {
      boolean var8 = this.func_217703_c(var1);
      int var9 = 0;
      func_217693_a(var1.field_217750_d, var9, var1.field_217749_c, -1, 0.03F);
      var9++;
      if (var8) {
         func_217693_a(var1.field_217750_d, var9, var1.field_222928_d + " " + var1.field_222929_e + " xp", -1, 0.02F);
         var9++;
      }

      if (var8) {
         int var10 = var1.field_239349_f_ < var1.field_239350_g_ ? -23296 : -1;
         func_217693_a(
            var1.field_217750_d,
            var9,
            "health: " + String.format("%.1f", var1.field_239349_f_) + " / " + String.format("%.1f", var1.field_239350_g_),
            var10,
            0.02F
         );
         var9++;
      }

      if (var8 && !var1.field_223455_g.equals("")) {
         func_217693_a(var1.field_217750_d, var9, var1.field_223455_g, -98404, 0.02F);
         var9++;
      }

      if (var8) {
         for (String var11 : var1.field_217752_f) {
            func_217693_a(var1.field_217750_d, var9, var11, -16711681, 0.02F);
            var9++;
         }
      }

      if (var8) {
         for (String var17 : var1.field_217751_e) {
            func_217693_a(var1.field_217750_d, var9, var17, -16711936, 0.02F);
            var9++;
         }
      }

      if (var1.field_223456_i) {
         func_217693_a(var1.field_217750_d, var9, "Wants Golem", -23296, 0.02F);
         var9++;
      }

      if (var8) {
         for (String var18 : var1.field_223457_m) {
            if (var18.startsWith(var1.field_217749_c)) {
               func_217693_a(var1.field_217750_d, var9, var18, -1, 0.02F);
            } else {
               func_217693_a(var1.field_217750_d, var9, var18, -23296, 0.02F);
            }

            var9++;
         }
      }

      if (var8) {
         for (String var19 : Lists.reverse(var1.field_217753_g)) {
            func_217693_a(var1.field_217750_d, var9, var19, -3355444, 0.02F);
            var9++;
         }
      }

      if (var8) {
         this.func_229037_a_(var1, var2, var4, var6);
      }
   }

   private void func_217710_d() {
      9в.getTargetEntity(this.client.getRenderViewEntity(), 8).ifPresent(var1 -> this.field_217716_f = var1.getUniqueID());
   }

   private Collection func_239340_c_(цМ var1) {
      return this.field_239313_d_.values().stream().filter(var1x -> var1x.func_217744_a(var1)).map(Гз::func_217746_a).collect(Collectors.toSet());
   }

   private Map func_222915_d() {
      HashMap var1 = Maps.newHashMap();

      for (Гз var3 : this.field_239313_d_.values()) {
         for (цМ var5 : Iterables.concat(var3.field_217754_h, var3.field_239360_q_)) {
            if (!this.field_217713_c.containsKey(var5)) {
               var1.computeIfAbsent(var5, var0 -> Lists.newArrayList()).add(var3.field_217749_c);
            }
         }
      }

      return var1;
   }

   private boolean func_217703_c(Гз var1) {
      return Objects.equals(this.field_217716_f, var1.field_217747_a);
   }

   private Collection func_239343_d_(цМ var1) {
      return this.field_239313_d_.values().stream().filter(var1x -> var1x.func_239365_b_(var1)).map(Гз::func_217746_a).collect(Collectors.toSet());
   }

   public void func_217691_a(Ор var1) {
      this.field_217713_c.put(var1.field_217755_a, var1);
   }

   @Override
   public void clear() {
      this.field_217713_c.clear();
      this.field_239313_d_.clear();
      this.field_217716_f = null;
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      this.func_239331_b_();
      this.func_229035_a_(var3, var5, var7);
      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
      RenderSystem.disablePolygonOffset();
      if (!this.client.player.isSpectator()) {
         this.func_217710_d();
      }
   }

   private static void func_222923_a(String var0, цМ var1, int var2, int var3) {
      double var4 = 1.3;
      double var6 = 0.2;
      double var8 = (double)var1.getX() + 0.5;
      double var10 = (double)var1.getY() + 1.3 + (double)var2 * 0.2;
      double var12 = (double)var1.getZ() + 0.5;
      9в.renderText(var0, var8, var10, var12, var3, 0.02F, true, 0.0F, true);
   }

   private void func_229037_a_(Гз var1, double var2, double var4, double var6) {
      if (var1.field_222930_g != null) {
         иб.func_229032_a_(var1.field_222930_g, 0.5F, false, false, var2, var4, var6);
      }
   }

   private static void func_217693_a(зВ var0, int var1, String var2, int var3, float var4) {
      double var5 = 2.4;
      double var7 = 0.25;
      цМ var9 = new цМ(var0);
      double var10 = (double)var9.getX() + 0.5;
      double var12 = var0.getY() + 2.4 + (double)var1 * 0.25;
      double var14 = (double)var9.getZ() + 0.5;
      float var16 = 0.5F;
      9в.renderText(var2, var10, var12, var14, var3, var4, false, 0.5F, true);
   }

   public void func_217706_a(цМ var1, int var2) {
      Ор var3 = (Ор)this.field_217713_c.get(var1);
      if (var3 == null) {
         LOGGER.warn("Strange, setFreeTicketCount was called for an unknown POI: " + var1);
      } else {
         var3.field_217757_c = var2;
      }
   }

   public static void л3() {
      LOGGER = LogManager.getLogger();
   }

   private boolean func_217694_d(Гз var1) {
      п7 var2 = this.client.player;
      цМ var3 = new цМ(var2.getPosX(), var1.field_217750_d.getY(), var2.getPosZ());
      цМ var4 = new цМ(var1.field_217750_d);
      return var3.withinDistance(var4, 30.0);
   }

   private void func_239331_b_() {
      this.field_239313_d_.entrySet().removeIf(var1 -> {
         ЪЮ var2 = this.client.world.getEntityByID(((Гз)var1.getValue()).field_217748_b);
         return var2 == null || var2.removed;
      });
   }

   private void func_222921_a(цМ var1, List var2) {
      float var3 = 0.05F;
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      9в.renderBox(var1, 0.05F, 0.2F, 0.2F, 1.0F, 0.3F);
      func_222923_a(var2 + "", var1, 0, -256);
      func_222923_a("Ghost POI", var1, 1, -65536);
   }

   public Рп(西ж var1) {
      this.field_239313_d_ = Maps.newHashMap();
      this.client = var1;
   }

   private static void func_217699_b(цМ var0) {
      float var1 = 0.05F;
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      9в.renderBox(var0, 0.05F, 0.2F, 0.2F, 1.0F, 0.3F);
   }

   private Set func_239342_d_(Ор var1) {
      return this.func_239343_d_(var1.field_217755_a).stream().map(Ф_::getRandomObjectDescriptor).collect(Collectors.toSet());
   }

   public void func_217698_a(цМ var1) {
      this.field_217713_c.remove(var1);
   }
}
