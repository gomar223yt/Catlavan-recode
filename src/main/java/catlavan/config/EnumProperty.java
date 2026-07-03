package catlavan.config;

import catlavan.lib.optifine.Config;
import java.util.Properties;
import org.apache.commons.lang3.ArrayUtils;

public class EnumProperty {
   int defaultIndex = 0;
   int currentIndex;
   String[] internalValues;
   String propertyKey = null;
   String[] displayValues;
   String displayKey;

   public boolean setByName(String var1) {
      if (var1 == null) {
         this.currentIndex = this.defaultIndex;
         return false;
      } else {
         this.currentIndex = ArrayUtils.indexOf(this.internalValues, var1);
         if (this.currentIndex >= 0 && this.currentIndex < this.internalValues.length) {
            return true;
         } else {
            this.currentIndex = this.defaultIndex;
            return false;
         }
      }
   }

   public void resetToDefault() {
      this.currentIndex = this.defaultIndex;
   }

   public String getCurrentInternalValue() {
      return this.internalValues[this.currentIndex];
   }

   public String getPropertyKey() {
      return this.propertyKey;
   }

   public boolean loadFromProperties(Properties var1) {
      this.resetToDefault();
      if (var1 == null) {
         return false;
      } else {
         String var2 = var1.getProperty(this.propertyKey);
         return var2 == null ? false : this.setByName(var2);
      }
   }

   public String getDisplayValue() {
      return this.displayValues[this.currentIndex];
   }

   public String getDisplayKey() {
      return this.displayKey;
   }

   public EnumProperty(String var1, String[] var2, String var3, String[] var4, int var5) {
      this.internalValues = null;
      this.displayKey = null;
      this.displayValues = null;
      this.currentIndex = 0;
      this.propertyKey = var1;
      this.internalValues = var2;
      this.displayKey = var3;
      this.displayValues = var4;
      this.defaultIndex = var5;
      if (var2.length != var4.length) {
         throw new IllegalArgumentException("Property and user values have different lengths: " + var2.length + " != " + var4.length);
      } else if (var5 >= 0 && var5 < var2.length) {
         this.currentIndex = var5;
      } else {
         throw new IllegalArgumentException("Invalid default value: " + var5);
      }
   }

   public void setIndex(int var1) {
      this.currentIndex = var1;
      if (this.currentIndex < 0 || this.currentIndex >= this.internalValues.length) {
         this.currentIndex = this.defaultIndex;
      }
   }

   public void saveToProperties(Properties var1) {
      if (var1 != null) {
         var1.setProperty(this.getPropertyKey(), this.getCurrentInternalValue());
      }
   }

   public void cycle(boolean var1) {
      byte var2 = 0;
      int var3 = this.internalValues.length - 1;
      this.currentIndex = Config.clampInt(this.currentIndex, var2, var3);
      if (var1) {
         this.currentIndex++;
         if (this.currentIndex > var3) {
            this.currentIndex = var2;
         }
      } else {
         this.currentIndex--;
         if (this.currentIndex < var2) {
            this.currentIndex = var3;
         }
      }
   }

   public int getCurrentIndex() {
      return this.currentIndex;
   }

   @Override
   public String toString() {
      return this.propertyKey + "=" + this.getCurrentInternalValue() + " [" + Config.joinObjects(this.internalValues) + "], value: " + this.currentIndex;
   }
}
