package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class П弟 extends ф9 implements Ж弟 {
   лЗ dyeColor;
   static Map COLOR_DYE_ITEM_MAP;

   public лЗ getDyeColor() {
      return this.dyeColor;
   }

   public П弟(лЗ var1, ф9$西 var2) {
      super(var2);
      this.dyeColor = var1;
      COLOR_DYE_ITEM_MAP.put(var1, this);
   }

   public static П弟 getItem(лЗ var0) {
      return (П弟)COLOR_DYE_ITEM_MAP.get(var0);
   }

   public static void УХ() {
      COLOR_DYE_ITEM_MAP = Maps.newEnumMap(лЗ.class);
   }

   @Override
   public _8 itemInteractionForEntity(мЕ var1, М3 var2, ск var3, ф var4) {
      if (var3 instanceof ЬЖ) {
         ЬЖ var5 = (ЬЖ)var3;
         if (var5.isAlive() && !var5.getSheared() && var5.getFleeceColor() != this.dyeColor) {
            if (!var2.world.isRemote) {
               var5.setFleeceColor(this.dyeColor);
               var1.shrink(1);
            }

            return _8.func_233537_a_(var2.world.isRemote);
         }
      }

      return _8.PASS;
   }
}
