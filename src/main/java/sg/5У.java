package sg;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMap.Builder;
import java.util.Map;

public class 5У extends Лм implements Ж弟, 6ь, Оз, 4l {
   static ъо WATERLOGGED;
   Map stateToShapeMap;
   static ЦА WALL_HEIGHT_NORTH;
   9Ы WALL_CONNECTION_NORTH_SIDE_SHAPE;
   static ЦА WALL_HEIGHT_EAST;
   9Ы WALL_CONNECTION_EAST_SIDE_SHAPE;
   static ЦА WALL_HEIGHT_SOUTH;
   9Ы WALL_CONNECTION_SOUTH_SIDE_SHAPE;
   static ЦА WALL_HEIGHT_WEST;
   9Ы WALL_CONNECTION_WEST_SIDE_SHAPE;
   Map stateToCollisionShapeMap;
   static ъо UP;
   4ч stateContainer;
   9Ы CENTER_POLE_SHAPE;

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      Сй var4 = var1.getWorld().getFluidState(var1.getPos());
      цМ var5 = var3.north();
      цМ var6 = var3.east();
      цМ var7 = var3.south();
      цМ var8 = var3.west();
      цМ var9 = var3.up();
      йщ var10 = var2.getBlockState(var5);
      йщ var11 = var2.getBlockState(var6);
      йщ var12 = var2.getBlockState(var7);
      йщ var13 = var2.getBlockState(var8);
      йщ var14 = var2.getBlockState(var9);
      boolean var15 = this.shouldConnect(var10, var10.isSolidSide(var2, var5, 弟l.SOUTH), 弟l.SOUTH);
      boolean var16 = this.shouldConnect(var11, var11.isSolidSide(var2, var6, 弟l.WEST), 弟l.WEST);
      boolean var17 = this.shouldConnect(var12, var12.isSolidSide(var2, var7, 弟l.NORTH), 弟l.NORTH);
      boolean var18 = this.shouldConnect(var13, var13.isSolidSide(var2, var8, 弟l.EAST), 弟l.EAST);
      йщ var19 = (йщ)this.getDefaultState().with(WATERLOGGED, Boolean.valueOf(var4.getFluid() == яЙ.WATER));
      return this.func_235626_a_(var2, var19, var9, var14, var15, var16, var17, var18);
   }

   @Override
   public boolean propagatesSkylightDown(йщ var1, O0 var2, цМ var3) {
      return !(Boolean)var1.get(WATERLOGGED);
   }

   private static 9Ы getHeightAlteredShape(9Ы var0, Ь7 var1, 9Ы var2, 9Ы var3) {
      if (var1 == Ь7.TALL) {
         return OЯ.or(var0, var3);
      } else {
         return var1 == Ь7.LOW ? OЯ.or(var0, var2) : var0;
      }
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)this.stateToShapeMap.get(var1);
   }

   private static boolean compareShapes(9Ы var0, 9Ы var1) {
      return !OЯ.compare(var1, var0, 弟3.ONLY_FIRST);
   }

   private йщ func_235630_a_(йщ var1, boolean var2, boolean var3, boolean var4, boolean var5, 9Ы var6) {
      return (йщ)((йщ)((йщ)((йщ)var1.with(WALL_HEIGHT_NORTH, this.func_235633_a_(var2, var6, WALL_CONNECTION_NORTH_SIDE_SHAPE)))
               .with(WALL_HEIGHT_EAST, this.func_235633_a_(var3, var6, WALL_CONNECTION_EAST_SIDE_SHAPE)))
            .with(WALL_HEIGHT_SOUTH, this.func_235633_a_(var4, var6, WALL_CONNECTION_SOUTH_SIDE_SHAPE)))
         .with(WALL_HEIGHT_WEST, this.func_235633_a_(var5, var6, WALL_CONNECTION_WEST_SIDE_SHAPE));
   }

   @Override
   public Сй getFluidState(йщ var1) {
      return var1.get(WATERLOGGED) ? яЙ.WATER.getStillFluidState(false) : super.getFluidState(var1);
   }

   private static boolean hasHeightForProperty(йщ var0, ЩФ var1) {
      return var0.get(var1) != Ь7.NONE;
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      return (9Ы)this.stateToCollisionShapeMap.get(var1);
   }

   private йщ func_235625_a_(да var1, йщ var2, цМ var3, йщ var4) {
      boolean var5 = hasHeightForProperty(var2, WALL_HEIGHT_NORTH);
      boolean var6 = hasHeightForProperty(var2, WALL_HEIGHT_EAST);
      boolean var7 = hasHeightForProperty(var2, WALL_HEIGHT_SOUTH);
      boolean var8 = hasHeightForProperty(var2, WALL_HEIGHT_WEST);
      return this.func_235626_a_(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(UP, WALL_HEIGHT_NORTH, WALL_HEIGHT_EAST, WALL_HEIGHT_WEST, WALL_HEIGHT_SOUTH, WATERLOGGED);
   }

   public _У/* $VF was: 5У*/(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(UP, Boolean.valueOf(true))).with(WALL_HEIGHT_NORTH, Ь7.NONE))
                     .with(WALL_HEIGHT_EAST, Ь7.NONE))
                  .with(WALL_HEIGHT_SOUTH, Ь7.NONE))
               .with(WALL_HEIGHT_WEST, Ь7.NONE))
            .with(WATERLOGGED, Boolean.valueOf(false))
      );
      this.stateToShapeMap = this.makeShapes(4.0F, 3.0F, 16.0F, 0.0F, 14.0F, 16.0F);
      this.stateToCollisionShapeMap = this.makeShapes(4.0F, 3.0F, 24.0F, 0.0F, 24.0F, 24.0F);
   }

   private Map makeShapes(float var1, float var2, float var3, float var4, float var5, float var6) {
      float var7 = 8.0F - var1;
      float var8 = 8.0F + var1;
      float var9 = 8.0F - var2;
      float var10 = 8.0F + var2;
      9Ы var11 = Лм.makeCuboidShape((double)var7, 0.0, (double)var7, (double)var8, (double)var3, (double)var8);
      9Ы var12 = Лм.makeCuboidShape((double)var9, (double)var4, 0.0, (double)var10, (double)var5, (double)var10);
      9Ы var13 = Лм.makeCuboidShape((double)var9, (double)var4, (double)var9, (double)var10, (double)var5, 16.0);
      9Ы var14 = Лм.makeCuboidShape(0.0, (double)var4, (double)var9, (double)var10, (double)var5, (double)var10);
      9Ы var15 = Лм.makeCuboidShape((double)var9, (double)var4, (double)var9, 16.0, (double)var5, (double)var10);
      9Ы var16 = Лм.makeCuboidShape((double)var9, (double)var4, 0.0, (double)var10, (double)var6, (double)var10);
      9Ы var17 = Лм.makeCuboidShape((double)var9, (double)var4, (double)var9, (double)var10, (double)var6, 16.0);
      9Ы var18 = Лм.makeCuboidShape(0.0, (double)var4, (double)var9, (double)var10, (double)var6, (double)var10);
      9Ы var19 = Лм.makeCuboidShape((double)var9, (double)var4, (double)var9, 16.0, (double)var6, (double)var10);
      Builder var20 = ImmutableMap.builder();

      for (Boolean var22 : UP.getAllowedValues()) {
         for (Ь7 var24 : WALL_HEIGHT_EAST.getAllowedValues()) {
            for (Ь7 var26 : WALL_HEIGHT_NORTH.getAllowedValues()) {
               for (Ь7 var28 : WALL_HEIGHT_WEST.getAllowedValues()) {
                  for (Ь7 var30 : WALL_HEIGHT_SOUTH.getAllowedValues()) {
                     9Ы var31 = OЯ.empty();
                     var31 = getHeightAlteredShape(var31, var24, var15, var19);
                     var31 = getHeightAlteredShape(var31, var28, var14, var18);
                     var31 = getHeightAlteredShape(var31, var26, var12, var16);
                     var31 = getHeightAlteredShape(var31, var30, var13, var17);
                     if (var22) {
                        var31 = OЯ.or(var31, var11);
                     }

                     йщ var32 = (йщ)((йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(UP, var22)).with(WALL_HEIGHT_EAST, var24)).with(WALL_HEIGHT_WEST, var28))
                           .with(WALL_HEIGHT_NORTH, var26))
                        .with(WALL_HEIGHT_SOUTH, var30);
                     var20.put((йщ)var32.with(WATERLOGGED, Boolean.valueOf(false)), var31);
                     var20.put((йщ)var32.with(WATERLOGGED, Boolean.valueOf(true)), var31);
                  }
               }
            }
         }
      }

      return var20.build();
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      switch (Зя.$SwitchMap$net$minecraft$util$Mirror[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)var1.with(WALL_HEIGHT_NORTH, (Ь7)var1.get(WALL_HEIGHT_SOUTH))).with(WALL_HEIGHT_SOUTH, (Ь7)var1.get(WALL_HEIGHT_NORTH));
         case 2:
            return (йщ)((йщ)var1.with(WALL_HEIGHT_EAST, (Ь7)var1.get(WALL_HEIGHT_WEST))).with(WALL_HEIGHT_WEST, (Ь7)var1.get(WALL_HEIGHT_EAST));
         default:
            return super.mirror(var1, var2);
      }
   }

   private boolean func_235628_a_(йщ var1, йщ var2, 9Ы var3) {
      boolean var4 = var2.getBlock() instanceof 5У && (Boolean)var2.get(UP);
      if (var4) {
         return true;
      } else {
         Ь7 var5 = (Ь7)var1.get(WALL_HEIGHT_NORTH);
         Ь7 var6 = (Ь7)var1.get(WALL_HEIGHT_SOUTH);
         Ь7 var7 = (Ь7)var1.get(WALL_HEIGHT_EAST);
         Ь7 var8 = (Ь7)var1.get(WALL_HEIGHT_WEST);
         boolean var9 = var6 == Ь7.NONE;
         boolean var10 = var8 == Ь7.NONE;
         boolean var11 = var7 == Ь7.NONE;
         boolean var12 = var5 == Ь7.NONE;
         boolean var13 = var12 && var9 && var10 && var11 || var12 != var9 || var10 != var11;
         if (var13) {
            return true;
         } else {
            boolean var14 = var5 == Ь7.TALL && var6 == Ь7.TALL || var7 == Ь7.TALL && var8 == Ь7.TALL;
            return var14 ? false : var2.getBlock().isIn(Еи.WALL_POST_OVERRIDE) || compareShapes(var3, CENTER_POLE_SHAPE);
         }
      }
   }

   private йщ func_235626_a_(да var1, йщ var2, цМ var3, йщ var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      9Ы var9 = var4.getCollisionShape(var1, var3).project(弟l.DOWN);
      йщ var10 = this.func_235630_a_(var2, var5, var6, var7, var8, var9);
      return (йщ)var10.with(UP, Boolean.valueOf(this.func_235628_a_(var10, var4, var9)));
   }

   private Ь7 func_235633_a_(boolean var1, 9Ы var2, 9Ы var3) {
      if (var1) {
         return compareShapes(var2, var3) ? Ь7.TALL : Ь7.LOW;
      } else {
         return Ь7.NONE;
      }
   }

   private boolean shouldConnect(йщ var1, boolean var2, 弟l var3) {
      Лм var4 = var1.getBlock();
      boolean var5 = var4 instanceof ОГ && ОГ.isParallel(var1, var3);
      return var1.isIn(Еи.WALLS) || !cannotAttach(var4) && var2 || var4 instanceof А5 || var5;
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   private йщ func_235627_a_(да var1, цМ var2, йщ var3, цМ var4, йщ var5, 弟l var6) {
      弟l var7 = var6.getOpposite();
      boolean var8 = var6 == 弟l.NORTH ? this.shouldConnect(var5, var5.isSolidSide(var1, var4, var7), var7) : hasHeightForProperty(var3, WALL_HEIGHT_NORTH);
      boolean var9 = var6 == 弟l.EAST ? this.shouldConnect(var5, var5.isSolidSide(var1, var4, var7), var7) : hasHeightForProperty(var3, WALL_HEIGHT_EAST);
      boolean var10 = var6 == 弟l.SOUTH ? this.shouldConnect(var5, var5.isSolidSide(var1, var4, var7), var7) : hasHeightForProperty(var3, WALL_HEIGHT_SOUTH);
      boolean var11 = var6 == 弟l.WEST ? this.shouldConnect(var5, var5.isSolidSide(var1, var4, var7), var7) : hasHeightForProperty(var3, WALL_HEIGHT_WEST);
      цМ var12 = var2.up();
      йщ var13 = var1.getBlockState(var12);
      return this.func_235626_a_(var1, var3, var12, var13, var8, var9, var10, var11);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      if ((Boolean)var1.get(WATERLOGGED)) {
         var4.getPendingFluidTicks().scheduleTick(var5, яЙ.WATER, яЙ.WATER.getTickRate(var4));
      }

      if (var2 == 弟l.DOWN) {
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         return var2 == 弟l.UP ? this.func_235625_a_(var4, var1, var6, var3) : this.func_235627_a_(var4, var5, var1, var6, var3, var2);
      }
   }

   public static void еА() {
      UP = Бм.UP;
      WALL_HEIGHT_EAST = Бм.WALL_HEIGHT_EAST;
      WALL_HEIGHT_NORTH = Бм.WALL_HEIGHT_NORTH;
      WALL_HEIGHT_SOUTH = Бм.WALL_HEIGHT_SOUTH;
      WALL_HEIGHT_WEST = Бм.WALL_HEIGHT_WEST;
      WATERLOGGED = Бм.WATERLOGGED;
      CENTER_POLE_SHAPE = Лм.makeCuboidShape(7.0, 0.0, 7.0, 9.0, 16.0, 9.0);
      WALL_CONNECTION_NORTH_SIDE_SHAPE = Лм.makeCuboidShape(7.0, 0.0, 0.0, 9.0, 16.0, 9.0);
      WALL_CONNECTION_SOUTH_SIDE_SHAPE = Лм.makeCuboidShape(7.0, 0.0, 7.0, 9.0, 16.0, 16.0);
      WALL_CONNECTION_WEST_SIDE_SHAPE = Лм.makeCuboidShape(0.0, 0.0, 7.0, 9.0, 16.0, 9.0);
      WALL_CONNECTION_EAST_SIDE_SHAPE = Лм.makeCuboidShape(7.0, 0.0, 7.0, 16.0, 16.0, 9.0);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      switch (Зя.$SwitchMap$net$minecraft$util$Rotation[var2.ordinal()]) {
         case 1:
            return (йщ)((йщ)((йщ)((йщ)var1.with(WALL_HEIGHT_NORTH, (Ь7)var1.get(WALL_HEIGHT_SOUTH))).with(WALL_HEIGHT_EAST, (Ь7)var1.get(WALL_HEIGHT_WEST)))
                  .with(WALL_HEIGHT_SOUTH, (Ь7)var1.get(WALL_HEIGHT_NORTH)))
               .with(WALL_HEIGHT_WEST, (Ь7)var1.get(WALL_HEIGHT_EAST));
         case 2:
            return (йщ)((йщ)((йщ)((йщ)var1.with(WALL_HEIGHT_NORTH, (Ь7)var1.get(WALL_HEIGHT_EAST))).with(WALL_HEIGHT_EAST, (Ь7)var1.get(WALL_HEIGHT_SOUTH)))
                  .with(WALL_HEIGHT_SOUTH, (Ь7)var1.get(WALL_HEIGHT_WEST)))
               .with(WALL_HEIGHT_WEST, (Ь7)var1.get(WALL_HEIGHT_NORTH));
         case 3:
            return (йщ)((йщ)((йщ)((йщ)var1.with(WALL_HEIGHT_NORTH, (Ь7)var1.get(WALL_HEIGHT_WEST))).with(WALL_HEIGHT_EAST, (Ь7)var1.get(WALL_HEIGHT_NORTH)))
                  .with(WALL_HEIGHT_SOUTH, (Ь7)var1.get(WALL_HEIGHT_EAST)))
               .with(WALL_HEIGHT_WEST, (Ь7)var1.get(WALL_HEIGHT_SOUTH));
         default:
            return var1;
      }
   }
}
