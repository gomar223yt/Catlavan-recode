package catlavan.render;

import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.module.render.PlayerEspModule;
import catlavan.util.NamedFloatSupplier;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import sg.ЯО;
import sg.мЕ;

final class ItemStackRenderState {
   мЕ currentStack;
   PlayerEspModule itemColors;
   мЕ cachedStack;
   boolean isDamageable;
   float durabilityPercent;
   int durabilityColor;
   NamedFloatSupplier[] enchantmentGlints;

   private void update(мЕ var1) {
      this.currentStack = var1;
      if (!this.itemColors.itemStacksEqual(this.cachedStack, var1)) {
         this.cachedStack = var1.copy();
         this.isDamageable = var1.isDamageable() && var1.getMaxDamage() > 0;
         if (this.isDamageable) {
            this.durabilityPercent = Math.max(0.0F, Math.min(1.0F, (float)(var1.getMaxDamage() - var1.getDamage()) / (float)var1.getMaxDamage()));
            this.durabilityColor = this.itemColors.healthFractionToColor(this.durabilityPercent);
         } else {
            this.durabilityPercent = 0.0F;
            this.durabilityColor = 0;
         }

         Map var2 = ЯО.getEnchantments(var1);
         if (var2.isEmpty()) {
            this.enchantmentGlints = NamedFloatSupplier.siblings;
         } else {
            ArrayList var3 = new ArrayList(var2.size());
            CustomFontRenderer var4 = FontManager.fontsSize18[11];

            for (Entry var6 : var2.entrySet()) {
               String var7 = this.itemColors.formatEnchantLevel(var6);
               if (!var7.isEmpty()) {
                  var3.add(new NamedFloatSupplier(var7, var4.measureStringWidth(var7)));
               }
            }

            this.enchantmentGlints = var3.isEmpty() ? NamedFloatSupplier.siblings : var3.toArray(new NamedFloatSupplier[0]);
         }
      }
   }

   private void reset() {
      this.cachedStack = мЕ.EMPTY;
      this.currentStack = мЕ.EMPTY;
      this.isDamageable = false;
      this.durabilityPercent = 0.0F;
      this.durabilityColor = 0;
      this.enchantmentGlints = NamedFloatSupplier.siblings;
   }

   private ItemStackRenderState(PlayerEspModule var1) {
      this.itemColors = var1;
      super();
      this.cachedStack = мЕ.EMPTY;
      this.currentStack = мЕ.EMPTY;
      this.enchantmentGlints = NamedFloatSupplier.siblings;
   }
}
