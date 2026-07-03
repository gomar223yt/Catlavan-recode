package sg;

public class мщ implements 0_ {
   int delay = 0;
   Иц player;
   а9 soundHandler;

   @Override
   public void tick() {
      this.delay--;
      if (this.delay <= 0 && this.player.canSwim()) {
         float var1 = this.player.world.rand.nextFloat();
         if (var1 < 1.0E-4F) {
            this.delay = 0;
            this.soundHandler.play(new Уп(this.player, фы.AMBIENT_UNDERWATER_LOOP_ADDITIONS_ULTRA_RARE));
         } else if (var1 < 0.001F) {
            this.delay = 0;
            this.soundHandler.play(new Уп(this.player, фы.AMBIENT_UNDERWATER_LOOP_ADDITIONS_RARE));
         } else if (var1 < 0.01F) {
            this.delay = 0;
            this.soundHandler.play(new Уп(this.player, фы.AMBIENT_UNDERWATER_LOOP_ADDITIONS));
         }
      }
   }

   public мщ(Иц var1, а9 var2) {
      this.player = var1;
      this.soundHandler = var2;
   }
}
