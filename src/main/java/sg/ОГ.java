package sg;

public class ОГ extends рЬ implements Ж弟 {
   static ъо IN_WALL;
   static ОП HORIZONTAL_FACING;
   static 9Ы AABB_RENDER_BOX_XAXIS_INWALL;
   static 9Ы AABB_RENDER_BOX_ZAXIS_INWALL;
   static 9Ы AABB_COLLISION_BOX_ZAXIS;
   static 9Ы AABB_RENDER_BOX_ZAXIS;
   4ч stateContainer;
   static ъо OPEN;
   static ъо POWERED;
   static 9Ы AABB_HITBOX_XAXIS_INWALL;
   static 9Ы AABB_HITBOX_ZAXIS_INWALL;
   static 9Ы AABB_HITBOX_XAXIS;
   static 9Ы AABB_HITBOX_ZAXIS;
   static 9Ы TRUE_AABB_COLLISION_BOX_ZAXIS;
   static 9Ы AABB_COLLISION_BOX_XAXIS;

   private boolean isWall(йщ var1) {
      return var1.getBlock().isIn(Еи.WALLS);
   }

   @Override
   public 9Ы getRenderShape(йщ var1, O0 var2, цМ var3) {
      if ((Boolean)var1.get(IN_WALL)) {
         return ((弟l)var1.get(HORIZONTAL_FACING)).getAxis() == 弟l$ы.X ? AABB_RENDER_BOX_XAXIS_INWALL : AABB_RENDER_BOX_ZAXIS_INWALL;
      } else {
         return ((弟l)var1.get(HORIZONTAL_FACING)).getAxis() == 弟l$ы.X ? AABB_COLLISION_BOX_ZAXIS : AABB_RENDER_BOX_ZAXIS;
      }
   }

