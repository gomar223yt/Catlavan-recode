package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

public class 必О implements Шь {
   西ж field_228958_a_;
   Map field_228960_c_;
   UUID field_228961_d_;
   Map field_228959_b_ = Maps.newHashMap();

   private void func_228997_i_() {
      9в.getTargetEntity(this.field_228958_a_.getRenderViewEntity(), 8).ifPresent(var1 -> this.field_228961_d_ = var1.getUniqueID());
   }

   private Collection func_228983_b_(цМ var1) {
      return this.field_228960_c_.values().stream().filter(var1x -> var1x.func_229008_a_(var1)).map(8Ж::func_229007_a_).collect(Collectors.toSet());
   }

   private static void func_228975_a_(String var0, 5ж var1, int var2, int var3) {
      цМ var4 = var1.field_229011_a_;
      func_228976_a_(var0, var4, var2, var3);
   }

   private П诶 func_228995_g_() {
      return this.field_228958_a_.gameRenderer.getActiveRenderInfo();
   }

   private boolean func_228990_d_(8Ж var1) {
      return Objects.equals(this.field_228961_d_, var1.field_228998_a_);
   }

   private void func_228981_b_() {
      this.field_228960_c_.entrySet().removeIf(var1 -> this.field_228958_a_.world.getEntityByID(((8Ж)var1.getValue()).field_228999_b_) == null);
   }

   private String func_228965_a_(8Ж var1, цМ var2) {
      float var3 = УХ.sqrt(var2.distanceSq(var1.field_229000_c_.getX(), var1.field_229000_c_.getY(), var1.field_229000_c_.getZ(), true));
      double var4 = (double)Math.round(var3 * 10.0F) / 10.0;
      return var2.getCoordinatesAsString() + " (dist " + var4 + ")";
   }

   private static void func_228974_a_(зВ var0, int var1, String var2, int var3, float var4) {
      double var5 = 2.4;
      double var7 = 0.25;
      цМ var9 = new цМ(var0);
      double var10 = (double)var9.getX() + 0.5;
      double var12 = var0.getY() + 2.4 + (double)var1 * 0.25;
      double var14 = (double)var9.getZ() + 0.5;
      float var16 = 0.5F;
      9в.renderText(var2, var10, var12, var14, var3, var4, false, 0.5F, true);
   }

   private static String func_228977_a_(Collection var0) {
      if (var0.isEmpty()) {
         return "-";
      } else {
         return var0.size() > 3 ? var0.size() + " bees" : var0.stream().map(Ф_::getRandomObjectDescriptor).collect(Collectors.toSet()).toString();
      }
   }

   private static void func_228968_a_(цМ var0) {
      float var1 = 0.05F;
      func_228969_a_(var0, 0.05F, 0.2F, 0.2F, 1.0F, 0.3F);
   }

   private static void func_228976_a_(String var0, цМ var1, int var2, int var3) {
      double var4 = 1.3;
      double var6 = 0.2;
      double var8 = (double)var1.getX() + 0.5;
      double var10 = (double)var1.getY() + 1.3 + (double)var2 * 0.2;
      double var12 = (double)var1.getZ() + 0.5;
      9в.renderText(var0, var8, var10, var12, var3, 0.02F, true, 0.0F, true);
   }

   private boolean func_228992_e_(8Ж var1) {
      п7 var2 = this.field_228958_a_.player;
      цМ var3 = new цМ(var2.getPosX(), var1.field_229000_c_.getY(), var2.getPosZ());
      цМ var4 = new цМ(var1.field_229000_c_);
      return var3.withinDistance(var4, 30.0);
   }

   private Map func_228991_e_() {
      HashMap var1 = Maps.newHashMap();
      this.field_228960_c_
         .values()
         .forEach(var1x -> var1x.field_229006_i_.forEach(var2 -> var1.computeIfAbsent(var2, var0xx -> Sets.newHashSet()).add(var1x.func_229007_a_())));
      return var1;
   }

   @Override
   public void render(MatrixStack var1, ЫК var2, double var3, double var5, double var7) {
      RenderSystem.disableDepthMask();
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      RenderSystem.enableTexture();
      this.func_228987_c_();
      this.func_228981_b_();
      this.func_228989_d_();
      RenderSystem.disableScissorTest();
      RenderSystem.enableCull();
      RenderSystem.disablePolygonOffset();
      if (!this.field_228958_a_.player.isSpectator()) {
         this.func_228997_i_();
      }
   }

   private void func_228987_c_() {
      long var1 = this.field_228958_a_.world.getGameTime() - 20L;
      this.field_228959_b_.entrySet().removeIf(var2 -> ((5ж)var2.getValue()).field_229016_f_ < var1);
   }

   public void func_228964_a_(8Ж var1) {
      this.field_228960_c_.put(var1.field_228998_a_, var1);
   }

   private void func_228989_d_() {
      цМ var1 = this.func_228995_g_().getBlockPos();
      this.field_228960_c_.values().forEach(var1x -> {
         if (this.func_228992_e_(var1x)) {
            this.func_228988_c_(var1x);
         }
      });
      this.func_228993_f_();

      for (цМ var3 : this.field_228959_b_.keySet()) {
         if (var1.withinDistance(var3, 30.0)) {
            func_228968_a_(var3);
         }
      }

      Map var4 = this.func_228991_e_();
      this.field_228959_b_.values().forEach(var3x -> {
         if (var1.withinDistance(var3x.field_229011_a_, 30.0)) {
            Set var4x = (Set)var4.get(var3x.field_229011_a_);
            this.func_228967_a_(var3x, (Collection)(var4x == null ? Sets.newHashSet() : var4x));
         }
      });
      this.func_228996_h_().forEach((var2, var3x) -> {
         if (var1.withinDistance(var2, 30.0)) {
            this.func_228972_a_(var2, var3x);
         }
      });
   }

