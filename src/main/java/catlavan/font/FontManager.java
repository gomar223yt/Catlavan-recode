package catlavan.font;

import com.google.gson.internal.ObjectConstructor;
import sg.弟6;

public class FontManager implements ObjectConstructor {
   static CustomFontRenderer[] fontsSize12;
   static String fontName0;
   static CustomFontRenderer[] fontsSize13;
   static String fontName1;
   static CustomFontRenderer[] fontsSize14;
   static String fontName2;
   static CustomFontRenderer[] fontsSize15;
   static String fontName3;
   static CustomFontRenderer[] fontsSize16;
   static String fontName4;
   static CustomFontRenderer[] fontsLarge;
   static String fontName5;
   static CustomFontRenderer[] fontsLarge2;
   static String fontName6;
   static CustomFontRenderer[] fontsSize17;
   static String fontName7;
   static CustomFontRenderer[] fontsSize18;
   static String fontName8;
   static CustomFontRenderer[] fontsSize19;
   static String fontName9;
   static CustomFontRenderer[] fontsSize20;
   static String fontName10;
   static String fontName11;
   static CustomFontRenderer[] fontsSize21;
   static String fontName12;
   static CustomFontRenderer[] fontsSize22;
   static String fontName13;
   static CustomFontRenderer[] fontsSize23;
   static String fontName14;
   static CustomFontRenderer[] fontsSize24;
   static String fontName15;
   CustomFontRenderer[] fontsInstance;

   public static void initFonts() {
      long var0 = System.currentTimeMillis();
      method6466(fontsSize12, fontName0, 8, 12, 16);
      method5626(fontsSize13, fontName1, 8, 24);
      method5626(fontsSize14, fontName2, 8, 24);
      method5626(fontsSize15, fontName3, 8, 24);
      method5626(fontsSize16, fontName4, 8, 24);
      method5626(fontsLarge, fontName5, 8, 24);
      method5626(fontsLarge2, fontName6, 8, 24);
      method5626(fontsSize17, fontName7, 8, 24);
      method5626(fontsSize18, fontName8, 8, 25);
      method5626(fontsSize19, fontName9, 8, 25);
      method5626(fontsSize20, fontName10, 8, 25);
      method6466(fontsSize20, fontName11, 79);
      method5626(fontsSize21, fontName12, 8, 25);
      method5626(fontsSize22, fontName13, 8, 25);
      method5626(fontsSize23, fontName14, 8, 25);
      method5626(fontsSize24, fontName15, 8, 25);
   }

   private static void method6466(CustomFontRenderer[] var0, String var1, int... var2) {
      for (int var6 : var2) {
         var0[var6] = method1673(var1, var6);
      }
   }

   public static void allocateFontArrays() {
      fontsSize13 = new CustomFontRenderer[24];
      fontsSize14 = new CustomFontRenderer[24];
      fontsSize15 = new CustomFontRenderer[24];
      fontsSize16 = new CustomFontRenderer[24];
      fontsLarge = new CustomFontRenderer[131];
      fontsSize17 = new CustomFontRenderer[24];
      fontsSize12 = new CustomFontRenderer[24];
      fontsLarge2 = new CustomFontRenderer[131];
      fontsSize20 = new CustomFontRenderer[131];
      fontsSize21 = new CustomFontRenderer[131];
      fontsSize22 = new CustomFontRenderer[131];
      fontsSize23 = new CustomFontRenderer[131];
      fontsSize24 = new CustomFontRenderer[131];
      fontsSize18 = new CustomFontRenderer[131];
      fontsSize19 = new CustomFontRenderer[131];
      fontsInstance = new CustomFontRenderer[131];
   }

   private static void method5626(CustomFontRenderer[] var0, String var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3; var4++) {
         var0[var4] = method1673(var1, var4);
      }
   }

   private static CustomFontRenderer method1673(String var0, int var1) {
      return new CustomFontRenderer(var0, var1, 0.0F, 0.0F, 0.0F, true, 弟6.ENG_RU);
   }
}