   public ОГ(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(OPEN, Boolean.valueOf(false))).with(POWERED, Boolean.valueOf(false)))
            .with(IN_WALL, Boolean.valueOf(false))
      );
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if ((Boolean)var1.get(OPEN)) {
         var1 = (йщ)var1.with(OPEN, Boolean.valueOf(false));
         var2.setBlockState(var3, var1, 10);
      } else {
         弟l var7 = var4.getHorizontalFacing();
         if (var1.get(HORIZONTAL_FACING) == var7.getOpposite()) {
            var1 = (йщ)var1.with(HORIZONTAL_FACING, var7);
         }

         var1 = (йщ)var1.with(OPEN, Boolean.valueOf(true));
         var2.setBlockState(var3, var1, 10);
      }

      var2.playEvent(var4, var1.get(OPEN) ? 1008 : 1014, var3, 0);
      return _8.func_233537_a_(var2.isRemote);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      if ((Boolean)var1.get(IN_WALL)) {
         return ((弟l)var1.get(HORIZONTAL_FACING)).getAxis() == 弟l$ы.X ? AABB_HITBOX_XAXIS_INWALL : AABB_HITBOX_ZAXIS_INWALL;
      } else {
         return ((弟l)var1.get(HORIZONTAL_FACING)).getAxis() == 弟l$ы.X ? AABB_HITBOX_XAXIS : AABB_HITBOX_ZAXIS;
      }
   }

   public static void ЦЬ() {
      OPEN = Бм.OPEN;
      POWERED = Бм.POWERED;
      IN_WALL = Бм.IN_WALL;
      AABB_HITBOX_ZAXIS = Лм.makeCuboidShape(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
      AABB_HITBOX_XAXIS = Лм.makeCuboidShape(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);
      AABB_HITBOX_ZAXIS_INWALL = Лм.makeCuboidShape(0.0, 0.0, 6.0, 16.0, 13.0, 10.0);
      AABB_HITBOX_XAXIS_INWALL = Лм.makeCuboidShape(6.0, 0.0, 0.0, 10.0, 13.0, 16.0);
      TRUE_AABB_COLLISION_BOX_ZAXIS = Лм.makeCuboidShape(0.0, 0.0, 6.0, 16.0, 24.0, 10.0);
      AABB_COLLISION_BOX_XAXIS = Лм.makeCuboidShape(6.0, 0.0, 0.0, 10.0, 24.0, 16.0);
      AABB_RENDER_BOX_ZAXIS = OЯ.or(Лм.makeCuboidShape(0.0, 5.0, 7.0, 2.0, 16.0, 9.0), Лм.makeCuboidShape(14.0, 5.0, 7.0, 16.0, 16.0, 9.0));
      AABB_COLLISION_BOX_ZAXIS = OЯ.or(Лм.makeCuboidShape(7.0, 5.0, 0.0, 9.0, 16.0, 2.0), Лм.makeCuboidShape(7.0, 5.0, 14.0, 9.0, 16.0, 16.0));
      AABB_RENDER_BOX_ZAXIS_INWALL = OЯ.or(Лм.makeCuboidShape(0.0, 2.0, 7.0, 2.0, 13.0, 9.0), Лм.makeCuboidShape(14.0, 2.0, 7.0, 16.0, 13.0, 9.0));
      AABB_RENDER_BOX_XAXIS_INWALL = OЯ.or(Лм.makeCuboidShape(7.0, 2.0, 0.0, 9.0, 13.0, 2.0), Лм.makeCuboidShape(7.0, 2.0, 14.0, 9.0, 13.0, 16.0));
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      switch (ИТ.$SwitchMap$net$minecraft$pathfinding$PathType[var4.ordinal()]) {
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
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (!var2.isRemote) {
         boolean var7 = var2.isBlockPowered(var3);
         if ((Boolean)var1.get(POWERED) != var7) {
            var2.setBlockState(var3, (йщ)((йщ)var1.with(POWERED, Boolean.valueOf(var7))).with(OPEN, Boolean.valueOf(var7)), 2);
            if ((Boolean)var1.get(OPEN) != var7) {
               var2.playEvent((М3)null, var7 ? 1008 : 1014, var3, 0);
            }
         }
      }
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(HORIZONTAL_FACING, OPEN, POWERED, IN_WALL);
   }

   public static boolean isParallel(йщ var0, 弟l var1) {
      return ((弟l)var0.get(HORIZONTAL_FACING)).getAxis() == var1.rotateY().getAxis();
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      Вг var2 = var1.getWorld();
      цМ var3 = var1.getPos();
      boolean var4 = var2.isBlockPowered(var3);
      弟l var5 = var1.getPlacementHorizontalFacing();
      弟l$ы var6 = var5.getAxis();
      boolean var7 = var6 == 弟l$ы.Z && (this.isWall(var2.getBlockState(var3.west())) || this.isWall(var2.getBlockState(var3.east())))
         || var6 == 弟l$ы.X && (this.isWall(var2.getBlockState(var3.north())) || this.isWall(var2.getBlockState(var3.south())));
      return (йщ)((йщ)((йщ)((йщ)this.getDefaultState().with(HORIZONTAL_FACING, var5)).with(OPEN, Boolean.valueOf(var4))).with(POWERED, Boolean.valueOf(var4)))
         .with(IN_WALL, Boolean.valueOf(var7));
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      弟l$ы var7 = var2.getAxis();
      if (((弟l)var1.get(HORIZONTAL_FACING)).rotateY().getAxis() != var7) {
         return super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
      } else {
         boolean var8 = this.isWall(var3) || this.isWall(var4.getBlockState(var5.offset(var2.getOpposite())));
         return (йщ)var1.with(IN_WALL, Boolean.valueOf(var8));
      }
   }

   @Override
   public 9Ы getCollisionShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      if ((Boolean)var1.get(OPEN)) {
         return OЯ.empty();
      } else {
         return ((弟l)var1.get(HORIZONTAL_FACING)).getAxis() == 弟l$ы.Z ? TRUE_AABB_COLLISION_BOX_ZAXIS : AABB_COLLISION_BOX_XAXIS;
      }
   }
}
