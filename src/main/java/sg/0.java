package sg;

import catlavan.event.EventBus;

public class 0 extends Лм implements Ж弟 {
   public _/* $VF was: 0*/(щя$ф var1) {
      super(var1);
   }

   @Override
   public void onEntityCollision(йщ var1, Вг var2, цМ var3, ЪЮ var4) {
      EventBus.post(new ь());
      var4.setMotionMultiplier(var1, new Ды(0.25, 0.05F, 0.25));
   }
}
