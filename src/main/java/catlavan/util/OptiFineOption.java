package catlavan.util;

import catlavan.lib.optifine.Config;
import catlavan.render.ShadersRender;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public abstract class OptiFineOption implements Comparator {
   public boolean isCombinable() {
      return false;
   }

   public OptiFineOption(String var1, String var2, String var3, String[] var4, String var5, String var6) {
      this.ы = null;
      this.Ф = null;
      this.д = null;
      this.й = null;
      this.к = null;
      this.Ъ = null;
      this.Ж = true;
      this.К = true;
      this.ы = var1;
      this.Ф = var2;
      this.д = var3;
      this.й = var4;
      this.к = var5;
      if (var6 != null) {
         this.Ъ = new String[]{var6};
      }
   }

   public boolean setValue(String var1) {
      int var2 = indexOfValue(var1, this.й);
      if (var2 < 0) {
         return false;
      } else {
         this.д = var1;
         return true;
      }
   }

   public float getValueNormalized() {
      if (this.й.length <= 1) {
         return 0.0F;
      } else {
         int var1 = indexOfValue(this.д, this.й);
         return var1 < 0 ? 0.0F : 1.0F * (float)var1 / ((float)this.й.length - 1.0F);
      }
   }

   public boolean isEnabled() {
      return this.Ж;
   }

   public void setDisplayName(String var1) {
      this.Ф = var1;
   }

   public boolean isValidValue(String var1) {
      return false;
   }

   public String[] getResourcePaths() {
      return this.Ъ;
   }

   public boolean isModified() {
      return !Config.equals(this.д, this.к);
   }

   public boolean isVisible() {
      return this.К;
   }

   public String getValueComment(String var1) {
      return "";
   }

   private static int indexOfValue(String var0, String[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (var3.equals(var0)) {
            return var2;
         }
      }

      return -1;
   }

   public boolean containsValue(String var1) {
      return indexOfValue(var1, this.й) >= 0;
   }

   public void previousValue() {
      int var1 = indexOfValue(this.д, this.й);
      if (var1 >= 0) {
         var1 = (var1 - 1 + this.й.length) % this.й.length;
         this.д = this.й[var1];
      }
   }

   public void setEnabled(boolean var1) {
      this.Ж = var1;
   }

   public void setVisible(boolean var1) {
      this.К = var1;
   }

   public String getTranslatedName() {
      return ShadersRender.method2604("option." + this.ы, this.ы);
   }

   public void setValueNormalized(float var1) {
      if (this.й.length > 1) {
         var1 = Config.clampFloat(var1, 0.0F, 1.0F);
         int var2 = Math.round(var1 * (float)(this.й.length - 1));
         this.д = this.й[var2];
      }
   }

   public void resetToDefault() {
      this.д = this.к;
   }

   public boolean setValueFromString(String var1) {
      return false;
   }

   public String getName() {
      return this.ы;
   }

   public String getDisplayName() {
      return this.Ф;
   }

   public String getComment() {
      String var1 = Config.defaultIfNull(this.Ф);
      var1 = StringUtil.removePrefix(var1, "//");
      return ShadersRender.method2604("option." + this.getName() + ".comment", var1);
   }

   @Override
   public String toString() {
      return this.ы + ", value: " + this.д + ", valueDefault: " + this.к + ", paths: " + Config.joinObjects(this.Ъ);
   }

   public String[] getValidValues() {
      return (String[])this.й.clone();
   }

   public String getDefaultValue() {
      return this.к;
   }

   public String getCurrentValue() {
      return this.д;
   }

   public void addResourcePaths(String[] var1) {
      List var2 = Arrays.asList(this.Ъ);

      for (int var3 = 0; var3 < var1.length; var3++) {
         String var4 = var1[var3];
         if (!var2.contains(var4)) {
            this.Ъ = (String[])Config.arrayAppend(this.Ъ, var4);
         }
      }
   }

   public void nextValue() {
      int var1 = indexOfValue(this.д, this.й);
      if (var1 >= 0) {
         var1 = (var1 + 1) % this.й.length;
         this.д = this.й[var1];
      }
   }

   public String getValueTranslated(String var1) {
      return ShadersRender.method2604("value." + this.ы + "." + var1, var1);
   }

   public String getResourcePath() {
      return null;
   }
}
