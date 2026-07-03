package sg;

public abstract class фй extends ЗO {
   int field_242334_c = 0;
   Вг world;
   lЦ dataManager;
   чщ field_242333_b;
   ЭО brain;

   @Override
   public void playAmbientSound() {
      if (必т.func_234520_i_(this)) {
         super.playAmbientSound();
      }
   }

   @Override
   public double getYOffset() {
      return this.isChild() ? -0.05 : -0.45;
   }

   @Override
   protected void updateAITasks() {
      super.updateAITasks();
      if (this.func_242336_eL()) {
         this.field_242334_c++;
      } else {
         this.field_242334_c = 0;
      }

      if (this.field_242334_c > 300) {
         this.func_241848_eP();
         this.func_234416_a_((Oм)this.world);
      }
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(field_242333_b, false);
   }

   private void func_242339_eS() {
      if (к衣.isGroundNavigator(this)) {
         ((хЮ)this.getNavigator()).setBreakDoors(true);
      }
   }

   @Override
   public ск getAttackTarget() {
      return (ск)this.brain.getMemory(кы.ATTACK_TARGET).orElse((ск)null);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      this.func_242340_t(var1.getBoolean("IsImmuneToZombification"));
      this.field_242334_c = var1.getInt("TimeInOverworld");
   }

   @Override
   protected void sendDebugPackets() {
      super.sendDebugPackets();
      Э9.sendLivingEntity(this);
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      if (this.func_242335_eK()) {
         var1.putBoolean("IsImmuneToZombification", true);
      }

      var1.putInt("TimeInOverworld", this.field_242334_c);
   }

   public фй(1Х var1, Вг var2) {
      super(var1, var2);
      this.setCanPickUpLoot(true);
      this.func_242339_eS();
      this.setPathPriority(lМ.DANGER_FIRE, 16.0F);
      this.setPathPriority(lМ.DAMAGE_FIRE, -1.0F);
   }

   public void func_242340_t(boolean var1) {
      this.getDataManager().set(field_242333_b, var1);
   }

   public static void Вн() {
      field_242333_b = lЦ.createKey(фй.class, КМ.BOOLEAN);
   }

   protected abstract void func_241848_eP();

   public boolean func_242336_eL() {
      return !this.world.getDimensionType().isPiglinSafe() && !this.func_242335_eK() && !this.isAIDisabled();
   }

   protected abstract boolean func_234422_eK_();

   public abstract 0н func_234424_eM_();

   public boolean func_242337_eM() {
      return !this.isChild();
   }

   protected boolean func_242335_eK() {
      return (Boolean)this.getDataManager().get(field_242333_b);
   }

   protected boolean func_242338_eO() {
      return this.getHeldItemMainhand().getItem() instanceof юЦ;
   }

   protected void func_234416_a_(Oм var1) {
      Т2 var2 = (Т2)this.func_233656_b_(1Х.ZOMBIFIED_PIGLIN, true);
      if (var2 != null) {
         var2.addPotionEffect(new хЛ(кЕ.NAUSEA, 200, 0));
      }
   }
}