   private Map func_228996_h_() {
      HashMap var1 = Maps.newHashMap();

      for (8Ж var3 : this.field_228960_c_.values()) {
         if (var3.field_229002_e_ != null && !this.field_228959_b_.containsKey(var3.field_229002_e_)) {
            var1.computeIfAbsent(var3.field_229002_e_, var0 -> Lists.newArrayList()).add(var3.func_229009_b_());
         }
      }

      return var1;
   }

   private void func_228988_c_(8Ж var1) {
      boolean var2 = this.func_228990_d_(var1);
      int var3 = 0;
      func_228974_a_(var1.field_229000_c_, var3++, var1.toString(), -1, 0.03F);
      if (var1.field_229002_e_ == null) {
         func_228974_a_(var1.field_229000_c_, var3++, "No hive", -98404, 0.02F);
      } else {
         func_228974_a_(var1.field_229000_c_, var3++, "Hive: " + this.func_228965_a_(var1, var1.field_229002_e_), -256, 0.02F);
      }

      if (var1.field_229003_f_ == null) {
         func_228974_a_(var1.field_229000_c_, var3++, "No flower", -98404, 0.02F);
      } else {
         func_228974_a_(var1.field_229000_c_, var3++, "Flower: " + this.func_228965_a_(var1, var1.field_229003_f_), -256, 0.02F);
      }

      for (String var5 : var1.field_229005_h_) {
         func_228974_a_(var1.field_229000_c_, var3++, var5, -16711936, 0.02F);
      }

      if (var2) {
         this.func_228982_b_(var1);
      }

      if (var1.field_229004_g_ > 0) {
         int var10 = var1.field_229004_g_ < 600 ? -3355444 : -23296;
         func_228974_a_(var1.field_229000_c_, var3++, "Travelling: " + var1.field_229004_g_ + " ticks", var10, 0.02F);
      }
   }

   private void func_228972_a_(цМ var1, List var2) {
      float var3 = 0.05F;
      func_228969_a_(var1, 0.05F, 0.2F, 0.2F, 1.0F, 0.3F);
      func_228976_a_(var2 + "", var1, 0, -256);
      func_228976_a_("Ghost Hive", var1, 1, -65536);
   }

   public 必О(西ж var1) {
      this.field_228960_c_ = Maps.newHashMap();
      this.field_228958_a_ = var1;
   }

   public void func_228966_a_(5ж var1) {
      this.field_228959_b_.put(var1.field_229011_a_, var1);
   }

   private void func_228993_f_() {
      HashMap var1 = Maps.newHashMap();
      this.field_228960_c_
         .values()
         .stream()
         .filter(8Ж::func_229010_c_)
         .forEach(var1x -> var1.computeIfAbsent(var1x.field_229003_f_, var0x -> Sets.newHashSet()).add(var1x.func_229007_a_()));
      var1.entrySet().forEach(var0 -> {
         цМ var1x = (цМ)var0.getKey();
         Set var2 = (Set)var0.getValue();
         Set var3 = var2.stream().map(Ф_::getRandomObjectDescriptor).collect(Collectors.toSet());
         int var4 = 1;
         func_228976_a_(var3.toString(), var1x, var4++, -256);
         func_228976_a_("Flower", var1x, var4++, -1);
         float var5 = 0.05F;
         func_228969_a_(var1x, 0.05F, 0.8F, 0.8F, 0.0F, 0.3F);
      });
   }

   private static void func_228969_a_(цМ var0, float var1, float var2, float var3, float var4, float var5) {
      RenderSystem.clearDepth();
      RenderSystem.setupDefaultBlendFunc();
      9в.renderBox(var0, var1, var2, var3, var4, var5);
   }

   private void func_228982_b_(8Ж var1) {
      if (var1.field_229001_d_ != null) {
         иб.func_229032_a_(
            var1.field_229001_d_,
            0.5F,
            false,
            false,
            this.func_228995_g_().getProjectedView().getX(),
            this.func_228995_g_().getProjectedView().getY(),
            this.func_228995_g_().getProjectedView().getZ()
         );
      }
   }

   private void func_228967_a_(5ж var1, Collection var2) {
      int var3 = 0;
      if (!var2.isEmpty()) {
         func_228975_a_("Blacklisted by " + func_228977_a_(var2), var1, var3++, -65536);
      }

      func_228975_a_("Out: " + func_228977_a_(this.func_228983_b_(var1.field_229011_a_)), var1, var3++, -3355444);
      if (var1.field_229013_c_ == 0) {
         func_228975_a_("In: -", var1, var3++, -256);
      } else if (var1.field_229013_c_ == 1) {
         func_228975_a_("In: 1 bee", var1, var3++, -256);
      } else {
         func_228975_a_("In: " + var1.field_229013_c_ + " bees", var1, var3++, -256);
      }

      func_228975_a_("Honey: " + var1.field_229014_d_, var1, var3++, -23296);
      func_228975_a_(var1.field_229012_b_ + (var1.field_229015_e_ ? " (sedated)" : ""), var1, var3++, -1);
   }

   @Override
   public void clear() {
      this.field_228959_b_.clear();
      this.field_228960_c_.clear();
      this.field_228961_d_ = null;
   }
}
