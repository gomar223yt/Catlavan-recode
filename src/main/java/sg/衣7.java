package sg;

public abstract class 衣7 extends Е9 {
   Вг world;
   ПТ activeSpell = ПТ.NONE;
   lЦ dataManager;
   чщ SPELL;
   int spellTicks;
   float renderYawOffset;
   int ticksExisted;
   诶М navigator;

   protected ПТ getSpellType() {
      return !this.world.isRemote ? this.activeSpell : ПТ.getFromId((Byte)this.dataManager.get(SPELL));
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
      if (this.spellTicks > 0) {
         this.spellTicks--;
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.world.isRemote && this.isSpellcasting()) {
         ПТ var1 = this.getSpellType();
         double var2 = var1.particleSpeed[0];
         double var4 = var1.particleSpeed[1];
         double var6 = var1.particleSpeed[2];
         float var8 = this.renderYawOffset * (float) (Math.PI / 180.0) + УХ.cos((float)this.ticksExisted * 0.6662F) * 0.25F;
         float var9 = УХ.cos(var8);
         float var10 = УХ.sin(var8);
         this.world
            .addParticle(ъН.ENTITY_EFFECT, this.getPosX() + (double)var9 * 0.6, this.getPosY() + 1.8, this.getPosZ() + (double)var10 * 0.6, var2, var4, var6);
         this.world
            .addParticle(ъН.ENTITY_EFFECT, this.getPosX() - (double)var9 * 0.6, this.getPosY() + 1.8, this.getPosZ() - (double)var10 * 0.6, var2, var4, var6);
      }
   }

   public void setSpellType(ПТ var1) {
      this.activeSpell = var1;
      this.dataManager.set(SPELL, (byte)var1.id);
   }

   public static void ВЙ() {
      SPELL = lЦ.createKey(衣7.class, КМ.BYTE);
   }

   public boolean isSpellcasting() {
      return this.world.isRemote ? (Byte)this.dataManager.get(SPELL) > 0 : this.spellTicks > 0;
   }

   protected 衣7(1Х var1, Вг var2) {
      super(var1, var2);
   }

   protected abstract бВ getSpellSound();

   @Override
   public Ч衣 getArmPose() {
      if (this.isSpellcasting()) {
         return Ч衣.SPELLCASTING;
      } else {
         return this.getCelebrating() ? Ч衣.CELEBRATING : Ч衣.CROSSED;
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.putInt("SpellTicks", this.spellTicks);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.spellTicks = var1.getInt("SpellTicks");
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(SPELL, (byte)0);
   }

   protected int getSpellTicks() {
      return this.spellTicks;
   }
}
