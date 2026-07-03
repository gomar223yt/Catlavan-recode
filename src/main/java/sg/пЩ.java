package sg;

import com.google.common.collect.Maps;
import java.util.Map;

public class пЩ extends Лм implements Ж弟 {
   9Ы[] shapes;
   static 弟l[] FACING_VALUES;
   static Map FACING_TO_PROPERTY_MAP;
   ъо NORTH;
   ъо EAST;
   ъо SOUTH;
   ъо WEST;
   ъо UP;
   ъо DOWN;

   private 9Ы[] makeShapes(float var1) {
      float var2 = 0.5F - var1;
      float var3 = 0.5F + var1;
      9Ы var4 = Лм.makeCuboidShape(
         (double)(var2 * 16.0F), (double)(var2 * 16.0F), (double)(var2 * 16.0F), (double)(var3 * 16.0F), (double)(var3 * 16.0F), (double)(var3 * 16.0F)
      );
      9Ы[] var5 = new 9Ы[FACING_VALUES.length];

      for (int var6 = 0; var6 < FACING_VALUES.length; var6++) {
         弟l var7 = FACING_VALUES[var6];
         var5[var6] = OЯ.create(
            0.5 + Math.min((double)(-var1), (double)var7.getXOffset() * 0.5),
            0.5 + Math.min((double)(-var1), (double)var7.getYOffset() * 0.5),
            0.5 + Math.min((double)(-var1), (double)var7.getZOffset() * 0.5),
            0.5 + Math.max((double)var1, (double)var7.getXOffset() * 0.5),
            0.5 + Math.max((double)var1, (double)var7.getYOffset() * 0.5),
            0.5 + Math.max((double)var1, (double)var7.getZOffset() * 0.5)
         );
      }

      9Ы[] var10 = new 9Ы[64];

      for (int var11 = 0; var11 < 64; var11++) {
         9Ы var8 = var4;

         for (int var9 = 0; var9 < FACING_VALUES.length; var9++) {
            if ((var11 & 1 << var9) != 0) {
               var8 = OЯ.or(var8, var5[var9]);
            }
         }

         var10[var11] = var8;
      }

      return var10;
   }

   protected пЩ(float var1, щя$ф var2) {
      super(var2);
      this.shapes = this.makeShapes(var1);
   }

   @Override
   public boolean propagatesSkylightDown(йщ var1, O0 var2, цМ var3) {
      return false;
   }

   protected int getShapeIndex(йщ var1) {
      int var2 = 0;

      for (int var3 = 0; var3 < FACING_VALUES.length; var3++) {
         if ((Boolean)var1.get((ЩФ)FACING_TO_PROPERTY_MAP.get(FACING_VALUES[var3]))) {
            var2 |= 1 << var3;
         }
      }

      return var2;
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.shapes[this.getShapeIndex(var1)];
   }

   public static void Ич() {
      FACING_VALUES = 弟l.values();
      NORTH = Бм.NORTH;
      EAST = Бм.EAST;
      SOUTH = Бм.SOUTH;
      WEST = Бм.WEST;
      UP = Бм.UP;
      DOWN = Бм.DOWN;
      FACING_TO_PROPERTY_MAP = (Map)诶У.make(Maps.newEnumMap(弟l.class), var0 -> {
         var0.put(弟l.NORTH, NORTH);
         var0.put(弟l.EAST, EAST);
         var0.put(弟l.SOUTH, SOUTH);
         var0.put(弟l.WEST, WEST);
         var0.put(弟l.UP, UP);
         var0.put(弟l.DOWN, DOWN);
      });
   }
}
