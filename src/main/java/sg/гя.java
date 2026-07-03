package sg;

import com.google.common.collect.Maps;
import java.util.EnumMap;
import java.util.function.Consumer;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class гя implements Consumer {
   static EnumMap TRANSFORM_LOCAL_TO_GLOBAL;
   Logger LOGGER;
   static EnumMap TRANSFORM_GLOBAL_TO_LOCAL;

   public static АЫ blockCenterToCorner(АЫ var0) {
      Ф8 var1 = Ф8.makeTranslate(0.5F, 0.5F, 0.5F);
      var1.mul(var0.getMatrix());
      var1.mul(Ф8.makeTranslate(-0.5F, -0.5F, -0.5F));
      return new АЫ(var1);
   }

   public static void П5() {
      LOGGER = LogManager.getLogger();
      TRANSFORM_LOCAL_TO_GLOBAL = (EnumMap)诶У.make(Maps.newEnumMap(弟l.class), var0 -> {
         var0.put(弟l.SOUTH, АЫ.identity());
         var0.put(弟l.EAST, new АЫ((0с)null, new ъO(new 0с(0.0F, 1.0F, 0.0F), 90.0F, true), (0с)null, (ъO)null));
         var0.put(弟l.WEST, new АЫ((0с)null, new ъO(new 0с(0.0F, 1.0F, 0.0F), -90.0F, true), (0с)null, (ъO)null));
         var0.put(弟l.NORTH, new АЫ((0с)null, new ъO(new 0с(0.0F, 1.0F, 0.0F), 180.0F, true), (0с)null, (ъO)null));
         var0.put(弟l.UP, new АЫ((0с)null, new ъO(new 0с(1.0F, 0.0F, 0.0F), -90.0F, true), (0с)null, (ъO)null));
         var0.put(弟l.DOWN, new АЫ((0с)null, new ъO(new 0с(1.0F, 0.0F, 0.0F), 90.0F, true), (0с)null, (ъO)null));
      });
      TRANSFORM_GLOBAL_TO_LOCAL = (EnumMap)诶У.make(Maps.newEnumMap(弟l.class), var0 -> {
         for (弟l var4 : 弟l.values()) {
            var0.put(var4, ((АЫ)TRANSFORM_LOCAL_TO_GLOBAL.get(var4)).inverseVanilla());
         }
      });
   }

   public static АЫ getUVLockTransform(АЫ var0, 弟l var1, Supplier var2) {
      弟l var3 = 弟l.rotateFace(var0.getMatrix(), var1);
      АЫ var4 = var0.inverseVanilla();
      if (var4 == null) {
         LOGGER.warn((String)var2.get());
         return new АЫ((0с)null, (ъO)null, new 0с(0.0F, 0.0F, 0.0F), (ъO)null);
      } else {
         АЫ var5 = ((АЫ)TRANSFORM_GLOBAL_TO_LOCAL.get(var1)).composeVanilla(var4).composeVanilla((АЫ)TRANSFORM_LOCAL_TO_GLOBAL.get(var3));
         return blockCenterToCorner(var5);
      }
   }
}
