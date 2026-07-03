package sg;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class тЩ extends Гь implements МЖ {
   String[] field_236331_u_;
   String[] field_236332_v_;

   private static boolean func_236337_b_(цМ var0, 1У var1) {
      return var1.getTemperature(var0) < 0.15F;
   }

   @Override
   public Гь$西 getStartFactory() {
      return БУ::new;
   }

   private static int func_236339_b_(Random var0, Га var1, пж var2, boolean var3, int var4, int var5, сЮ var6) {
      int var7;
      if (var2 == пж.IN_NETHER) {
         if (var3) {
            var7 = func_236335_a_(var0, 32, 100);
         } else if (var0.nextFloat() < 0.5F) {
            var7 = func_236335_a_(var0, 27, 29);
         } else {
            var7 = func_236335_a_(var0, 29, 100);
         }
      } else if (var2 == пж.IN_MOUNTAIN) {
         int var8 = var4 - var5;
         var7 = func_236338_b_(var0, 70, var8);
      } else if (var2 == пж.UNDERGROUND) {
         int var17 = var4 - var5;
         var7 = func_236338_b_(var0, 15, var17);
      } else if (var2 == пж.PARTLY_BURIED) {
         var7 = var4 - var5 + func_236335_a_(var0, 2, 8);
      } else {
         var7 = var4;
      }

      ImmutableList var18 = ImmutableList.of(
         new цМ(var6.minX, 0, var6.minZ), new цМ(var6.maxX, 0, var6.minZ), new цМ(var6.minX, 0, var6.maxZ), new цМ(var6.maxX, 0, var6.maxZ)
      );
      List var9 = var18.stream().map(var1x -> var1.func_230348_a_(var1x.getX(), var1x.getZ())).collect(Collectors.toList());
      必Ч$西 var10 = var2 == пж.ON_OCEAN_FLOOR ? 必Ч$西.OCEAN_FLOOR_WG : 必Ч$西.WORLD_SURFACE_WG;
      цМ$Л var11 = new цМ$Л();

      int var12;
      for (var12 = var7; var12 > 15; var12--) {
         int var13 = 0;
         var11.setPos(0, var12, 0);

         for (O0 var15 : var9) {
            йщ var16 = var15.getBlockState(var11);
            if (var16 != null && var10.getHeightLimitPredicate().test(var16)) {
               if (++var13 == 3) {
                  return var12;
               }
            }
         }
      }

      return var12;
   }

   private static int func_236335_a_(Random var0, int var1, int var2) {
      return var0.nextInt(var2 - var1 + 1) + var1;
   }

   private static int func_236338_b_(Random var0, int var1, int var2) {
      return var1 < var2 ? func_236335_a_(var0, var1, var2) : var2;
   }

   public static void Й8() {
      field_236331_u_ = new String[]{
         "ruined_portal/portal_1",
         "ruined_portal/portal_2",
         "ruined_portal/portal_3",
         "ruined_portal/portal_4",
         "ruined_portal/portal_5",
         "ruined_portal/portal_6",
         "ruined_portal/portal_7",
         "ruined_portal/portal_8",
         "ruined_portal/portal_9",
         "ruined_portal/portal_10"
      };
      field_236332_v_ = new String[]{"ruined_portal/giant_portal_1", "ruined_portal/giant_portal_2", "ruined_portal/giant_portal_3"};
   }

   public тЩ(Codec var1) {
      super(var1);
   }
}
