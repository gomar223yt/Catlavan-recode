package sg;

import com.google.common.collect.Lists;
import java.util.List;

public class кл implements Я弟 {
   кл sibling;
   кл parent;
   List children = Lists.newArrayList();
   float mod;
   кл ancestor;
   float y;
   кл thread;
   int x;
   float change;
   float shift;
   int index;
   6а advancement;

   private кл apportion(кл var1) {
      if (this.sibling == null) {
         return var1;
      } else {
         кл var2 = this;
         кл var3 = this;
         кл var4 = this.sibling;
         кл var5 = (кл)this.parent.children.get(0);
         float var6 = this.mod;
         float var7 = this.mod;
         float var8 = var4.mod;

         float var9;
         for (var9 = var5.mod; var4.getLastChild() != null && var2.getFirstChild() != null; var7 += var3.mod) {
            var4 = var4.getLastChild();
            var2 = var2.getFirstChild();
            var5 = var5.getFirstChild();
            var3 = var3.getLastChild();
            var3.ancestor = this;
            float var10 = var4.y + var8 - (var2.y + var6) + 1.0F;
            if (var10 > 0.0F) {
               var4.getAncestor(this, var1).moveSubtree(this, var10);
               var6 += var10;
               var7 += var10;
            }

            var8 += var4.mod;
            var6 += var2.mod;
            var9 += var5.mod;
         }

         if (var4.getLastChild() != null && var3.getLastChild() == null) {
            var3.thread = var4.getLastChild();
            var3.mod += var8 - var7;
         } else {
            if (var2.getFirstChild() != null && var5.getFirstChild() == null) {
               var5.thread = var2.getFirstChild();
               var5.mod += var6 - var9;
            }

            var1 = this;
         }

         return var1;
      }
   }

   public static void layout(6а var0) {
      if (var0.getDisplay() == null) {
         throw new IllegalArgumentException("Can't position children of an invisible root!");
      } else {
         кл var1 = new кл(var0, (кл)null, (кл)null, 1, 0);
         var1.firstWalk();
         float var2 = var1.secondWalk(0.0F, 0, var1.y);
         if (var2 < 0.0F) {
            var1.thirdWalk(-var2);
         }

         var1.updatePosition();
      }
   }

   private float secondWalk(float var1, int var2, float var3) {
      this.y += var1;
      this.x = var2;
      if (this.y < var3) {
         var3 = this.y;
      }

      for (кл var5 : this.children) {
         var3 = var5.secondWalk(var1 + this.mod, var2 + 1, var3);
      }

      return var3;
   }

   private кл getAncestor(кл var1, кл var2) {
      return this.ancestor != null && var1.parent.children.contains(this.ancestor) ? this.ancestor : var2;
   }

   private void executeShifts() {
      float var1 = 0.0F;
      float var2 = 0.0F;

      for (int var3 = this.children.size() - 1; var3 >= 0; var3--) {
         кл var4 = (кл)this.children.get(var3);
         var4.y += var1;
         var4.mod += var1;
         var2 += var4.change;
         var1 += var4.shift + var2;
      }
   }

   private кл getLastChild() {
      if (this.thread != null) {
         return this.thread;
      } else {
         return !this.children.isEmpty() ? (кл)this.children.get(this.children.size() - 1) : null;
      }
   }

   private void moveSubtree(кл var1, float var2) {
      float var3 = (float)(var1.index - this.index);
      if (var3 != 0.0F) {
         var1.change -= var2 / var3;
         this.change += var2 / var3;
      }

      var1.shift += var2;
      var1.y += var2;
      var1.mod += var2;
   }

   private void thirdWalk(float var1) {
      this.y += var1;

      for (кл var3 : this.children) {
         var3.thirdWalk(var1);
      }
   }

   private кл buildSubTree(6а var1, кл var2) {
      if (var1.getDisplay() != null) {
         var2 = new кл(var1, this, var2, this.children.size() + 1, this.x + 1);
         this.children.add(var2);
      } else {
         for (6а var4 : var1.getChildren()) {
            var2 = this.buildSubTree(var4, var2);
         }
      }

      return var2;
   }

   private void firstWalk() {
      if (this.children.isEmpty()) {
         if (this.sibling != null) {
            this.y = this.sibling.y + 1.0F;
         } else {
            this.y = 0.0F;
         }
      } else {
         кл var1 = null;

         for (кл var3 : this.children) {
            var3.firstWalk();
            var1 = var3.apportion(var1 == null ? var3 : var1);
         }

         this.executeShifts();
         float var4 = (((кл)this.children.get(0)).y + ((кл)this.children.get(this.children.size() - 1)).y) / 2.0F;
         if (this.sibling != null) {
            this.y = this.sibling.y + 1.0F;
            this.mod = this.y - var4;
         } else {
            this.y = var4;
         }
      }
   }

   public кл(6а var1, кл var2, кл var3, int var4, int var5) {
      if (var1.getDisplay() == null) {
         throw new IllegalArgumentException("Can't position an invisible advancement!");
      } else {
         this.advancement = var1;
         this.parent = var2;
         this.sibling = var3;
         this.index = var4;
         this.ancestor = this;
         this.x = var5;
         this.y = -1.0F;
         кл var6 = null;

         for (6а var8 : var1.getChildren()) {
            var6 = this.buildSubTree(var8, var6);
         }
      }
   }

   private кл getFirstChild() {
      if (this.thread != null) {
         return this.thread;
      } else {
         return !this.children.isEmpty() ? (кл)this.children.get(0) : null;
      }
   }

   private void updatePosition() {
      if (this.advancement.getDisplay() != null) {
         this.advancement.getDisplay().setPosition((float)this.x, this.y);
      }

      if (!this.children.isEmpty()) {
         for (кл var2 : this.children) {
            var2.updatePosition();
         }
      }
   }
}
