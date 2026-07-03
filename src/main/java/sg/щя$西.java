package sg;

import java.lang.constant.Constable;
import java.util.Arrays;

final class щя$西 implements Constable, Comparable {
   boolean opaqueCube;
   boolean propagatesSkylightDown;
   int opacity;
   9Ы[] renderShapes;
   static 弟l[] DIRECTIONS;
   9Ы collisionShape;
   boolean isCollisionShapeLargerThanFullBlock;
   static int shapeValueLength = 3;
   boolean[] solidSides;
   boolean opaqueCollisionShape;

   private щя$西(йщ var1) {
      Лм var2 = var1.getBlock();
      this.opaqueCube = var1.isOpaqueCube(西4.INSTANCE, цМ.ZERO);
      this.propagatesSkylightDown = var2.propagatesSkylightDown(var1, 西4.INSTANCE, цМ.ZERO);
      this.opacity = var2.getOpacity(var1, 西4.INSTANCE, цМ.ZERO);
      if (!var1.isSolid()) {
         this.renderShapes = null;
      } else {
         this.renderShapes = new 9Ы[DIRECTIONS.length];
         9Ы var3 = var2.getRenderShape(var1, 西4.INSTANCE, цМ.ZERO);

         for (弟l var7 : DIRECTIONS) {
            this.renderShapes[var7.ordinal()] = OЯ.getFaceShape(var3, var7);
         }
      }

      this.collisionShape = var2.getCollisionShape(var1, 西4.INSTANCE, цМ.ZERO, 弟н.dummy());
      this.isCollisionShapeLargerThanFullBlock = Arrays.stream(弟l$ы.values())
         .anyMatch(var1x -> this.collisionShape.getStart(var1x) < 0.0 || this.collisionShape.getEnd(var1x) > 1.0);
      this.solidSides = new boolean[DIRECTIONS.length * shapeValueLength];

      for (弟l var14 : DIRECTIONS) {
         for (Щ诶 var10 : Щ诶.values()) {
            this.solidSides[func_242701_b(var14, var10)] = var10.func_241854_a(var1, 西4.INSTANCE, цМ.ZERO, var14);
         }
      }

      this.opaqueCollisionShape = Лм.isOpaque(var1.getCollisionShape(西4.INSTANCE, цМ.ZERO));
   }

   public boolean isSolidSide(弟l var1, Щ诶 var2) {
      return this.solidSides[func_242701_b(var1, var2)];
   }

   public static void 西Г() {
      DIRECTIONS = 弟l.values();
      shapeValueLength = Щ诶.values().length;
   }

   private static int func_242701_b(弟l var0, Щ诶 var1) {
      return var0.ordinal() * shapeValueLength + var1.ordinal();
   }
}
