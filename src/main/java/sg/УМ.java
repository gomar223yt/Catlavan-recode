package sg;

import java.util.Optional;
import java.util.Random;

public class УМ extends ЪЮ implements Ащ, Чй {
   Вг world;
   boolean removed;
   чщ BEAM_TARGET;
   чщ SHOW_BOTTOM;
   boolean preventEntitySpawning = true;
   Random rand;
   int innerRotation;

   @Override
   public boolean canBeCollidedWith() {
      return true;
   }

   @Override
   protected void readAdditional(ЛЛ var1) {
      if (var1.contains("BeamTarget", 10)) {
         this.setBeamTarget(ЦР.readBlockPos(var1.getCompound("BeamTarget")));
      }

      if (var1.contains("ShowBottom", 1)) {
         this.setShowBottom(var1.getBoolean("ShowBottom"));
      }
   }

   private void onCrystalDestroyed(ЪЭ var1) {
      if (this.world instanceof Oм) {
         衣Н var2 = ((Oм)this.world).func_241110_C_();
         if (var2 != null) {
            var2.onCrystalDestroyed(this, var1);
         }
      }
   }

   @Override
   protected boolean canTriggerWalking() {
      return false;
   }

   @Override
   protected void writeAdditional(ЛЛ var1) {
      if (this.getBeamTarget() != null) {
         var1.put("BeamTarget", ЦР.writeBlockPos(this.getBeamTarget()));
      }

      var1.putBoolean("ShowBottom", this.shouldShowBottom());
   }

   @Override
   public void onKillCommand() {
      this.onCrystalDestroyed(ЪЭ.GENERIC);
      super.onKillCommand();
   }

   public УМ(Вг var1, double var2, double var4, double var6) {
      this(1Х.END_CRYSTAL, var1);
      this.setPosition(var2, var4, var6);
   }

   @Override
   public boolean attackEntityFrom(ЪЭ var1, float var2) {
      if (this.isInvulnerableTo(var1)) {
         return false;
      } else if (var1.getTrueSource() instanceof БЬ) {
         return false;
      } else {
         if (!this.removed && !this.world.isRemote) {
            this.remove();
            if (!var1.isExplosion()) {
               this.world.createExplosion((ЪЮ)null, this.getPosX(), this.getPosY(), this.getPosZ(), 6.0F, х.DESTROY);
            }

            this.onCrystalDestroyed(var1);
         }

         return true;
      }
   }

   public void setBeamTarget(цМ var1) {
      this.getDataManager().set(BEAM_TARGET, Optional.ofNullable(var1));
   }

   @Override
   public Вя createSpawnPacket() {
      return new хЩ(this);
   }

   @Override
   protected void registerData() {
      this.getDataManager().register(BEAM_TARGET, Optional.empty());
      this.getDataManager().register(SHOW_BOTTOM, true);
   }

   @Override
   public boolean isInRangeToRenderDist(double var1) {
      return super.isInRangeToRenderDist(var1) || this.getBeamTarget() != null;
   }

   public static void Ив() {
      BEAM_TARGET = lЦ.createKey(УМ.class, КМ.OPTIONAL_BLOCK_POS);
      SHOW_BOTTOM = lЦ.createKey(УМ.class, КМ.BOOLEAN);
   }

   public цМ getBeamTarget() {
      return (цМ)((Optional)this.getDataManager().get(BEAM_TARGET)).orElse((цМ)null);
   }

   public УМ(1Х var1, Вг var2) {
      super(var1, var2);
      this.innerRotation = this.rand.nextInt(100000);
   }

   public boolean shouldShowBottom() {
      return (Boolean)this.getDataManager().get(SHOW_BOTTOM);
   }

   @Override
   public void tick() {
      this.innerRotation++;
      if (this.world instanceof Oм) {
         цМ var1 = this.getPosition();
         if (((Oм)this.world).func_241110_C_() != null && this.world.getBlockState(var1).isAir()) {
            this.world.setBlockState(var1, ТК.getFireForPlacement(this.world, var1));
         }
      }
   }

   public void setShowBottom(boolean var1) {
      this.getDataManager().set(SHOW_BOTTOM, var1);
   }
}
