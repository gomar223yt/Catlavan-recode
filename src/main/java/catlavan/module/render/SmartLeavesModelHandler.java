package catlavan.module.render;

import catlavan.lib.optifine.Config;
import catlavan.render.BakedModelUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Function;
import sg.3Х;
import sg.Лм;
import sg.УI;
import sg.до;
import sg.зЦ;
import sg.йщ;
import sg.пъ;
import sg.弟l;

public class SmartLeavesModelHandler implements Function {
   static УI acaciaModel;
   static УI birchModel;
   static УI darkOakModel;
   static УI jungleModel;
   static УI oakModel;
   static УI spruceModel;
   static List acaciaQuads;
   static List field_ilList;
   static List birchQuads;
   static List field_ilList2;
   static List darkOakQuads;
   static List field_ilList3;
   static УI acaciaCulledModel;
   static УI birchCulledModel;
   static УI darkOakCulledModel;
   static УI jungleCulledModel;
   static УI oakCulledModel;
   static УI spruceCulledModel;
   Random random;

   public static void resetModels() {
      acaciaModel = null;
      birchModel = null;
      darkOakModel = null;
      jungleModel = null;
      oakModel = null;
      spruceModel = null;
      acaciaQuads = null;
      field_ilList = null;
      birchQuads = null;
      field_ilList2 = null;
      darkOakQuads = null;
      field_ilList3 = null;
      acaciaCulledModel = null;
      birchCulledModel = null;
      darkOakCulledModel = null;
      jungleCulledModel = null;
      oakCulledModel = null;
      spruceCulledModel = null;
      random = new Random();
   }

   private static List getGeneralQuads(УI var0) {
      return var0 == null ? null : var0.getQuads((йщ)null, (弟l)null, random);
   }

   static УI loadLeafModel(String var0, List var1) {
      3Х var2 = Config.getModelManager();
      if (var2 == null) {
         return null;
      } else {
         до var3 = new до("blockstates/" + var0 + "_leaves.json");
         if (!Config.isVanillaResourcePack(var3)) {
            return null;
         } else {
            до var4 = new до("models/block/" + var0 + "_leaves.json");
            if (!Config.isVanillaResourcePack(var4)) {
               return null;
            } else {
               пъ var5 = new пъ(var0 + "_leaves", "normal");
               УI var6 = var2.getModel(var5);
               if (var6 != null && var6 != var2.getMissingModel()) {
                  List var7 = var6.getQuads((йщ)null, (弟l)null, random);
                  if (var7.size() == 0) {
                     return var6;
                  } else if (var7.size() != 6) {
                     return null;
                  } else {
                     for (зЦ var9 : var7) {
                        List var10 = var6.getQuads((йщ)null, var9.getFace(), random);
                        if (var10.size() > 0) {
                           return null;
                        }

                        var10.add(var9);
                     }

                     var7.clear();
                     var1.add(var0 + "_leaves");
                     return var6;
                  }
               } else {
                  return null;
               }
            }
         }
      }
   }

   public static void reloadAllLeafModels() {
      ArrayList var0 = new ArrayList();
      acaciaModel = loadLeafModel("acacia", var0);
      birchModel = loadLeafModel("birch", var0);
      darkOakModel = loadLeafModel("dark_oak", var0);
      jungleModel = loadLeafModel("jungle", var0);
      oakModel = loadLeafModel("oak", var0);
      spruceModel = loadLeafModel("spruce", var0);
      acaciaQuads = getGeneralQuads(acaciaModel);
      field_ilList = getGeneralQuads(birchModel);
      birchQuads = getGeneralQuads(darkOakModel);
      field_ilList2 = getGeneralQuads(jungleModel);
      darkOakQuads = getGeneralQuads(oakModel);
      field_ilList3 = getGeneralQuads(spruceModel);
      acaciaCulledModel = buildCulledModel(acaciaModel);
      birchCulledModel = buildCulledModel(birchModel);
      darkOakCulledModel = buildCulledModel(darkOakModel);
      jungleCulledModel = buildCulledModel(jungleModel);
      oakCulledModel = buildCulledModel(oakModel);
      spruceCulledModel = buildCulledModel(spruceModel);
      if (var0.size() > 0) {
         Config.log("Enable face culling: " + Config.joinObjects(var0.toArray()));
      }
   }

   private static УI buildCulledModel(УI var0) {
      if (var0 == null) {
         return null;
      } else if (var0.getQuads((йщ)null, (弟l)null, random).size() > 0) {
         Config.warn("SmartLeaves: Model is not cube, general quads: " + var0.getQuads((йщ)null, (弟l)null, random).size() + ", model: " + var0);
         return var0;
      } else {
         弟l[] var1 = 弟l.VALUES;

         for (int var2 = 0; var2 < var1.length; var2++) {
            弟l var3 = var1[var2];
            List var4 = var0.getQuads((йщ)null, var3, random);
            if (var4.size() != 1) {
               Config.warn("SmartLeaves: Model is not cube, side: " + var3 + ", quads: " + var4.size() + ", model: " + var0);
               return var0;
            }
         }

         УI var12 = BakedModelUtil.cloneModel(var0);
         List[] var13 = new List[var1.length];

         for (int var14 = 0; var14 < var1.length; var14++) {
            弟l var5 = var1[var14];
            List var6 = var12.getQuads((йщ)null, var5, random);
            зЦ var7 = (зЦ)var6.get(0);
            зЦ var8 = new зЦ((int[])var7.getVertexData().clone(), var7.getTintIndex(), var7.getFace(), var7.getSprite(), var7.applyDiffuseLighting());
            int[] var9 = var8.getVertexData();
            int[] var10 = (int[])var9.clone();
            int var11 = var9.length / 4;
            System.arraycopy(var9, 0 * var11, var10, 3 * var11, var11);
            System.arraycopy(var9, 1 * var11, var10, 2 * var11, var11);
            System.arraycopy(var9, 2 * var11, var10, 1 * var11, var11);
            System.arraycopy(var9, 3 * var11, var10, 0 * var11, var11);
            System.arraycopy(var10, 0, var9, 0, var10.length);
            var6.add(var8);
         }

         return var12;
      }
   }

   public static boolean isSameLeafBlock(йщ var0, йщ var1) {
      if (var0 == var1) {
         return true;
      } else {
         Лм var2 = var0.getBlock();
         Лм var3 = var1.getBlock();
         return var2 == var3;
      }
   }

   public static УI getModelForState(УI var0, йщ var1) {
      if (!Config.isFancyTrees()) {
         return var0;
      } else {
         List var2 = var0.getQuads(var1, (弟l)null, random);
         if (var2 == acaciaQuads) {
            return acaciaCulledModel;
         } else if (var2 == field_ilList) {
            return birchCulledModel;
         } else if (var2 == birchQuads) {
            return darkOakCulledModel;
         } else if (var2 == field_ilList2) {
            return jungleCulledModel;
         } else if (var2 == darkOakQuads) {
            return oakCulledModel;
         } else {
            return var2 == field_ilList3 ? spruceCulledModel : var0;
         }
      }
   }
}
