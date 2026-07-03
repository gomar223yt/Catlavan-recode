package catlavan.render;

import catlavan.lib.optifine.Config;
import sg.5У;
import sg.O0;
import sg._ш;
import sg.В8;
import sg.В弟;
import sg.КЮ;
import sg.ЛЦ;
import sg.Лм;
import sg.ОГ;
import sg.Рщ;
import sg.УI;
import sg.Уъ;
import sg.ХХ;
import sg.Щ5;
import sg.ЫХ;
import sg.Ьт;
import sg.ЮЧ;
import sg.Юх;
import sg.Юш;
import sg.аГ;
import sg.е;
import sg.йщ;
import sg.но;
import sg.р诶;
import sg.тЛ;
import sg.у1;
import sg.фл;
import sg.ц2;
import sg.цМ;
import sg.ъЙ;
import sg.弟о;

public class SnowLayerHelper implements RenderSorterInterface {
   static УI snowModel;

   public static УI getSnowModel() {
      return snowModel;
   }

   private static boolean shouldRenderSnow(O0 var0, йщ var1, цМ var2) {
      if (var1.isOpaqueCube(var0, var2)) {
         return false;
      } else {
         Лм var3 = var1.getBlock();
         if (var3 == Рщ.SNOW_BLOCK) {
            return false;
         } else if (!(var3 instanceof тЛ)
            || !(var3 instanceof Юх) && !(var3 instanceof аГ) && !(var3 instanceof ЫХ) && !(var3 instanceof но) && !(var3 instanceof КЮ)) {
            if (var3 instanceof ХХ || var3 instanceof ОГ || var3 instanceof ЛЦ || var3 instanceof _ш || var3 instanceof ъЙ || var3 instanceof 5У) {
               return true;
            } else if (var3 instanceof Уъ) {
               return true;
            } else if (var3 instanceof у1) {
               return var1.get(у1.HALF) == 弟о.TOP;
            } else if (var3 instanceof ЮЧ) {
               return var1.get(ЮЧ.TYPE) == Юш.TOP;
            } else if (var3 instanceof ц2) {
               return var1.get(ц2.FACE) != фл.FLOOR;
            } else if (var3 instanceof Ьт) {
               return true;
            } else if (var3 instanceof р诶) {
               return true;
            } else if (var3 instanceof е) {
               return true;
            } else {
               return var3 instanceof В弟 ? true : var3 instanceof Щ5;
            }
         } else {
            return true;
         }
      }
   }

   private static boolean isSnowNeighbour(O0 var0, цМ var1) {
      Лм var2 = Рщ.SNOW;
      if (var0.getBlockState(var1.north()).getBlock() == var2
         || var0.getBlockState(var1.south()).getBlock() == var2
         || var0.getBlockState(var1.west()).getBlock() == var2
         || var0.getBlockState(var1.east()).getBlock() == var2) {
         йщ var3 = var0.getBlockState(var1.down());
         if (var3.isOpaqueCube(var0, var1)) {
            return true;
         }

         Лм var4 = var3.getBlock();
         if (var4 instanceof у1) {
            return var3.get(у1.HALF) == 弟о.TOP;
         }

         if (var4 instanceof ЮЧ) {
            return var3.get(ЮЧ.TYPE) == Юш.TOP;
         }
      }

      return false;
   }

   public static void initSnowModel() {
      snowModel = Config.getMc().getBlockRendererDispatcher().getBlockModelShapes().getModel(Рщ.SNOW.getDefaultState());
   }

   public static void clearSnowModel() {
      snowModel = null;
   }

   public static boolean shouldRenderSnowWorld(В8 var0, йщ var1, цМ var2) {
      if (!(var0 instanceof O0)) {
         return false;
      } else {
         return !shouldRenderSnow(var0, var1, var2) ? false : isSnowNeighbour(var0, var2);
      }
   }

   public static йщ getSnowBlockState() {
      return Рщ.SNOW.getDefaultState();
   }
}
