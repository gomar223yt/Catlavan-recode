package sg;

public class э衣 extends ЕК implements Ж弟 {
   static ОП FACING;
   9Ы PART_BASE;
   9Ы PART_LOWER_X;
   9Ы PART_MID_X;
   9Ы PART_UPPER_X;
   9Ы PART_LOWER_Z;
   9Ы PART_MID_Z;
   9Ы PART_UPPER_Z;
   static 9Ы X_AXIS_AABB;
   static 9Ы Z_AXIS_AABB;
   щЖ containerName;
   4ч stateContainer;

   public static void еН() {
      FACING = рЬ.HORIZONTAL_FACING;
      PART_BASE = Лм.makeCuboidShape(2.0, 0.0, 2.0, 14.0, 4.0, 14.0);
      PART_LOWER_X = Лм.makeCuboidShape(3.0, 4.0, 4.0, 13.0, 5.0, 12.0);
      PART_MID_X = Лм.makeCuboidShape(4.0, 5.0, 6.0, 12.0, 10.0, 10.0);
      PART_UPPER_X = Лм.makeCuboidShape(0.0, 10.0, 3.0, 16.0, 16.0, 13.0);
      PART_LOWER_Z = Лм.makeCuboidShape(4.0, 4.0, 3.0, 12.0, 5.0, 13.0);
      PART_MID_Z = Лм.makeCuboidShape(6.0, 5.0, 4.0, 10.0, 10.0, 12.0);
      PART_UPPER_Z = Лм.makeCuboidShape(3.0, 10.0, 0.0, 13.0, 16.0, 16.0);
      X_AXIS_AABB = OЯ.or(PART_BASE, PART_LOWER_X, PART_MID_X, PART_UPPER_X);
      Z_AXIS_AABB = OЯ.or(PART_BASE, PART_LOWER_Z, PART_MID_Z, PART_UPPER_Z);
      containerName = new йа("container.repair");
   }

   @Override
   protected void onStartFalling(ЗК var1) {
      var1.setHurtEntities(true);
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(FACING);
   }

   @Override
   public int getDustColor(йщ var1, O0 var2, цМ var3) {
      return var1.getMaterialColor(var2, var3).colorValue;
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var4.openContainer(var1.getContainer(var2, var3));
         var4.addStat(Oс.INTERACT_WITH_ANVIL);
         return _8.CONSUME;
      }
   }

   public э衣(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)((йщ)this.stateContainer.getBaseState()).with(FACING, 弟l.NORTH));
   }

   public static йщ damage(йщ var0) {
      if (var0.isIn(Рщ.ANVIL)) {
         return (йщ)Рщ.CHIPPED_ANVIL.getDefaultState().with(FACING, (弟l)var0.get(FACING));
      } else {
         return var0.isIn(Рщ.CHIPPED_ANVIL) ? (йщ)Рщ.DAMAGED_ANVIL.getDefaultState().with(FACING, (弟l)var0.get(FACING)) : null;
      }
   }

   @Override
   public boolean allowsMovement(йщ var1, O0 var2, цМ var3, Бо var4) {
      return false;
   }

   @Override
   public void onBroken(Вг var1, цМ var2, ЗК var3) {
      if (!var3.isSilent()) {
         var1.playEvent(1029, var2, 0);
      }
   }

   @Override
   public йщ rotate(йщ var1, Х9 var2) {
      return (йщ)var1.with(FACING, var2.rotate((弟l)var1.get(FACING)));
   }

   @Override
   public Л4 getContainer(йщ var1, Вг var2, цМ var3) {
      return new Лш((var2x, var3x, var4) -> new ША(var2x, var3x, бС.of(var2, var3)), containerName);
   }

   @Override
   public 9Ы getShape(йщ var1, O0 var2, цМ var3, 弟н var4) {
      弟l var5 = (弟l)var1.get(FACING);
      return var5.getAxis() == 弟l$ы.X ? X_AXIS_AABB : Z_AXIS_AABB;
   }

   @Override
   public void onEndFalling(Вг var1, цМ var2, йщ var3, йщ var4, ЗК var5) {
      if (!var5.isSilent()) {
         var1.playEvent(1031, var2, 0);
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(FACING, var1.getPlacementHorizontalFacing().rotateY());
   }
}
