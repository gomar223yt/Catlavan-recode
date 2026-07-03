package sg;

public class Г必 extends Лм implements Ж弟 {
   static ЦА HALF;
   static ъо OPEN;
   static ОП FACING;
   static ЦА HINGE;
   static ъо POWERED;
   4ч stateContainer;
   щЩ material;
   static 9Ы SOUTH_AABB;
   static 9Ы NORTH_AABB;
   static 9Ы WEST_AABB;
   static 9Ы EAST_AABB;

   @Override
   public long getPositionRandom(йщ var1, цМ var2) {
      return УХ.getCoordinateRandom(var2.getX(), var2.down(var1.get(HALF) == Ч_.LOWER ? 0 : 1).getY(), var2.getZ());
   }

   public boolean isOpen(йщ var1) {
      return (Boolean)var1.get(OPEN);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HALF, FACING, OPEN, HINGE, POWERED);
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   public static boolean isWooden(йщ var0) {
      return var0.getBlock() instanceof Г必 && (var0.getMaterial() == щЩ.WOOD || var0.getMaterial() == щЩ.NETHER_WOOD);
   }

   protected Г必(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH)).with(OPEN, Boolean.valueOf(false))).with(HINGE, Ч7.LEFT))
               .with(POWERED, Boolean.valueOf(false)))
            .with(HALF, Ч_.LOWER)
      );
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      switch (Ли.$SwitchMap$net$minecraft$pathfinding$PathType[var4.ordinal()]) {
         case 1:
            return (Boolean)var1.get(OPEN);
         case 2:
            return false;
         case 3:
            return (Boolean)var1.get(OPEN);
         default:
            return false;
      }
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (this.material == щЩ.IRON) {
         return _8.PASS;
      } else {
         var1 = (йщ)var1.func_235896_a_(OPEN);
         var2.setBlockState(var3, var1, 10);
         var2.playEvent(var4, var1.get(OPEN) ? this.getOpenSound() : this.getCloseSound(), var3, 0);
         return _8.func_233537_a_(var2.isRemote);
      }
   }

   public void openDoor(Вг var1, йщ var2, цМ var3, boolean var4) {
      if (var2.isIn(this) && (Boolean)var2.get(OPEN) != var4) {
         var1.setBlockState(var3, (йщ)var2.with(OPEN, Boolean.valueOf(var4)), 10);
         this.playSound(var1, var3, var4);
      }
   }

   private void playSound(Вг var1, цМ var2, boolean var3) {
      var1.playEvent((М3)null, var3 ? this.getOpenSound() : this.getCloseSound(), var2, 0);
   }

   public static void к必() {
      FACING = рЬ.HORIZONTAL_FACING;
      OPEN = Бм.OPEN;
      HINGE = Бм.DOOR_HINGE;
      POWERED = Бм.POWERED;
      HALF = Бм.DOUBLE_BLOCK_HALF;
      SOUTH_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 16.0, 16.0, 3.0);
      NORTH_AABB = Лм.makeCuboidShape(0.0, 0.0, 13.0, 16.0, 16.0, 16.0);
      WEST_AABB = Лм.makeCuboidShape(13.0, 0.0, 0.0, 16.0, 16.0, 16.0);
      EAST_AABB = Лм.makeCuboidShape(0.0, 0.0, 0.0, 3.0, 16.0, 16.0);
   }

   @Override
   public йщ mirror(йщ var1, СЮ var2) {
      return var2 == СЮ.NONE ? var1 : (йщ)var1.rotate(var2.toRotation((弟l)var1.get(FACING))).func_235896_a_(HINGE);
   }

   @Override
   public void onBlockPlacedBy(Вг var1, цМ var2, йщ var3, ск var4, мЕ var5) {
      var1.setBlockState(var2.up(), (йщ)var3.with(HALF, Ч_.UPPER), 3);
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      Ч_ var7 = (Ч_)var1.get(HALF);
      if (var2.getAxis() == 弟l$ы.Y && var7 == Ч_.LOWER == (var2 == 弟l.UP)) {
         return var3.isIn(this) && var3.get(HALF) != var7
            ? (йщ)((йщ)((йщ)((йщ)var1.with(FACING, (弟l)var3.get(FACING))).with(OPEN, (Boolean)var3.get(OPEN))).with(HINGE, (Ч7)var3.get(HINGE)))
               .with(POWERED, (Boolean)var3.get(POWERED))
            : Рщ.AIR.getDefaultState();
      } else {
         return var7 == Ч_.LOWER && var2 == 弟l.DOWN && !var1.isValidPosition(var4, var5)
            ? Рщ.AIR.getDefaultState()
            : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      }
   }

   public static boolean isWooden(Вг var0, цМ var1) {
      return isWooden(var0.getBlockState(var1));
   }

   private int getOpenSound() {
      return this.material == щЩ.IRON ? 1005 : 1006;
   }

   @Override
   public Б9 getPushReaction(йщ var1) {
      return Б9.DESTROY;
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      boolean var7 = var2.isBlockPowered(var3) || var2.isBlockPowered(var3.offset(var1.get(HALF) == Ч_.LOWER ? 弟l.UP : 弟l.DOWN));
      if (var4 != this && var7 != (Boolean)var1.get(POWERED)) {
         if (var7 != (Boolean)var1.get(OPEN)) {
            this.playSound(var2, var3, var7);
         }

         var2.setBlockState(var3, (йщ)((йщ)var1.with(POWERED, Boolean.valueOf(var7))).with(OPEN, Boolean.valueOf(var7)), 2);
      }
   }

   private Ч7 getHingeSide(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      弟l var4 = var1.getPlacementHorizontalFacing();
      цМ var5 = var3.up();
      弟l var6 = var4.rotateYCCW();
      цМ var7 = var3.offset(var6);
      йщ var8 = var2.getBlockState(var7);
      цМ var9 = var5.offset(var6);
      йщ var10 = var2.getBlockState(var9);
      弟l var11 = var4.rotateY();
      цМ var12 = var3.offset(var11);
      йщ var13 = var2.getBlockState(var12);
      цМ var14 = var5.offset(var11);
      йщ var15 = var2.getBlockState(var14);
      int var16 = (var8.hasOpaqueCollisionShape(var2, var7) ? -1 : 0)
         + (var10.hasOpaqueCollisionShape(var2, var9) ? -1 : 0)
         + (var13.hasOpaqueCollisionShape(var2, var12) ? 1 : 0)
         + (var15.hasOpaqueCollisionShape(var2, var14) ? 1 : 0);
      boolean var17 = var8.isIn(this) && var8.get(HALF) == Ч_.LOWER;
      boolean var18 = var13.isIn(this) && var13.get(HALF) == Ч_.LOWER;
      if ((!var17 || var18) && var16 <= 0) {
         if ((!var18 || var17) && var16 >= 0) {
            int var19 = var4.getXOffset();
            int var20 = var4.getZOffset();
            Ды var21 = var1.getHitVec();
            double var22 = var21.x - (double)var3.getX();
            double var24 = var21.z - (double)var3.getZ();
            return var19 < 0 && var24 < 0.5 || var19 > 0 && var24 > 0.5 || var20 < 0 && var22 > 0.5 || var20 > 0 && var22 < 0.5 ? Ч7.RIGHT : Ч7.LEFT;
         } else {
            return Ч7.LEFT;
         }
      } else {
         return Ч7.RIGHT;
      }
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote && var4.isCreative()) {
         Юх.removeBottomHalf(var1, var2, var3, var4);
      }

      super.onBlockHarvested(var1, var2, var3, var4);
   }

   @Override
   public boolean isValidPosition(йщ var1, да var2, цМ var3) {
      цМ var4 = var3.down();
      йщ var5 = var2.getBlockState(var4);
      return var1.get(HALF) == Ч_.LOWER ? var5.isSolidSide(var2, var4, 弟l.UP) : var5.isIn(this);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      弟l var5 = (弟l)var1.get(FACING);
      boolean var6 = !(Boolean)var1.get(OPEN);
      boolean var7 = var1.get(HINGE) == Ч7.RIGHT;
      switch (Ли.$SwitchMap$net$minecraft$util$Direction[var5.ordinal()]) {
         case 1:
         default:
            return var6 ? EAST_AABB : (var7 ? NORTH_AABB : SOUTH_AABB);
         case 2:
            return var6 ? SOUTH_AABB : (var7 ? EAST_AABB : WEST_AABB);
         case 3:
            return var6 ? WEST_AABB : (var7 ? SOUTH_AABB : NORTH_AABB);
         case 4:
            return var6 ? NORTH_AABB : (var7 ? WEST_AABB : EAST_AABB);
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      цМ var2 = var1.getPos();
      if (var2.getY() < 255 && var1.getWorld().getBlockState(var2.up()).isReplaceable(var1)) {
         Вг var3 = var1.getWorld();
         boolean var4 = var3.isBlockPowered(var2) || var3.isBlockPowered(var2.up());
         return (йщ)((йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing())).with(HINGE, this.getHingeSide(var1)))
                  .with(POWERED, Boolean.valueOf(var4)))
               .with(OPEN, Boolean.valueOf(var4)))
            .with(HALF, Ч_.LOWER);
      } else {
         return null;
      }
   }

   private int getCloseSound() {
      return this.material == щЩ.IRON ? 1011 : 1012;
   }
}
