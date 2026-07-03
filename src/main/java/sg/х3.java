package sg;

public class х3 extends Лм implements Ж弟 {
   static ЦА INSTRUMENT;
   static ъо POWERED;
   static тФ NOTE;
   4ч stateContainer;

   @Override
   protected void fillStateContainer(4ч$ф var1) {
      var1.add(INSTRUMENT, POWERED, NOTE);
   }

   @Override
   public void onBlockClicked(йщ var1, Вг var2, цМ var3, М3 var4) {
      if (!var2.isRemote) {
         this.triggerNote(var2, var3);
         var4.addStat(Oс.PLAY_NOTEBLOCK);
      }
   }

   @Override
   public йщ getStateForPlacement(Рм var1) {
      return (йщ)this.getDefaultState().with(INSTRUMENT, 3с.byState(var1.getWorld().getBlockState(var1.getPos().down())));
   }

   private void triggerNote(Вг var1, цМ var2) {
      if (var1.getBlockState(var2.up()).isAir()) {
         var1.addBlockEvent(var2, this, 0, 0);
      }
   }

   @Override
   public йщ updatePostPlacement(йщ var1, 弟l var2, йщ var3, 西Б var4, цМ var5, цМ var6) {
      return var2 == 弟l.DOWN ? (йщ)var1.with(INSTRUMENT, 3с.byState(var3)) : super.updatePostPlacement(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public void neighborChanged(йщ var1, Вг var2, цМ var3, Лм var4, цМ var5, boolean var6) {
      boolean var7 = var2.isBlockPowered(var3);
      if (var7 != (Boolean)var1.get(POWERED)) {
         if (var7) {
            this.triggerNote(var2, var3);
         }

         var2.setBlockState(var3, (йщ)var1.with(POWERED, Boolean.valueOf(var7)), 3);
      }
   }

   @Override
   public boolean eventReceived(йщ var1, Вг var2, цМ var3, int var4, int var5) {
      int var6 = (Integer)var1.get(NOTE);
      float var7 = (float)Math.pow(2.0, (double)(var6 - 12) / 12.0);
      var2.playSound((М3)null, var3, ((3с)var1.get(INSTRUMENT)).getSound(), А衣.RECORDS, 3.0F, var7);
      var2.addParticle(ъН.NOTE, (double)var3.getX() + 0.5, (double)var3.getY() + 1.2, (double)var3.getZ() + 0.5, (double)var6 / 24.0, 0.0, 0.0);
      return true;
   }

   public х3(щя$ф var1) {
      super(var1);
      this.setDefaultState(
         (йщ)((йщ)((йщ)((йщ)this.stateContainer.getBaseState()).with(INSTRUMENT, 3с.HARP)).with(NOTE, Integer.valueOf(0)))
            .with(POWERED, Boolean.valueOf(false))
      );
   }

   @Override
   public _8 onBlockActivated(йщ var1, Вг var2, цМ var3, М3 var4, ф var5, 8衣 var6) {
      if (var2.isRemote) {
         return _8.SUCCESS;
      } else {
         var1 = (йщ)var1.func_235896_a_(NOTE);
         var2.setBlockState(var3, var1, 3);
         this.triggerNote(var2, var3);
         var4.addStat(Oс.TUNE_NOTEBLOCK);
         return _8.CONSUME;
      }
   }

   public static void Щб() {
      INSTRUMENT = Бм.NOTE_BLOCK_INSTRUMENT;
      POWERED = Бм.POWERED;
      NOTE = Бм.NOTE_0_24;
   }
}
