package sg;

public abstract class дТ implements мЦ {
   l4 this$0;

   protected дТ(l4 var1) {
      this.this$0 = var1;
      super();
   }

   @Override
   public int getEffectiveWeight(float var1) {
      return Math.max(УХ.floor((float)this.this$0.weight + (float)this.this$0.quality * var1), 0);
   }
}
