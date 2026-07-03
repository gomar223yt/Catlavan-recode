package sg;

public class ре implements 0_ {
   Иц player;
   boolean prevTickInColumn;
   boolean firstTick = true;

   @Override
   public void tick() {
      Вг var1 = this.player.world;
      йщ var2 = var1.getStatesInArea(this.player.getBoundingBox().grow(0.0, -0.4F, 0.0).shrink(0.001))
         .filter(var0 -> var0.isIn(Рщ.BUBBLE_COLUMN))
         .findFirst()
         .orElse((йщ)null);
      if (var2 != null) {
         if (!this.prevTickInColumn && !this.firstTick && var2.isIn(Рщ.BUBBLE_COLUMN) && !this.player.isSpectator()) {
            boolean var3 = (Boolean)var2.get(Гю.DRAG);
            if (var3) {
               this.player.playSound(фы.BLOCK_BUBBLE_COLUMN_WHIRLPOOL_INSIDE, 1.0F, 1.0F);
            } else {
               this.player.playSound(фы.BLOCK_BUBBLE_COLUMN_UPWARDS_INSIDE, 1.0F, 1.0F);
            }
         }

         this.prevTickInColumn = true;
      } else {
         this.prevTickInColumn = false;
      }

      this.firstTick = false;
   }

   public ре(Иц var1) {
      this.player = var1;
   }
}
