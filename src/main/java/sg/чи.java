package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class чи implements AutoCloseable, Ж诶 {
   Ж诶 field_239479_h_;
   до OLD_IRON_GOLEM_LOCATION;
   Set SHIELDS;
   до SHIELD_BASE;
   Set BANNERS;
   Map field_239475_d_;
   до BANNER_BASE;
   List PATTERNS;

   public static InputStream func_229289_b_(InputStream var0) {
      Н3 var2 = Н3.read(var0);
      int var3 = var2.getWidth();
      int var4 = var2.getHeight();
      Н3 var5 = new Н3(var3 / 2, var4, true);
      int var6 = var4 / 64;
      func_229284_a_(var2, var5, 29, 0, 29, 0, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 59, 0, 14, 0, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 29, 14, 43, 14, 15, 5, var6, true, true);
      func_229284_a_(var2, var5, 44, 14, 29, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 58, 14, 14, 14, 15, 5, var6, true, true);
      func_229284_a_(var2, var5, 29, 19, 29, 19, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 59, 19, 14, 19, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 29, 33, 43, 33, 15, 10, var6, true, true);
      func_229284_a_(var2, var5, 44, 33, 29, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 58, 33, 14, 33, 15, 10, var6, true, true);
      func_229284_a_(var2, var5, 2, 0, 2, 0, 1, 1, var6, false, true);
      func_229284_a_(var2, var5, 4, 0, 1, 0, 1, 1, var6, false, true);
      func_229284_a_(var2, var5, 2, 1, 3, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 3, 1, 2, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 4, 1, 1, 1, 1, 4, var6, true, true);
      ByteArrayInputStream var1 = new ByteArrayInputStream(var5.getBytes());
      var5.close();
      if (var2 != null) {
         var2.close();
      }

      return var1;
   }

   @Override
   public Object getMetadata(Шй var1) {
      return this.field_239479_h_.getMetadata(var1);
   }

   public static InputStream func_229286_a_(InputStream var0, InputStream var1, int var2, int var3, int var4, int var5, int var6) {
      Н3 var8 = Н3.read(var1);
      Н3 var9 = Н3.read(var0);
      int var10 = var9.getWidth();
      int var11 = var9.getHeight();
      if (var10 == var8.getWidth() && var11 == var8.getHeight()) {
         Н3 var18 = new Н3(var10, var11, true);
         int var13 = var10 / var2;

         for (int var14 = var4 * var13; var14 < var6 * var13; var14++) {
            for (int var15 = var3 * var13; var15 < var5 * var13; var15++) {
               int var16 = Н3.getRed(var8.getPixelRGBA(var15, var14));
               int var17 = var9.getPixelRGBA(var15, var14);
               var18.setPixelRGBA(var15, var14, Н3.getCombined(var16, Н3.getBlue(var17), Н3.getGreen(var17), Н3.getRed(var17)));
            }
         }

         ByteArrayInputStream var7 = new ByteArrayInputStream(var18.getBytes());
         var18.close();
         if (var9 != null) {
            var9.close();
         }

         if (var8 != null) {
            var8.close();
         }

         return var7;
      } else {
         Object var12 = null;
         if (var9 != null) {
            var9.close();
         }

         if (var8 != null) {
            var8.close();
         }

         return (InputStream)var12;
      }
   }

   public static InputStream func_229290_c_(InputStream var0) {
      Н3 var2 = Н3.read(var0);
      int var3 = var2.getWidth();
      int var4 = var2.getHeight();
      Н3 var5 = new Н3(var3 / 2, var4, true);
      int var6 = var4 / 64;
      func_229284_a_(var2, var5, 14, 0, 29, 0, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 44, 0, 14, 0, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 0, 14, 0, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 14, 14, 43, 14, 15, 5, var6, true, true);
      func_229284_a_(var2, var5, 73, 14, 14, 14, 15, 5, var6, true, true);
      func_229284_a_(var2, var5, 14, 19, 29, 19, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 44, 19, 14, 19, 15, 14, var6, false, true);
      func_229284_a_(var2, var5, 0, 33, 0, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 14, 33, 43, 33, 15, 10, var6, true, true);
      func_229284_a_(var2, var5, 73, 33, 14, 33, 15, 10, var6, true, true);
      func_229284_a_(var2, var5, 1, 0, 2, 0, 1, 1, var6, false, true);
      func_229284_a_(var2, var5, 3, 0, 1, 0, 1, 1, var6, false, true);
      func_229284_a_(var2, var5, 0, 1, 0, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 1, 1, 3, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 5, 1, 1, 1, 1, 4, var6, true, true);
      ByteArrayInputStream var1 = new ByteArrayInputStream(var5.getBytes());
      var5.close();
      if (var2 != null) {
         var2.close();
      }

      return var1;
   }

   @Override
   public String getName() {
      return this.field_239479_h_.getName();
   }

   private static void func_229284_a_(Н3 var0, Н3 var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, boolean var9, boolean var10) {
      var7 *= var8;
      var6 *= var8;
      var4 *= var8;
      var5 *= var8;
      var2 *= var8;
      var3 *= var8;

      for (int var11 = 0; var11 < var7; var11++) {
         for (int var12 = 0; var12 < var6; var12++) {
            var1.setPixelRGBA(
               var4 + var12, var5 + var11, var0.getPixelRGBA(var2 + (var9 ? var6 - 1 - var12 : var12), var3 + (var10 ? var7 - 1 - var11 : var11))
            );
         }
      }
   }

   @Override
   public boolean resourceExists(ЩС var1, до var2) {
      if (!"minecraft".equals(var2.getNamespace())) {
         return this.field_239479_h_.resourceExists(var1, var2);
      } else {
         String var3 = var2.getPath();
         if ("textures/misc/enchanted_item_glint.png".equals(var3)) {
            return false;
         } else if ("textures/entity/iron_golem/iron_golem.png".equals(var3)) {
            return this.field_239479_h_.resourceExists(var1, OLD_IRON_GOLEM_LOCATION);
         } else if ("textures/entity/conduit/wind.png".equals(var3) || "textures/entity/conduit/wind_vertical.png".equals(var3)) {
            return false;
         } else if (SHIELDS.contains(var3)) {
            return this.field_239479_h_.resourceExists(var1, SHIELD_BASE) && this.field_239479_h_.resourceExists(var1, var2);
         } else if (!BANNERS.contains(var3)) {
            Pair var4 = (Pair)field_239475_d_.get(var3);
            return var4 != null && this.field_239479_h_.resourceExists(var1, (до)var4.getSecond()) ? true : this.field_239479_h_.resourceExists(var1, var2);
         } else {
            return this.field_239479_h_.resourceExists(var1, BANNER_BASE) && this.field_239479_h_.resourceExists(var1, var2);
         }
      }
   }

   @Override
   public void close() {
      this.field_239479_h_.close();
   }

   public чи(Ж诶 var1) {
      this.field_239479_h_ = var1;
   }

   @Override
   public Set getResourceNamespaces(ЩС var1) {
      return this.field_239479_h_.getResourceNamespaces(var1);
   }

   public static void е3() {
      field_239475_d_ = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         var0.put("textures/entity/chest/normal_left.png", new Pair(НЯ.LEFT, new до("textures/entity/chest/normal_double.png")));
         var0.put("textures/entity/chest/normal_right.png", new Pair(НЯ.RIGHT, new до("textures/entity/chest/normal_double.png")));
         var0.put("textures/entity/chest/normal.png", new Pair(НЯ.SINGLE, new до("textures/entity/chest/normal.png")));
         var0.put("textures/entity/chest/trapped_left.png", new Pair(НЯ.LEFT, new до("textures/entity/chest/trapped_double.png")));
         var0.put("textures/entity/chest/trapped_right.png", new Pair(НЯ.RIGHT, new до("textures/entity/chest/trapped_double.png")));
         var0.put("textures/entity/chest/trapped.png", new Pair(НЯ.SINGLE, new до("textures/entity/chest/trapped.png")));
         var0.put("textures/entity/chest/christmas_left.png", new Pair(НЯ.LEFT, new до("textures/entity/chest/christmas_double.png")));
         var0.put("textures/entity/chest/christmas_right.png", new Pair(НЯ.RIGHT, new до("textures/entity/chest/christmas_double.png")));
         var0.put("textures/entity/chest/christmas.png", new Pair(НЯ.SINGLE, new до("textures/entity/chest/christmas.png")));
         var0.put("textures/entity/chest/ender.png", new Pair(НЯ.SINGLE, new до("textures/entity/chest/ender.png")));
      });
      PATTERNS = Lists.newArrayList(
         new String[]{
            "base",
            "border",
            "bricks",
            "circle",
            "creeper",
            "cross",
            "curly_border",
            "diagonal_left",
            "diagonal_right",
            "diagonal_up_left",
            "diagonal_up_right",
            "flower",
            "globe",
            "gradient",
            "gradient_up",
            "half_horizontal",
            "half_horizontal_bottom",
            "half_vertical",
            "half_vertical_right",
            "mojang",
            "rhombus",
            "skull",
            "small_stripes",
            "square_bottom_left",
            "square_bottom_right",
            "square_top_left",
            "square_top_right",
            "straight_cross",
            "stripe_bottom",
            "stripe_center",
            "stripe_downleft",
            "stripe_downright",
            "stripe_left",
            "stripe_middle",
            "stripe_right",
            "stripe_top",
            "triangle_bottom",
            "triangle_top",
            "triangles_bottom",
            "triangles_top"
         }
      );
      SHIELDS = PATTERNS.stream().map(var0 -> "textures/entity/shield/" + var0 + ".png").collect(Collectors.toSet());
      BANNERS = PATTERNS.stream().map(var0 -> "textures/entity/banner/" + var0 + ".png").collect(Collectors.toSet());
      SHIELD_BASE = new до("textures/entity/shield_base.png");
      BANNER_BASE = new до("textures/entity/banner_base.png");
      OLD_IRON_GOLEM_LOCATION = new до("textures/entity/iron_golem.png");
   }

   public static InputStream func_229285_a_(InputStream var0) {
      Н3 var2 = Н3.read(var0);
      int var3 = var2.getWidth();
      int var4 = var2.getHeight();
      Н3 var5 = new Н3(2 * var3, 2 * var4, true);
      func_229284_a_(var2, var5, 0, 0, 0, 0, var3, var4, 1, false, false);
      ByteArrayInputStream var1 = new ByteArrayInputStream(var5.getBytes());
      var5.close();
      if (var2 != null) {
         var2.close();
      }

      return var1;
   }

   public static InputStream func_229292_d_(InputStream var0) {
      Н3 var2 = Н3.read(var0);
      int var3 = var2.getWidth();
      int var4 = var2.getHeight();
      Н3 var5 = new Н3(var3, var4, true);
      int var6 = var4 / 64;
      func_229284_a_(var2, var5, 14, 0, 28, 0, 14, 14, var6, false, true);
      func_229284_a_(var2, var5, 28, 0, 14, 0, 14, 14, var6, false, true);
      func_229284_a_(var2, var5, 0, 14, 0, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 14, 14, 42, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 28, 14, 28, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 42, 14, 14, 14, 14, 5, var6, true, true);
      func_229284_a_(var2, var5, 14, 19, 28, 19, 14, 14, var6, false, true);
      func_229284_a_(var2, var5, 28, 19, 14, 19, 14, 14, var6, false, true);
      func_229284_a_(var2, var5, 0, 33, 0, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 14, 33, 42, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 28, 33, 28, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 42, 33, 14, 33, 14, 10, var6, true, true);
      func_229284_a_(var2, var5, 1, 0, 3, 0, 2, 1, var6, false, true);
      func_229284_a_(var2, var5, 3, 0, 1, 0, 2, 1, var6, false, true);
      func_229284_a_(var2, var5, 0, 1, 0, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 1, 1, 4, 1, 2, 4, var6, true, true);
      func_229284_a_(var2, var5, 3, 1, 3, 1, 1, 4, var6, true, true);
      func_229284_a_(var2, var5, 4, 1, 1, 1, 2, 4, var6, true, true);
      ByteArrayInputStream var1 = new ByteArrayInputStream(var5.getBytes());
      var5.close();
      if (var2 != null) {
         var2.close();
      }

      return var1;
   }

   @Override
   public Collection getAllResourceLocations(ЩС var1, String var2, String var3, int var4, Predicate var5) {
      return this.field_239479_h_.getAllResourceLocations(var1, var2, var3, var4, var5);
   }

   @Override
   public InputStream getResourceStream(ЩС var1, до var2) {
      if (!"minecraft".equals(var2.getNamespace())) {
         return this.field_239479_h_.getResourceStream(var1, var2);
      } else {
         String var3 = var2.getPath();
         if ("textures/entity/iron_golem/iron_golem.png".equals(var3)) {
            return this.field_239479_h_.getResourceStream(var1, OLD_IRON_GOLEM_LOCATION);
         } else {
            if (SHIELDS.contains(var3)) {
               InputStream var11 = func_229286_a_(
                  this.field_239479_h_.getResourceStream(var1, SHIELD_BASE), this.field_239479_h_.getResourceStream(var1, var2), 64, 2, 2, 12, 22
               );
               if (var11 != null) {
                  return var11;
               }
            } else if (BANNERS.contains(var3)) {
               InputStream var10 = func_229286_a_(
                  this.field_239479_h_.getResourceStream(var1, BANNER_BASE), this.field_239479_h_.getResourceStream(var1, var2), 64, 0, 0, 42, 41
               );
               if (var10 != null) {
                  return var10;
               }
            } else {
               if ("textures/entity/enderdragon/dragon.png".equals(var3) || "textures/entity/enderdragon/dragon_exploding.png".equals(var3)) {
                  Н3 var12 = Н3.read(this.field_239479_h_.getResourceStream(var1, var2));
                  int var13 = var12.getWidth() / 256;

                  for (int var7 = 88 * var13; var7 < 200 * var13; var7++) {
                     for (int var8 = 56 * var13; var8 < 112 * var13; var8++) {
                        var12.setPixelRGBA(var8, var7, 0);
                     }
                  }

                  ByteArrayInputStream var9 = new ByteArrayInputStream(var12.getBytes());
                  if (var12 != null) {
                     var12.close();
                  }

                  return var9;
               }

               if ("textures/entity/conduit/closed_eye.png".equals(var3) || "textures/entity/conduit/open_eye.png".equals(var3)) {
                  return func_229285_a_(this.field_239479_h_.getResourceStream(var1, var2));
               }

               Pair var4 = (Pair)field_239475_d_.get(var3);
               if (var4 != null) {
                  НЯ var5 = (НЯ)var4.getFirst();
                  InputStream var6 = this.field_239479_h_.getResourceStream(var1, (до)var4.getSecond());
                  if (var5 == НЯ.SINGLE) {
                     return func_229292_d_(var6);
                  }

                  if (var5 == НЯ.LEFT) {
                     return func_229289_b_(var6);
                  }

                  if (var5 == НЯ.RIGHT) {
                     return func_229290_c_(var6);
                  }
               }
            }

            return this.field_239479_h_.getResourceStream(var1, var2);
         }
      }
   }

   @Override
   public InputStream getRootResourceStream(String var1) {
      return this.field_239479_h_.getRootResourceStream(var1);
   }
}
