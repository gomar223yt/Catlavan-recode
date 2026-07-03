package sg;

public class ИI extends Лм implements Ж弟 {
   static ъо UNSTABLE;

   public static void explode(Вг var0, цМ var1) {
      explode(var0, var1, (ск)null);
   }

   @Override
   public void onExplosionDestroy(Вг var1, цМ var2, 6ю var3) {
      if (!var1.isRemote) {
         рэ var4 = new рэ(var1, (double)var2.getX() + 0.5, (double)var2.getY(), (double)var2.getZ() + 0.5, var3.getExplosivePlacedBy());
         var4.setFuse((short)(var1.rand.nextInt(var4.getFuse() / 4) + var4.getFuse() / 8));
         var1.addEntity(var4);
      }
   }

   private static void explode(Вг var0, цМ var1, ск var2) {
      if (!var0.isRemote) {
         рэ var3 = new рэ(var0, (double)var1.getX() + 0.5, (double)var1.getY(), (double)var1.getZ() + 0.5, var2);
         var0.addEntity(var3);
         var0.playSound((М3)null, var3.getPosX(), var3.getPosY(), var3.getPosZ(), фы.ENTITY_TNT_PRIMED, А衣.BLOCKS, 1.0F, 1.0F);
      }
   }

   @Override
   public void onBlockHarvested(Вг var1, цМ var2, йщ var3, М3 var4) {
      if (!var1.isRemote() && !var4.isCreative() && (Boolean)var3.get(UNSTABLE)) {
         explode(var1, var2);
      }

      super.onBlockHarvested(var1, var2, var3, var4);
   }

   @Override
   public void onBlockAdded(йщ var1, Вг var2, цМ var3, йщ var4, boolean var5) {
      if (!var4.isIn(var1.getBlock()) && var2.isBlockPowered(var3)) {
         explode(var2, var3);
         var2.removeBlock(var3, false);
      }
   }

   public ИI(щя$ф var1) {
      super(var1);
      this.setDefaultState((йщ)this.getDefaultState().with(UNSTABLE, Boolean.valueOf(false)));
   }

   @Override
   public void onProjectileCollision(Вг var1, йщ var2, 8衣 var3, Щ7 var4) {
      if (!var1.isRemote) {
         ЪЮ var5 = var4.func_234616_v_();
         if (var4.isBurning()) {
            цМ var6 = var3.getPos();
            explode(var1, var6, var5 instanceof ск ? (ск)var5 : null);
            var1.removeBlock(var6, false);
         }
      }
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      мЕ var7 = var4.getHeldItem(var5);
      ф9 var8 = var7.getItem();
      if (var8 != оТ.FLINT_AND_STEEL && var8 != оТ.FIRE_CHARGE) {
         return super.onBlockActivated(var1, var2, var3, var4, var5, var6);
      } else {
         explode(var2, var3, var4);
         var2.setBlockState(var3, Рщ.AIR.getDefaultState(), 11);
         if (!var4.isCreative()) {
            if (var8 == оТ.FLINT_AND_STEEL) {
               var7.damageItem(1, var4, var1x -> var1x.sendBreakAnimation(var5));
            } else {
               var7.shrink(1);
            }
         }

         return _8.func_233537_a_(var2.isRemote);
      }
   }

   @Override
   public boolean canDropFromExplosion(6ю var1) {
      return false;
   }

   public static void П4() {
      UNSTABLE = Бм.UNSTABLE;
   }

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(UNSTABLE);
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      if (var2.isBlockPowered(var3)) {
         explode(var2, var3);
         var2.removeBlock(var3, false);
      }
   }
}
