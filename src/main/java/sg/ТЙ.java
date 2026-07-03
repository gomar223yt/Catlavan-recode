package sg;

import catlavan.util.Timer;
import java.lang.constant.Constable;

public abstract class ТЙ implements Constable, Comparable {
   ъЬ direction;
   Timer timerUtil = new Timer();
   int duration;
   double endPoint;

   public void _/* $VF was: 8*/(ъЬ var1) {
      if (this.direction != var1) {
         this.direction = var1;
         this.timerUtil.setLastMs(System.currentTimeMillis() - ((long)this.duration - Math.min((long)this.duration, this.timerUtil.getElapsed())));
      }
   }

   public boolean _/* $VF was: 8*/(ъЬ var1) {
      return this.84() && this.direction.equals(var1);
   }

   protected abstract double _/* $VF was: 8*/(double var1);

   public boolean _4/* $VF was: 84*/() {
      return this.timerUtil.hasElapsed((long)this.duration);
   }

   public void Ю(double var1) {
      this.endPoint = var1;
   }

   public ТЙ(int var1, double var2) {
      this.duration = var1;
      this.endPoint = var2;
      this.direction = ъЬ.FORWARDS;
   }

   public void КЗ() {
      this.8(this.direction.ж());
   }

   public double l() {
      if (this.direction == ъЬ.FORWARDS) {
         return this.84() ? this.endPoint : this.8((double)this.timerUtil.getElapsed()) * this.endPoint;
      } else if (this.84()) {
         return 0.0;
      } else if (this.8и()) {
         double var1 = (double)Math.min((long)this.duration, Math.max(0L, (long)this.duration - this.timerUtil.getElapsed()));
         return this.8(var1) * this.endPoint;
      } else {
         return (1.0 - this.8((double)this.timerUtil.getElapsed())) * this.endPoint;
      }
   }

   public void КЮ() {
      this.timerUtil.reset();
   }

   public ъЬ _/* $VF was: 8*/() {
      return this.direction;
   }

   public ТЙ(int var1, double var2, ъЬ var4) {
      this.duration = var1;
      this.endPoint = var2;
      this.direction = var4;
   }

   protected boolean _и/* $VF was: 8и*/() {
      return false;
   }

   public double ж() {
      return 1.0 - (double)this.timerUtil.getElapsed() / (double)this.duration * this.endPoint;
   }

   public double _/* $VF was: 0*/() {
      return this.endPoint;
   }

   public void ун(int var1) {
      this.duration = var1;
   }
}
