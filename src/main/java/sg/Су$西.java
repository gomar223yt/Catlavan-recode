package sg;

import com.google.common.collect.Maps;
import java.lang.constant.Constable;
import java.util.Map;
import java.util.function.BiFunction;

public enum Су$西 implements Constable, Comparable {
   Су$西[] $VALUES;
   String name;
   BiFunction offsetFunc;
   Map BY_NAME;
   Су$西 FEET;
   Су$西 EYES;

   private Су$西(String var3, BiFunction var4) {
      this.name = var3;
      this.offsetFunc = var4;
   }

   public static Су$西 getByName(String var0) {
      return (Су$西)BY_NAME.get(var0);
   }

   public Ды apply(ЪЮ var1) {
      return (Ды)this.offsetFunc.apply(var1.getPositionVec(), var1);
   }

   public Ды apply(Эп var1) {
      ЪЮ var2 = var1.getEntity();
      return var2 == null ? var1.getPos() : (Ды)this.offsetFunc.apply(var1.getPos(), var2);
   }

   public static void Бщ() {
      FEET = new Су$西("feet", (var0, var1) -> var0);
      EYES = new Су$西("eyes", (var0, var1) -> new Ды(var0.x, var0.y + (double)var1.getEyeHeight(), var0.z));
      $VALUES = $values();
      BY_NAME = (Map)诶У.make(Maps.newHashMap(), var0 -> {
         for (Су$西 var4 : values()) {
            var0.put(var4.name, var4);
         }
      });
   }
}
