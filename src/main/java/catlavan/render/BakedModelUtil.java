package catlavan.render;

import catlavan.lib.optifine.Config;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import sg.OХ;
import sg.УI;
import sg.зЦ;
import sg.йщ;
import sg.弟l;
import sg.西р;

public class BakedModelUtil implements OХ {
   static Random random;

   public static УI cloneModel(УI var0) {
      List var1 = cloneQuadList(var0.getQuads((йщ)null, (弟l)null, random));
      弟l[] var2 = 弟l.VALUES;
      HashMap var3 = new HashMap();

      for (int var4 = 0; var4 < var2.length; var4++) {
         弟l var5 = var2[var4];
         List var6 = var0.getQuads((йщ)null, var5, random);
         List var7 = cloneQuadList(var6);
         var3.put(var5, var7);
      }

      return new 西р(var1, var3, var0.isAmbientOcclusion(), var0.isGui3d(), true, var0.getParticleTexture(), var0.getItemCameraTransforms(), var0.getOverrides());
   }

   public static List cloneQuadList(List var0) {
      ArrayList var1 = new ArrayList();

      for (зЦ var3 : var0) {
         зЦ var4 = cloneQuad(var3);
         var1.add(var4);
      }

      return var1;
   }

   private static void logQuadList(String var0, List var1, String var2) {
      for (зЦ var4 : var1) {
         logQuad(var0, var4, var2);
      }
   }

   public static void logModel(УI var0) {
      if (var0 != null) {
         Config.log(
            "Model: "
               + var0
               + ", ao: "
               + var0.isAmbientOcclusion()
               + ", gui3d: "
               + var0.isGui3d()
               + ", builtIn: "
               + var0.isBuiltInRenderer()
               + ", particle: "
               + var0.getParticleTexture()
         );
         弟l[] var1 = 弟l.VALUES;

         for (int var2 = 0; var2 < var1.length; var2++) {
            弟l var3 = var1[var2];
            List var4 = var0.getQuads((йщ)null, var3, random);
            logQuadList(var3.getString(), var4, "  ");
         }

         List var5 = var0.getQuads((йщ)null, (弟l)null, random);
         logQuadList("General", var5, "  ");
      }
   }

   public static void logQuad(String var0, зЦ var1, String var2) {
      Config.log(
         var2
            + "Quad: "
            + var1.getClass().getName()
            + ", type: "
            + var0
            + ", face: "
            + var1.getFace()
            + ", tint: "
            + var1.getTintIndex()
            + ", sprite: "
            + var1.getSprite()
      );
      logVertexData(var1.getVertexData(), "  " + var2);
   }

   public static void initRandom() {
      random = new Random(0L);
   }

   public static void logVertexData(int[] var0, String var1) {
      int var2 = var0.length / 4;
      Config.log(var1 + "Length: " + var0.length + ", step: " + var2);

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var3 * var2;
         float var5 = Float.intBitsToFloat(var0[var4 + 0]);
         float var6 = Float.intBitsToFloat(var0[var4 + 1]);
         float var7 = Float.intBitsToFloat(var0[var4 + 2]);
         int var8 = var0[var4 + 3];
         float var9 = Float.intBitsToFloat(var0[var4 + 4]);
         float var10 = Float.intBitsToFloat(var0[var4 + 5]);
         Config.log(var1 + var3 + " xyz: " + var5 + "," + var6 + "," + var7 + " col: " + var8 + " u,v: " + var9 + "," + var10);
      }
   }

   public static зЦ cloneQuad(зЦ var0) {
      return new зЦ((int[])var0.getVertexData().clone(), var0.getTintIndex(), var0.getFace(), var0.getSprite(), var0.applyDiffuseLighting());
   }
}
