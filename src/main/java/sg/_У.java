package sg;

import java.util.List;
import java.util.Random;
import java.util.function.Function;
import org.apache.commons.lang3.mutable.MutableObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class _У implements Function {
   Logger LOGGER;

   public static void ыД() {
      LOGGER = LogManager.getLogger();
   }

   public static void func_242838_a(п1 var0, Фд var1, int var2, lы var3, Га var4, ЗД var5, List var6, Random var7) {
      ДХ var8 = var0.getRegistry(2У.JIGSAW_POOL_KEY);
      ц4 var9 = new ц4(var8, var2, var3, var4, var5, var6, var7);
      var9.availablePieces.addLast(new Ь3(var1, new MutableObject(OЯ.INFINITY), 0, 0));

      while (!var9.availablePieces.isEmpty()) {
         Ь3 var10 = (Ь3)var9.availablePieces.removeFirst();
         var9.func_236831_a_(var10.villagePiece, var10.free, var10.boundsTop, var10.depth, false);
      }
   }

   public static void func_242837_a(п1 var0, кА var1, lы var2, Га var3, ЗД var4, цМ var5, List var6, Random var7, boolean var8, boolean var9) {
      Гь.func_236397_g_();
      ДХ var10 = var0.getRegistry(2У.JIGSAW_POOL_KEY);
      Х9 var11 = Х9.randomRotation(var7);
      8Й var12 = (8Й)var1.func_242810_c().get();
      уО var13 = var12.getRandomPiece(var7);
      Фд var14 = var2.create(var4, var13, var5, var13.getGroundLevelDelta(), var11, var13.getBoundingBox(var4, var5, var11));
      сЮ var15 = var14.getBoundingBox();
      int var16 = (var15.maxX + var15.minX) / 2;
      int var17 = (var15.maxZ + var15.minZ) / 2;
      int var18;
      if (var9) {
         var18 = var5.getY() + var3.getNoiseHeight(var16, var17, 必Ч$西.WORLD_SURFACE_WG);
      } else {
         var18 = var5.getY();
      }

      int var19 = var15.minY + var14.getGroundLevelDelta();
      var14.offset(0, var18 - var19, 0);
      var6.add(var14);
      if (var1.func_236534_a_() > 0) {
         byte var20 = 80;
         эл var21 = new эл(
            (double)(var16 - 80), (double)(var18 - 80), (double)(var17 - 80), (double)(var16 + 80 + 1), (double)(var18 + 80 + 1), (double)(var17 + 80 + 1)
         );
         ц4 var22 = new ц4(var10, var1.func_236534_a_(), var2, var3, var4, var6, var7);
         var22.availablePieces
            .addLast(new Ь3(var14, new MutableObject(OЯ.combineAndSimplify(OЯ.create(var21), OЯ.create(эл.toImmutable(var15)), 弟3.ONLY_FIRST)), var18 + 80, 0));

         while (!var22.availablePieces.isEmpty()) {
            Ь3 var23 = (Ь3)var22.availablePieces.removeFirst();
            var22.func_236831_a_(var23.villagePiece, var23.free, var23.boundsTop, var23.depth, var8);
         }
      }
   }
}
