package sg;

public class 7Ш {
   0Ф mob;
   boolean isJumping;

   public void tick() {
      this.mob.setJumping(this.isJumping);
      this.isJumping = false;
   }

   public _Ш/* $VF was: 7Ш*/(0Ф var1) {
      this.mob = var1;
   }

   public void setJumping() {
      this.isJumping = true;
   }
}
