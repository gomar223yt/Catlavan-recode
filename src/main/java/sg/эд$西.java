package sg;

import java.lang.constant.Constable;
import java.util.List;
import java.util.function.Function;

public enum эд$西 implements Constable, Comparable {
   эд$西[] $VALUES;
   static эд$西 BOTTOM = new эд$西();
   эд$西 TOP;

   public int insert(List var1, Object var2, Function var3, boolean var4) {
      эд$西 var5 = var4 ? this.opposite() : this;
      if (var5 == BOTTOM) {
         int var8;
         for (var8 = 0; var8 < var1.size(); var8++) {
            эд var9 = (эд)var3.apply(var1.get(var8));
            if (!var9.isOrderLocked() || var9.getPriority() != this) {
               break;
            }
         }

         var1.add(var8, var2);
         return var8;
      } else {
         int var6;
         for (var6 = var1.size() - 1; var6 >= 0; var6--) {
            эд var7 = (эд)var3.apply(var1.get(var6));
            if (!var7.isOrderLocked() || var7.getPriority() != this) {
               break;
            }
         }

         var1.add(var6 + 1, var2);
         return var6 + 1;
      }
   }

   public эд$西 opposite() {
      return this == TOP ? BOTTOM : TOP;
   }

   public static void хЯ() {
      TOP = new эд$西();
      BOTTOM = new эд$西();
      $VALUES = $values();
   }
}
