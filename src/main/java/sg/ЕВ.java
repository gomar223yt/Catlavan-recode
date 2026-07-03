package sg;

import catlavan.lib.optifine.Config;
import catlavan.render.BakedModelUtil;
import catlavan.render.RetexturedBakedQuad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

public class ЕВ implements Ш必, УI {
   static Random 弟;

   private static void _/* $VF was: 6*/(List var0, Фн var1, Фн var2) {
      ArrayList var3 = new ArrayList();

      for (Object var5 : var0) {
         if (((зЦ)var5).getSprite() == var1) {
            var5 = new RetexturedBakedQuad((зЦ)var5, var2);
         }

         var3.add(var5);
      }

      var0.clear();
      var0.addAll(var3);
   }

   public static зЦ _/* $VF was: 6*/(弟l var0, Фн var1, int var2) {
      0с var3 = new 0с(0.0F, 0.0F, 0.0F);
      0с var4 = new 0с(16.0F, 16.0F, 16.0F);
      еЫ var5 = new еЫ(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0);
      сл var6 = new сл(var0, var2, "#" + var0.getString(), var5);
      Уд var7 = Уд.X0_Y0;
      Object var8 = null;
      boolean var9 = true;
      до var10 = var1.getName();
      лС var11 = new лС();
      return var11.bakeQuad(var3, var4, var6, var1, var0, var7, (бЭ)var8, var9, var10);
   }

   public static эл _/* $VF was: 6*/(эл var0, щя$Л var1, цМ var2) {
      int var3 = var2.getX();
      int var4 = var2.getZ();
      long var5 = (long)(var3 * 3129871) ^ (long)var4 * 116129781L;
      var5 = var5 * var5 * 42317861L + var5 * 11L;
      double var7 = ((double)((float)(var5 >> 16 & 15L) / 15.0F) - 0.5) * 0.5;
      double var9 = ((double)((float)(var5 >> 24 & 15L) / 15.0F) - 0.5) * 0.5;
      double var11 = 0.0;
      if (var1 == щя$Л.XYZ) {
         var11 = ((double)((float)(var5 >> 20 & 15L) / 15.0F) - 1.0) * 0.2;
      }

      return var0.offset(var7, var11, var9);
   }

   public static void _/* $VF was: 6*/(0с var0) {
      var0.set(и(var0.getX()), и(var0.getY()), и(var0.getZ()));
   }

   public static УI _/* $VF was: 6*/(String var0, int var1) {
      Фн var2 = Config.getAtlasTexture().getUploadedSprite(var0);
      return 6(var2, var1);
   }

   public static УI _/* $VF was: 6*/(String var0, String var1, String var2) {
      ХЕ var3 = Config.getAtlasTexture();
      Фн var4 = var3.getUploadedSprite(var1);
      Фн var5 = var3.getUploadedSprite(var2);
      return 6(var0, var4, var5);
   }

   public static УI _/* $VF was: 6*/(УI var0, УI var1) {
      ArrayList var2 = new ArrayList();
      var2.addAll(var0.getQuads((йщ)null, (弟l)null, 弟));
      var2.addAll(var1.getQuads((йщ)null, (弟l)null, 弟));
      弟l[] var3 = 弟l.VALUES;
      HashMap var4 = new HashMap();

      for (int var5 = 0; var5 < var3.length; var5++) {
         弟l var6 = var3[var5];
         ArrayList var7 = new ArrayList();
         var7.addAll(var0.getQuads((йщ)null, var6, 弟));
         var7.addAll(var1.getQuads((йщ)null, var6, 弟));
         var4.put(var6, var7);
      }

      boolean var11 = var0.isAmbientOcclusion();
      boolean var12 = var0.isBuiltInRenderer();
      Фн var13 = var0.getParticleTexture();
      кУ var8 = var0.getItemCameraTransforms();
      бм var9 = var0.getOverrides();
      return new 西р(var2, var4, var11, var12, true, var13, var8, var9);
   }

   private static float и(float var0) {
      if (var0 > -1.0E-6F && var0 < 1.0E-6F) {
         return 0.0F;
      } else {
         return var0 > 0.999999F && var0 < 1.000001F ? 1.0F : var0;
      }
   }

   public static void кц() {
      弟 = new Random(0L);
   }

   public static УI _/* $VF was: 6*/(Фн var0, int var1) {
      ArrayList var2 = new ArrayList();
      弟l[] var3 = 弟l.VALUES;
      HashMap var4 = new HashMap();

      for (int var5 = 0; var5 < var3.length; var5++) {
         弟l var6 = var3[var5];
         ArrayList var7 = new ArrayList();
         var7.add(6(var6, var0, var1));
         var4.put(var6, var7);
      }

      бм var8 = бм.EMPTY;
      return new 西р(var2, var4, true, true, true, var0, кУ.DEFAULT, var8);
   }

   public static УI _/* $VF was: 6*/(String var0, Фн var1, Фн var2) {
      if (var1 != null && var2 != null) {
         3Х var3 = Config.getModelManager();
         if (var3 == null) {
            return null;
         } else {
            пъ var4 = new пъ(var0, "");
            УI var5 = var3.getModel(var4);
            if (var5 != null && var5 != var3.getMissingModel()) {
               УI var6 = BakedModelUtil.cloneModel(var5);
               弟l[] var7 = 弟l.VALUES;

               for (int var8 = 0; var8 < var7.length; var8++) {
                  弟l var9 = var7[var8];
                  List var10 = var6.getQuads((йщ)null, var9, 弟);
                  6(var10, var1, var2);
               }

               List var11 = var6.getQuads((йщ)null, (弟l)null, 弟);
               6(var11, var1, var2);
               return var6;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   static {
      Гт = 0.0F;
   }
}
