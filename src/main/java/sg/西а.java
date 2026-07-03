package sg;

import com.google.common.collect.Lists;
import it.unimi.dsi.fastutil.booleans.BooleanCollection;
import it.unimi.dsi.fastutil.booleans.BooleanIterable;
import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class 西а implements Iterable, Collection, BooleanIterable, BooleanCollection {
   int originX;
   int originY;
   int width;
   int height;
   Л_ holder;
   List subSlots;

   public int getOriginX() {
      return this.originX;
   }

   public 西а(int var1, int var2, int var3, int var4) {
      this.originX = var1;
      this.originY = var2;
      this.width = var3;
      this.height = var4;
   }

   public void getAllStitchSlots(Consumer var1) {
      if (this.holder != null) {
         var1.accept(this);
      } else if (this.subSlots != null) {
         for (西а var3 : this.subSlots) {
            var3.getAllStitchSlots(var1);
         }
      }
   }

   public Л_ getStitchHolder() {
      return this.holder;
   }

   public boolean addSlot(Л_ var1) {
      if (this.holder != null) {
         return false;
      } else {
         int var2 = var1.width;
         int var3 = var1.height;
         if (var2 <= this.width && var3 <= this.height) {
            if (var2 == this.width && var3 == this.height) {
               this.holder = var1;
               return true;
            } else {
               if (this.subSlots == null) {
                  this.subSlots = Lists.newArrayListWithCapacity(1);
                  this.subSlots.add(new 西а(this.originX, this.originY, var2, var3));
                  int var4 = this.width - var2;
                  int var5 = this.height - var3;
                  if (var5 > 0 && var4 > 0) {
                     int var6 = Math.max(this.height, var4);
                     int var7 = Math.max(this.width, var5);
                     if (var6 >= var7) {
                        this.subSlots.add(new 西а(this.originX, this.originY + var3, var2, var5));
                        this.subSlots.add(new 西а(this.originX + var2, this.originY, var4, this.height));
                     } else {
                        this.subSlots.add(new 西а(this.originX + var2, this.originY, var4, var3));
                        this.subSlots.add(new 西а(this.originX, this.originY + var3, this.width, var5));
                     }
                  } else if (var4 == 0) {
                     this.subSlots.add(new 西а(this.originX, this.originY + var3, var2, var5));
                  } else if (var5 == 0) {
                     this.subSlots.add(new 西а(this.originX + var2, this.originY, var4, var3));
                  }
               }

               for (西а var9 : this.subSlots) {
                  if (var9.addSlot(var1)) {
                     return true;
                  }
               }

               return false;
            }
         } else {
            return false;
         }
      }
   }

   @Override
   public String toString() {
      return "Slot{originX="
         + this.originX
         + ", originY="
         + this.originY
         + ", width="
         + this.width
         + ", height="
         + this.height
         + ", texture="
         + this.holder
         + ", subSlots="
         + this.subSlots
         + "}";
   }

   public int getOriginY() {
      return this.originY;
   }
}
