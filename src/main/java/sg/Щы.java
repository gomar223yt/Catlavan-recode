package sg;

import java.util.Random;
import java.util.Set;
import java.util.function.Supplier;

public abstract class Щы implements Supplier {
   int interval;
   static Random RANDOM;
   long counter;
   static бе FRIENDLY_FIRE_WITH_VISIBILITY_CHECK;
   бе FRIENDLY_FIRE_WITHOUT_VISIBILITY_CHECK;

   public Щы(int var1) {
      this.interval = var1;
      this.counter = (long)RANDOM.nextInt(var1);
   }

   public static void _ж/* $VF was: 1ж*/() {
      RANDOM = new Random();
      FRIENDLY_FIRE_WITH_VISIBILITY_CHECK = new бе().setDistance(16.0).allowFriendlyFire().setSkipAttackChecks();
      FRIENDLY_FIRE_WITHOUT_VISIBILITY_CHECK = new бе().setDistance(16.0).allowFriendlyFire().setSkipAttackChecks().setUseInvisibilityCheck();
   }

   public Щы() {
      this(20);
   }

   protected abstract void update(Oм var1, ск var2);

   public abstract Set getUsedMemories();

   public final void tick(Oм var1, ск var2) {
      if (--this.counter <= 0L) {
         this.counter = (long)this.interval;
         this.update(var1, var2);
      }
   }

   protected static boolean canAttackTarget(ск var0, ск var1) {
      return var0.getBrain().hasMemory(кы.ATTACK_TARGET, var1)
         ? FRIENDLY_FIRE_WITHOUT_VISIBILITY_CHECK.canTarget(var0, var1)
         : FRIENDLY_FIRE_WITH_VISIBILITY_CHECK.canTarget(var0, var1);
   }
}
