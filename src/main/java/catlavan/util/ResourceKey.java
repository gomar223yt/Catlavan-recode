package catlavan.util;

import catlavan.lib.optifine.Config;
import java.lang.constant.Constable;
import sg.СХ;

public class ResourceKey implements Constable, Comparable {
   @Override
   public String toString() {
      return this.ю必 == null ? this.й + "" : this.й + ":" + Config.joinIntArray(this.ю必);
   }

   public boolean matches(СХ var1, int var2) {
      return this.й != var1 ? false : this.ю必 == null || Config.intInArray(var2, this.ю必);
   }

   public СХ getRegistry() {
      return this.й;
   }

   public boolean addId(int var1) {
      if (this.ю必 == null) {
         this.ю必 = new int[]{var1};
         return true;
      } else if (this.containsId(var1)) {
         return false;
      } else {
         this.ю必 = Config.intArrayAppend(this.ю必, var1);
         return true;
      }
   }

   private boolean containsId(int var1) {
      return this.ю必 == null ? false : Config.intInArray(var1, this.ю必);
   }

   public ResourceKey(СХ var1) {
      this(var1, (int[])null);
   }

   public int[] getIds() {
      return this.ю必;
   }

   public ResourceKey(СХ var1, int var2) {
      this(var1, new int[]{var2});
   }

   public ResourceKey(СХ var1, int[] var2) {
      this.й = var1;
      this.ю必 = var2;
   }

   public static boolean matchesAny(СХ var0, int var1, ResourceKey[] var2) {
      if (var2 == null) {
         return false;
      } else {
         for (int var3 = 0; var3 < var2.length; var3++) {
            ResourceKey var4 = var2[var3];
            if (var4.matches(var0, var1)) {
               return true;
            }
         }

         return false;
      }
   }
}
