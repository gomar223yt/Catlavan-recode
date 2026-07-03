package sg;

public class ры extends жг implements Ащ, Чй {
   мЕ thrownStack = new мЕ(оТ.TRIDENT);
   boolean dealtDamage;
   Вг world;
   lЦ dataManager;
   чщ LOYALTY_LEVEL;
   чщ field_226571_aq_;
   int timeInGround;
   сИ pickupStatus;
   double lastTickPosY;
   int returningTicks;

   @Override
   protected void onEntityHit(пк var1) {
      ЪЮ var2 = var1.getEntity();
      float var3 = 8.0F;
      if (var2 instanceof ск) {
         ск var4 = (ск)var2;
         var3 += ЯО.getModifierForCreature(this.thrownStack, var4.getCreatureAttribute());
      }

      ЪЮ var10 = this.func_234616_v_();
      ЪЭ var5 = ЪЭ.causeTridentDamage(this, (ЪЮ)(var10 == null ? this : var10));
      this.dealtDamage = true;
      бВ var6 = фы.ITEM_TRIDENT_HIT;
      if (var2.attackEntityFrom(var5, var3)) {
         if (var2.getType() == 1Х.ENDERMAN) {
            return;
         }

         if (var2 instanceof ск) {
            ск var7 = (ск)var2;
            if (var10 instanceof ск) {
               ЯО.applyThornEnchantments(var7, var10);
               ЯО.applyArthropodEnchantments((ск)var10, var7);
            }

            this.arrowHit(var7);
         }
      }

      this.setMotion(this.getMotion().mul(-0.01, -0.1, -0.01));
      float var11 = 1.0F;
      if (this.world instanceof Oм && this.world.isThundering() && ЯО.hasChanneling(this.thrownStack)) {
         цМ var8 = var2.getPosition();
         if (this.world.canSeeSky(var8)) {
            АР var9 = (АР)1Х.LIGHTNING_BOLT.create(this.world);
            var9.moveForced(Ды.copyCenteredHorizontally(var8));
            var9.setCaster(var10 instanceof ГЕ ? (ГЕ)var10 : null);
            this.world.addEntity(var9);
            var6 = фы.ITEM_TRIDENT_THUNDER;
            var11 = 5.0F;
         }
      }

      this.playSound(var6, var11, 1.0F);
   }

   public ры(Вг var1, double var2, double var4, double var6) {
      super(1Х.TRIDENT, var2, var4, var6, var1);
   }

   @Override
   public void readAdditional(ЛЛ var1) {
      super.readAdditional(var1);
      if (var1.contains("Trident", 10)) {
         this.thrownStack = мЕ.read(var1.getCompound("Trident"));
      }

      this.dealtDamage = var1.getBoolean("DealtDamage");
      this.dataManager.set(LOYALTY_LEVEL, (byte)ЯО.getLoyaltyModifier(this.thrownStack));
   }

   @Override
   protected мЕ getArrowStack() {
      return this.thrownStack.copy();
   }

   @Override
   protected void registerData() {
      super.registerData();
      this.dataManager.register(LOYALTY_LEVEL, (byte)0);
      this.dataManager.register(field_226571_aq_, false);
   }

   @Override
   protected бВ getHitEntitySound() {
      return фы.ITEM_TRIDENT_HIT_GROUND;
   }

   @Override
   public boolean isInRangeToRender3d(double var1, double var3, double var5) {
      return true;
   }

   @Override
   protected float getWaterDrag() {
      return 0.99F;
   }

   @Override
   public void tick() {
      if (this.timeInGround > 4) {
         this.dealtDamage = true;
      }

      ЪЮ var1 = this.func_234616_v_();
      if ((this.dealtDamage || this.getNoClip()) && var1 != null) {
         byte var2 = (Byte)this.dataManager.get(LOYALTY_LEVEL);
         if (var2 > 0 && !this.shouldReturnToThrower()) {
            if (!this.world.isRemote && this.pickupStatus == сИ.ALLOWED) {
               this.entityDropItem(this.getArrowStack(), 0.1F);
            }

            this.remove();
         } else if (var2 > 0) {
            this.setNoClip(true);
            Ды var3 = new Ды(var1.getPosX() - this.getPosX(), var1.getPosYEye() - this.getPosY(), var1.getPosZ() - this.getPosZ());
            this.setRawPosition(this.getPosX(), this.getPosY() + var3.y * 0.015 * (double)var2, this.getPosZ());
            if (this.world.isRemote) {
               this.lastTickPosY = this.getPosY();
            }

            double var4 = 0.05 * (double)var2;
            this.setMotion(this.getMotion().scale(0.95).add(var3.normalize().scale(var4)));
            if (this.returningTicks == 0) {
               this.playSound(фы.ITEM_TRIDENT_RETURN, 10.0F, 1.0F);
            }

            this.returningTicks++;
         }
      }

      super.tick();
   }

   public static void ИА() {
      LOYALTY_LEVEL = lЦ.createKey(ры.class, КМ.BYTE);
      field_226571_aq_ = lЦ.createKey(ры.class, КМ.BOOLEAN);
   }

   public boolean func_226572_w_() {
      return (Boolean)this.dataManager.get(field_226571_aq_);
   }

   public ры(Вг var1, ск var2, мЕ var3) {
      super(1Х.TRIDENT, var2, var1);
      this.thrownStack = var3.copy();
      this.dataManager.set(LOYALTY_LEVEL, (byte)ЯО.getLoyaltyModifier(var3));
      this.dataManager.set(field_226571_aq_, var3.hasEffect());
   }

   public ры(1Х var1, Вг var2) {
      super(var1, var2);
   }

   @Override
   public void onCollideWithPlayer(М3 var1) {
      ЪЮ var2 = this.func_234616_v_();
      if (var2 == null || var2.getUniqueID() == var1.getUniqueID()) {
         super.onCollideWithPlayer(var1);
      }
   }

   private boolean shouldReturnToThrower() {
      ЪЮ var1 = this.func_234616_v_();
      return var1 != null && var1.isAlive() ? !(var1 instanceof ГЕ) || !var1.isSpectator() : false;
   }

   @Override
   protected пк rayTraceEntities(Ды var1, Ды var2) {
      return this.dealtDamage ? null : super.rayTraceEntities(var1, var2);
   }

   @Override
   public void func_225516_i_() {
      byte var1 = (Byte)this.dataManager.get(LOYALTY_LEVEL);
      if (this.pickupStatus != сИ.ALLOWED || var1 <= 0) {
         super.func_225516_i_();
      }
   }

   @Override
   public void writeAdditional(ЛЛ var1) {
      super.writeAdditional(var1);
      var1.put("Trident", this.thrownStack.write(new ЛЛ()));
      var1.putBoolean("DealtDamage", this.dealtDamage);
   }
}
