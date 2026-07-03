package sg;

import com.google.common.collect.ComparisonChain;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class хЛ implements Comparable {
   lЭ potion;
   int duration;
   int amplifier;
   Logger LOGGER;
   хЛ hiddenEffects;
   boolean isSplashPotion;
   boolean ambient;
   boolean showParticles;
   boolean showIcon;
   boolean isPotionDurationMax;

   private static хЛ readInternal(lЭ var0, ЛЛ var1) {
      byte var2 = var1.getByte("Amplifier");
      int var3 = var1.getInt("Duration");
      boolean var4 = var1.getBoolean("Ambient");
      boolean var5 = true;
      if (var1.contains("ShowParticles", 1)) {
         var5 = var1.getBoolean("ShowParticles");
      }

      boolean var6 = var5;
      if (var1.contains("ShowIcon", 1)) {
         var6 = var1.getBoolean("ShowIcon");
      }

      хЛ var7 = null;
      if (var1.contains("HiddenEffect", 10)) {
         var7 = readInternal(var0, var1.getCompound("HiddenEffect"));
      }

      return new хЛ(var0, var3, var2 < 0 ? 0 : var2, var4, var5, var6, var7);
   }

   public ЛЛ write(ЛЛ var1) {
      var1.putByte("Id", (byte)lЭ.getId(this.getPotion()));
      this.writeInternal(var1);
      return var1;
   }

   public хЛ(lЭ var1, int var2, int var3, boolean var4, boolean var5) {
      this(var1, var2, var3, var4, var5, var5);
   }

   public String getEffectName() {
      return this.potion.getName();
   }

   public хЛ(lЭ var1, int var2, int var3) {
      this(var1, var2, var3, false, true);
   }

   public void performEffect(ск var1) {
      if (this.duration > 0) {
         this.potion.performEffect(var1, this.amplifier);
      }
   }

   public static void ь衣() {
      LOGGER = LogManager.getLogger();
   }

   public boolean tick(ск var1, Runnable var2) {
      if (this.duration > 0) {
         if (this.potion.isReady(this.duration, this.amplifier)) {
            this.performEffect(var1);
         }

         this.deincrementDuration();
         if (this.duration == 0 && this.hiddenEffects != null) {
            this.func_230117_a_(this.hiddenEffects);
            this.hiddenEffects = this.hiddenEffects.hiddenEffects;
            var2.run();
         }
      }

      return this.duration > 0;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof хЛ)) {
         return false;
      } else {
         хЛ var2 = (хЛ)var1;
         return this.duration == var2.duration
            && this.amplifier == var2.amplifier
            && this.isSplashPotion == var2.isSplashPotion
            && this.ambient == var2.ambient
            && this.potion.equals(var2.potion);
      }
   }

   public хЛ(lЭ var1, int var2, int var3, boolean var4, boolean var5, boolean var6, хЛ var7) {
      this.potion = var1;
      this.duration = var2;
      this.amplifier = var3;
      this.ambient = var4;
      this.showParticles = var5;
      this.showIcon = var6;
      this.hiddenEffects = var7;
   }

   public int getAmplifier() {
      return this.amplifier;
   }

   void func_230117_a_(хЛ var1) {
      this.duration = var1.duration;
      this.amplifier = var1.amplifier;
      this.ambient = var1.ambient;
      this.showParticles = var1.showParticles;
      this.showIcon = var1.showIcon;
   }

   public boolean isAmbient() {
      return this.ambient;
   }

   private int deincrementDuration() {
      if (this.hiddenEffects != null) {
         this.hiddenEffects.deincrementDuration();
      }

      return --this.duration;
   }

   public lЭ getPotion() {
      return this.potion;
   }

   public boolean isShowIcon() {
      return this.showIcon;
   }

   public static хЛ read(ЛЛ var0) {
      byte var1 = var0.getByte("Id");
      lЭ var2 = lЭ.get(var1);
      return var2 == null ? null : readInternal(var2, var0);
   }

   public int compareTo(хЛ var1) {
      short var2 = 32147;
      return this.getDuration() > 32147 && var1.getDuration() > 32147 || this.isAmbient() && var1.isAmbient()
         ? ComparisonChain.start()
            .compare(this.isAmbient(), var1.isAmbient())
            .compare(this.getPotion().getLiquidColor(), var1.getPotion().getLiquidColor())
            .result()
         : ComparisonChain.start()
            .compare(this.isAmbient(), var1.isAmbient())
            .compare(this.getDuration(), var1.getDuration())
            .compare(this.getPotion().getLiquidColor(), var1.getPotion().getLiquidColor())
            .result();
   }

   public boolean combine(хЛ var1) {
      if (this.potion != var1.potion) {
         LOGGER.warn("This method should only be called for matching effects!");
      }

      boolean var2 = false;
      if (var1.amplifier > this.amplifier) {
         if (var1.duration < this.duration) {
            хЛ var3 = this.hiddenEffects;
            this.hiddenEffects = new хЛ(this);
            this.hiddenEffects.hiddenEffects = var3;
         }

         this.amplifier = var1.amplifier;
         this.duration = var1.duration;
         var2 = true;
      } else if (var1.duration > this.duration) {
         if (var1.amplifier == this.amplifier) {
            this.duration = var1.duration;
            var2 = true;
         } else if (this.hiddenEffects == null) {
            this.hiddenEffects = new хЛ(var1);
         } else {
            this.hiddenEffects.combine(var1);
         }
      }

      if (!var1.ambient && this.ambient || var2) {
         this.ambient = var1.ambient;
         var2 = true;
      }

      if (var1.showParticles != this.showParticles) {
         this.showParticles = var1.showParticles;
         var2 = true;
      }

      if (var1.showIcon != this.showIcon) {
         this.showIcon = var1.showIcon;
         var2 = true;
      }

      return var2;
   }

   public void setPotionDurationMax(boolean var1) {
      this.isPotionDurationMax = var1;
   }

   public хЛ(хЛ var1) {
      this.potion = var1.potion;
      this.func_230117_a_(var1);
   }

   @Override
   public String toString() {
      String var1;
      if (this.amplifier > 0) {
         var1 = this.getEffectName() + " x " + (this.amplifier + 1) + ", Duration: " + this.duration;
      } else {
         var1 = this.getEffectName() + ", Duration: " + this.duration;
      }

      if (this.isSplashPotion) {
         var1 = var1 + ", Splash: true";
      }

      if (!this.showParticles) {
         var1 = var1 + ", Particles: false";
      }

      if (!this.showIcon) {
         var1 = var1 + ", Show Icon: false";
      }

      return var1;
   }

   public boolean getIsPotionDurationMax() {
      return this.isPotionDurationMax;
   }

   public хЛ(lЭ var1, int var2) {
      this(var1, var2, 0);
   }

   public int getDuration() {
      return this.duration;
   }

   public хЛ(lЭ var1, int var2, int var3, boolean var4, boolean var5, boolean var6) {
      this(var1, var2, var3, var4, var5, var6, (хЛ)null);
   }

   @Override
   public int hashCode() {
      int var1 = this.potion.hashCode();
      var1 = 31 * var1 + this.duration;
      var1 = 31 * var1 + this.amplifier;
      var1 = 31 * var1 + (this.isSplashPotion ? 1 : 0);
      return 31 * var1 + (this.ambient ? 1 : 0);
   }

   public хЛ(lЭ var1) {
      this(var1, 0, 0);
   }

   private void writeInternal(ЛЛ var1) {
      var1.putByte("Amplifier", (byte)this.getAmplifier());
      var1.putInt("Duration", this.getDuration());
      var1.putBoolean("Ambient", this.isAmbient());
      var1.putBoolean("ShowParticles", this.doesShowParticles());
      var1.putBoolean("ShowIcon", this.isShowIcon());
      if (this.hiddenEffects != null) {
         ЛЛ var2 = new ЛЛ();
         this.hiddenEffects.write(var2);
         var1.put("HiddenEffect", var2);
      }
   }

   public boolean doesShowParticles() {
      return this.showParticles;
   }
}
