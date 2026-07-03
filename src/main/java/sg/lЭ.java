package sg;

import com.google.common.collect.Maps;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.function.Supplier;

public class lЭ implements Supplier {
   Map attributeModifierMap = Maps.newHashMap();
   String name;
   АК type;
   int liquidColor;

   public boolean isInstant() {
      return false;
   }

   public void removeAttributesModifiersFromEntity(ск var1, 诶6 var2, int var3) {
      for (Entry var5 : this.attributeModifierMap.entrySet()) {
         лр var6 = var2.createInstanceIfAbsent((Фч)var5.getKey());
         if (var6 != null) {
            var6.removeModifier((ЭШ)var5.getValue());
         }
      }
   }

   public void affectEntity(ЪЮ var1, ЪЮ var2, ск var3, int var4, double var5) {
      if ((this != кЕ.INSTANT_HEALTH || var3.isEntityUndead()) && (this != кЕ.INSTANT_DAMAGE || !var3.isEntityUndead())) {
         if (this == кЕ.INSTANT_DAMAGE && !var3.isEntityUndead() || this == кЕ.INSTANT_HEALTH && var3.isEntityUndead()) {
            int var8 = (int)(var5 * (double)(6 << var4) + 0.5);
            if (var1 == null) {
               var3.attackEntityFrom(ЪЭ.MAGIC, (float)var8);
            } else {
               var3.attackEntityFrom(ЪЭ.causeIndirectMagicDamage(var1, var2), (float)var8);
            }
         } else {
            this.performEffect(var3, var4);
         }
      } else {
         int var7 = (int)(var5 * (double)(4 << var4) + 0.5);
         var3.heal((float)var7);
      }
   }

   protected String getOrCreateDescriptionId() {
      if (this.name == null) {
         this.name = 诶У.makeTranslationKey("effect", 2У.EFFECTS.getKey(this));
      }

      return this.name;
   }

   public boolean isReady(int var1, int var2) {
      if (this == кЕ.REGENERATION) {
         int var5 = 50 >> var2;
         return var5 > 0 ? var1 % var5 == 0 : true;
      } else if (this == кЕ.POISON) {
         int var4 = 25 >> var2;
         return var4 > 0 ? var1 % var4 == 0 : true;
      } else if (this == кЕ.WITHER) {
         int var3 = 40 >> var2;
         return var3 > 0 ? var1 % var3 == 0 : true;
      } else {
         return this == кЕ.HUNGER;
      }
   }

   public void performEffect(ск var1, int var2) {
      if (this == кЕ.REGENERATION) {
         if (var1.getHealth() < var1.getMaxHealth()) {
            var1.heal(1.0F);
         }
      } else if (this == кЕ.POISON) {
         if (var1.getHealth() > 1.0F) {
            var1.attackEntityFrom(ЪЭ.MAGIC, 1.0F);
         }
      } else if (this == кЕ.WITHER) {
         var1.attackEntityFrom(ЪЭ.WITHER, 1.0F);
      } else if (this == кЕ.HUNGER && var1 instanceof М3) {
         ((М3)var1).addExhaustion(0.005F * (float)(var2 + 1));
      } else if (this == кЕ.SATURATION && var1 instanceof М3) {
         if (!var1.world.isRemote) {
            ((М3)var1).getFoodStats().addStats(var2 + 1, 1.0F);
         }
      } else if ((this != кЕ.INSTANT_HEALTH || var1.isEntityUndead()) && (this != кЕ.INSTANT_DAMAGE || !var1.isEntityUndead())) {
         if (this == кЕ.INSTANT_DAMAGE && !var1.isEntityUndead() || this == кЕ.INSTANT_HEALTH && var1.isEntityUndead()) {
            var1.attackEntityFrom(ЪЭ.MAGIC, (float)(6 << var2));
         }
      } else {
         var1.heal((float)Math.max(4 << var2, 0));
      }
   }

   public АК getEffectType() {
      return this.type;
   }

   public Map getAttributeModifierMap() {
      return this.attributeModifierMap;
   }

   protected lЭ(АК var1, int var2) {
      this.type = var1;
      this.liquidColor = var2;
   }

   public static int getId(lЭ var0) {
      return 2У.EFFECTS.getId(var0);
   }

   public double getAttributeModifierAmount(int var1, ЭШ var2) {
      return var2.getAmount() * (double)(var1 + 1);
   }

   public static lЭ get(int var0) {
      return (lЭ)2У.EFFECTS.getByValue(var0);
   }

   public boolean isBeneficial() {
      return this.type == АК.BENEFICIAL;
   }

   public void applyAttributesModifiersToEntity(ск var1, 诶6 var2, int var3) {
      for (Entry var5 : this.attributeModifierMap.entrySet()) {
         лр var6 = var2.createInstanceIfAbsent((Фч)var5.getKey());
         if (var6 != null) {
            ЭШ var7 = (ЭШ)var5.getValue();
            var6.removeModifier(var7);
            var6.applyPersistentModifier(new ЭШ(var7.getID(), this.getName() + " " + var3, this.getAttributeModifierAmount(var3, var7), var7.getOperation()));
         }
      }
   }

   public lЭ addAttributesModifier(Фч var1, String var2, double var3, ЭШ$西 var5) {
      ЭШ var6 = new ЭШ(UUID.fromString(var2), this::getName, var3, var5);
      this.attributeModifierMap.put(var1, var6);
      return this;
   }

   public int getLiquidColor() {
      return this.liquidColor;
   }

   public String getName() {
      return this.getOrCreateDescriptionId();
   }

   public щЖ getDisplayName() {
      return new йа(this.getName());
   }
}
