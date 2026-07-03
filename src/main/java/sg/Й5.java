package sg;

import com.mojang.serialization.Codec;
import java.util.Random;

public class Й5 extends нЧ implements МЖ {
   до[] FOSSILS;
   до[] FOSSILS_COAL;
   до STRUCTURE_SPINE_01;
   до STRUCTURE_SPINE_02;
   до STRUCTURE_SPINE_03;
   до STRUCTURE_SPINE_04;
   до STRUCTURE_SPINE_01_COAL;
   до STRUCTURE_SPINE_02_COAL;
   до STRUCTURE_SPINE_03_COAL;
   до STRUCTURE_SPINE_04_COAL;
   до STRUCTURE_SKULL_01;
   до STRUCTURE_SKULL_02;
   до STRUCTURE_SKULL_03;
   до STRUCTURE_SKULL_04;
   до STRUCTURE_SKULL_01_COAL;
   до STRUCTURE_SKULL_02_COAL;
   до STRUCTURE_SKULL_03_COAL;
   до STRUCTURE_SKULL_04_COAL;

   public boolean func_241855_a(Яу var1, Га var2, Random var3, цМ var4, ЧП var5) {
      Х9 var6 = Х9.randomRotation(var3);
      int var7 = var3.nextInt(FOSSILS.length);
      ЗД var8 = var1.getWorld().getServer().func_240792_aT_();
      9П var9 = var8.getTemplateDefaulted(FOSSILS[var7]);
      9П var10 = var8.getTemplateDefaulted(FOSSILS_COAL[var7]);
      ъС var11 = new ъС(var4);
      сЮ var12 = new сЮ(var11.getXStart(), 0, var11.getZStart(), var11.getXEnd(), 256, var11.getZEnd());
      КФ var13 = new КФ().setRotation(var6).setBoundingBox(var12).setRandom(var3).addProcessor(яр.AIR_AND_STRUCTURE_BLOCK);
      цМ var14 = var9.transformedSize(var6);
      int var15 = var3.nextInt(16 - var14.getX());
      int var16 = var3.nextInt(16 - var14.getZ());
      int var17 = 256;

      for (int var18 = 0; var18 < var14.getX(); var18++) {
         for (int var19 = 0; var19 < var14.getZ(); var19++) {
            var17 = Math.min(var17, var1.getHeight(必Ч$西.OCEAN_FLOOR_WG, var4.getX() + var18 + var15, var4.getZ() + var19 + var16));
         }
      }

      int var22 = Math.max(var17 - 15 - var3.nextInt(10), 10);
      цМ var23 = var9.getZeroPositionWithTransform(var4.add(var15, var22, var16), СЮ.NONE, var6);
      ФБ var20 = new ФБ(0.9F);
      var13.clearProcessors().addProcessor(var20);
      var9.func_237146_a_(var1, var23, var23, var13, var3, 4);
      var13.removeProcessor(var20);
      ФБ var21 = new ФБ(0.1F);
      var13.clearProcessors().addProcessor(var21);
      var10.func_237146_a_(var1, var23, var23, var13, var3, 4);
      return true;
   }

   public static void _必и/* $VF was: 5必и*/() {
      STRUCTURE_SPINE_01 = new до("fossil/spine_1");
      STRUCTURE_SPINE_02 = new до("fossil/spine_2");
      STRUCTURE_SPINE_03 = new до("fossil/spine_3");
      STRUCTURE_SPINE_04 = new до("fossil/spine_4");
      STRUCTURE_SPINE_01_COAL = new до("fossil/spine_1_coal");
      STRUCTURE_SPINE_02_COAL = new до("fossil/spine_2_coal");
      STRUCTURE_SPINE_03_COAL = new до("fossil/spine_3_coal");
      STRUCTURE_SPINE_04_COAL = new до("fossil/spine_4_coal");
      STRUCTURE_SKULL_01 = new до("fossil/skull_1");
      STRUCTURE_SKULL_02 = new до("fossil/skull_2");
      STRUCTURE_SKULL_03 = new до("fossil/skull_3");
      STRUCTURE_SKULL_04 = new до("fossil/skull_4");
      STRUCTURE_SKULL_01_COAL = new до("fossil/skull_1_coal");
      STRUCTURE_SKULL_02_COAL = new до("fossil/skull_2_coal");
      STRUCTURE_SKULL_03_COAL = new до("fossil/skull_3_coal");
      STRUCTURE_SKULL_04_COAL = new до("fossil/skull_4_coal");
      FOSSILS = new до[]{
         STRUCTURE_SPINE_01,
         STRUCTURE_SPINE_02,
         STRUCTURE_SPINE_03,
         STRUCTURE_SPINE_04,
         STRUCTURE_SKULL_01,
         STRUCTURE_SKULL_02,
         STRUCTURE_SKULL_03,
         STRUCTURE_SKULL_04
      };
      FOSSILS_COAL = new до[]{
         STRUCTURE_SPINE_01_COAL,
         STRUCTURE_SPINE_02_COAL,
         STRUCTURE_SPINE_03_COAL,
         STRUCTURE_SPINE_04_COAL,
         STRUCTURE_SKULL_01_COAL,
         STRUCTURE_SKULL_02_COAL,
         STRUCTURE_SKULL_03_COAL,
         STRUCTURE_SKULL_04_COAL
      };
   }

   public Й5(Codec var1) {
      super(var1);
   }
}
