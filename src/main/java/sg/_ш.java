package sg;

import com.google.common.collect.UnmodifiableIterator;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Map;

public class _ш extends Лм implements Ж弟, 6ь, Оз, 4l {
   Object2IntMap statePaletteMap = new Object2IntOpenHashMap();
   9Ы[] shapes;
   static ъо NORTH;
   static ъо SOUTH;
   static ъо EAST;
   static ъо WEST;
   static ъо WATERLOGGED;
   9Ы[] collisionShapes;
   4ч stateContainer;
   Map FACING_TO_PROPERTY_MAP;

   protected int getIndex(йщ var1) {
      return this.statePaletteMap.computeIntIfAbsent(var1, var0 -> {
         int var1x = 0;
         if ((Boolean)var0.get(NORTH)) {
            var1x |= getMask(弟l.NORTH);
         }

         if ((Boolean)var0.get(EAST)) {
            var1x |= getMask(弟l.EAST);
         }

         if ((Boolean)var0.get(SOUTH)) {
            var1x |= getMask(弟l.SOUTH);
         }

         if ((Boolean)var0.get(WEST)) {
            var1x |= getMask(弟l.WEST);
         }

         return var1x;
      });
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.shapes[this.getIndex(var1)];
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (ЙI.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(SOUTH))).with(EAST, (Boolean)var1.get(WEST))).with(SOUTH, (Boolean)var1.get(NORTH)))
               .with(WEST, (Boolean)var1.get(EAST));
         case 2:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(EAST))).with(EAST, (Boolean)var1.get(SOUTH))).with(SOUTH, (Boolean)var1.get(WEST)))
               .with(WEST, (Boolean)var1.get(NORTH));
         case 3:
            return (йщ)((йщ)((йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(WEST))).with(EAST, (Boolean)var1.get(NORTH))).with(SOUTH, (Boolean)var1.get(EAST)))
               .with(WEST, (Boolean)var1.get(SOUTH));
         default:
            return var1;
      }
   }

   @Override
   public boolean propagatesSkylightDown(йщ var1, O0 var2, цМ var3) {
      return !(Boolean)var1.get(WATERLOGGED);
   }

   protected _ш(float var1, float var2, float var3, float var4, float var5, щя$ф var6) {
      super(var6);
      this.collisionShapes = this.makeShapes(var1, var2, var5, 0.0F, var5);
      this.shapes = this.makeShapes(var1, var2, var3, 0.0F, var4);
      UnmodifiableIterator var7 = this.stateContainer.getValidStates().iterator();

      while (var7.hasNext()) {
         йщ var8 = (йщ)var7.next();
         this.getIndex(var8);
      }
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return this.collisionShapes[this.getIndex(var1)];
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   public static void ц诶() {
      NORTH = пЩ.NORTH;
      EAST = пЩ.EAST;
      SOUTH = пЩ.SOUTH;
      WEST = пЩ.WEST;
      WATERLOGGED = Бм.WATERLOGGED;
      FACING_TO_PROPERTY_MAP = пЩ.FACING_TO_PROPERTY_MAP
         .entrySet()
         .stream()
         .filter(var0 -> ((弟l)var0.getKey()).getAxis().isHorizontal())
         .collect(诶У.toMapCollector());
   }

   protected 9Ы[] makeShapes(float var1, float var2, float var3, float var4, float var5) {
      float var6 = 8.0F - var1;
      float var7 = 8.0F + var1;
      float var8 = 8.0F - var2;
      float var9 = 8.0F + var2;
      9Ы var10 = Лм.makeCuboidShape((double)var6, 0.0, (double)var6, (double)var7, (double)var3, (double)var7);
      9Ы var11 = Лм.makeCuboidShape((double)var8, (double)var4, 0.0, (double)var9, (double)var5, (double)var9);
      9Ы var12 = Лм.makeCuboidShape((double)var8, (double)var4, (double)var8, (double)var9, (double)var5, 16.0);
      9Ы var13 = Лм.makeCuboidShape(0.0, (double)var4, (double)var8, (double)var9, (double)var5, (double)var9);
      9Ы var14 = Лм.makeCuboidShape((double)var8, (double)var4, (double)var8, 16.0, (double)var5, (double)var9);
      9Ы var15 = OЯ.or(var11, var14);
      9Ы var16 = OЯ.or(var12, var13);
      9Ы[] var17 = new 9Ы[]{
         OЯ.empty(),
         var12,
         var13,
         var16,
         var11,
         OЯ.or(var12, var11),
         OЯ.or(var13, var11),
         OЯ.or(var16, var11),
         var14,
         OЯ.or(var12, var14),
         OЯ.or(var13, var14),
         OЯ.or(var16, var14),
         var15,
         OЯ.or(var12, var15),
         OЯ.or(var13, var15),
         OЯ.or(var16, var15)
      };

      for (int var18 = 0; var18 < 16; var18++) {
         var17[var18] = OЯ.or(var10, var17[var18]);
      }

      return var17;
   }

   private static int getMask(弟l var0) {
      return 1 << var0.getHorizontalIndex();
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      switch (ЙI.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)var1.with(NORTH, (Boolean)var1.get(SOUTH))).with(SOUTH, (Boolean)var1.get(NORTH));
         case 2:
            return (йщ)((йщ)var1.with(EAST, (Boolean)var1.get(WEST))).with(WEST, (Boolean)var1.get(EAST));
         default:
            return super.mirror(var1, var2);
      }
   }
}
