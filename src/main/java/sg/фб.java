package sg;

import catlavan.lib.optifine.CITPotionHandler;
import catlavan.lib.optifine.Config;
import catlavan.module.render.CustomModelModule;
import catlavan.render.MatrixStack;
import catlavan.util.BiConsumerImpl;
import catlavan.util.Reflector;
import com.google.common.collect.Maps;
import java.util.Map;

public class фб extends Бн implements рД {
   ШС modelLeggings;
   ШС modelArmor;
   Map ARMOR_TEXTURE_RES_MAP;

   private ШС func_241736_a_(м2 var1) {
      return this.isLegSlot(var1) ? this.modelLeggings : this.modelArmor;
   }

   protected ШС getArmorModelHook(ск var1, мЕ var2, м2 var3, ШС var4) {
      return (ШС)(Reflector.forgeHooksClientDispatchRenderLast.3ч() ? Reflector.forgeHooksClientDispatchRenderLast.3(var1, var2, var3, var4) : var4);
   }

   public фб(8у var1, ШС var2, ШС var3) {
      super(var1);
      this.modelLeggings = var2;
      this.modelArmor = var3;
   }

   public void render(MatrixStack var1, ЫК var2, int var3, ск var4, float var5, float var6, float var7, float var8, float var9, float var10) {
      if (var4 instanceof Иц) {
         Иц var11 = (Иц)var4;
         CustomModelModule var12 = BiConsumerImpl.й != null ? BiConsumerImpl.й.module76 : null;
         if (var12 != null && var12.isEnabled()) {
            西ж var13 = 西ж.getInstance();
            boolean var14 = var11 == var13.player;
            boolean var15 = BiConsumerImpl.й != null && BiConsumerImpl.й.contains(var11.getName().getString());
            if (var14 || var12.applyOnFriendsSetting.getValue() && var15) {
               return;
            }
         }
      }

      this.func_241739_a_(var1, var2, var4, м2.CHEST, var3, this.func_241736_a_(м2.CHEST));
      this.func_241739_a_(var1, var2, var4, м2.LEGS, var3, this.func_241736_a_(м2.LEGS));
      this.func_241739_a_(var1, var2, var4, м2.FEET, var3, this.func_241736_a_(м2.FEET));
      this.func_241739_a_(var1, var2, var4, м2.HEAD, var3, this.func_241736_a_(м2.HEAD));
   }

   private до func_241737_a_(_Ь var1, boolean var2, String var3) {
      String var4 = "textures/models/armor/" + var1.getArmorMaterial().getName() + "_layer_" + (var2 ? 2 : 1) + (var3 == null ? "" : "_" + var3) + ".png";
      return ARMOR_TEXTURE_RES_MAP.computeIfAbsent(var4, до::new);
   }

   private void func_241739_a_(MatrixStack var1, ЫК var2, ск var3, м2 var4, int var5, ШС var6) {
      мЕ var7 = var3.getItemStackFromSlot(var4);
      if (var7.getItem() instanceof _Ь) {
         _Ь var8 = (_Ь)var7.getItem();
         if (var8.getEquipmentSlot() == var4) {
            if (Reflector.forgeHooksClass.isResolved()) {
               var6 = this.getArmorModelHook(var3, var7, var4, var6);
            }

            ((ШС)this.getEntityModel()).setModelAttributes(var6);
            this.setModelSlotVisible(var6, var4);
            this.isLegSlot(var4);
            boolean var9 = var7.hasEffect();
            if (var8 instanceof щЯ) {
               int var10 = ((щЯ)var8).getColor(var7);
               float var11 = (float)(var10 >> 16 & 0xFF) / 255.0F;
               float var12 = (float)(var10 >> 8 & 0xFF) / 255.0F;
               float var13 = (float)(var10 & 0xFF) / 255.0F;
               this.renderModel(var1, var2, var5, var9, var6, var11, var12, var13, this.getArmorResource(var3, var7, var4, (String)null));
               this.renderModel(var1, var2, var5, var9, var6, 1.0F, 1.0F, 1.0F, this.getArmorResource(var3, var7, var4, "overlay"));
            } else {
               this.renderModel(var1, var2, var5, var9, var6, 1.0F, 1.0F, 1.0F, this.getArmorResource(var3, var7, var4, (String)null));
            }
         }
      }
   }

   private void renderModel(MatrixStack var1, ЫК var2, int var3, boolean var4, ШС var5, float var6, float var7, float var8, до var9) {
      5г var10 = 2я.getArmorVertexBuilder(var2, Аж.getArmorCutoutNoCull(var9), false, var4);
      var5.render(var1, var10, var3, Ощ.NO_OVERLAY, var6, var7, var8, 1.0F);
   }

   public до getArmorResource(ЪЮ var1, мЕ var2, м2 var3, String var4) {
      _Ь var5 = (_Ь)var2.getItem();
      String var6 = var5.getArmorMaterial().getName();
      String var7 = "minecraft";
      int var8 = var6.indexOf(58);
      if (var8 != -1) {
         var7 = var6.substring(0, var8);
         var6 = var6.substring(var8 + 1);
      }

      String var9 = String.format(
         "%s:textures/models/armor/%s_layer_%d%s.png", var7, var6, this.isLegSlot(var3) ? 2 : 1, var4 == null ? "" : String.format("_%s", var4)
      );
      if (Reflector.forgeHooksClientDrawItemLayered.3ч()) {
         var9 = Reflector.invokeStaticString(Reflector.forgeHooksClientDrawItemLayered, var1, var2, var9, var3, var4);
      }

      до var10 = (до)ARMOR_TEXTURE_RES_MAP.get(var9);
      if (var10 == null) {
         var10 = new до(var9);
         ARMOR_TEXTURE_RES_MAP.put(var9, var10);
      }

      if (Config.isCustomSkyEnabled()) {
         var10 = CITPotionHandler.method555(var2, var3, var4, var10);
      }

      return var10;
   }

   public static void пВ() {
      ARMOR_TEXTURE_RES_MAP = Maps.newHashMap();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void setModelSlotVisible(ШС var1, м2 var2) {
      var1.setVisible(false);
      switch (ыЪ.$SwitchMap$net$minecraft$inventory$EquipmentSlotType[var2.ordinal()]) {
         case 1:
            var1.bipedHead.showModel = true;
            var1.bipedHeadwear.showModel = true;
            break;
         case 2:
            var1.bipedBody.showModel = true;
            var1.bipedRightArm.showModel = true;
            var1.bipedLeftArm.showModel = true;
            break;
         case 3:
            var1.bipedBody.showModel = true;
            var1.bipedRightLeg.showModel = true;
            var1.bipedLeftLeg.showModel = true;
            break;
         case 4:
            var1.bipedRightLeg.showModel = true;
            var1.bipedLeftLeg.showModel = true;
      }
   }

   private void func_241738_a_(
      MatrixStack var1, ЫК var2, int var3, _Ь var4, boolean var5, ШС var6, boolean var7, float var8, float var9, float var10, String var11
   ) {
      this.renderModel(var1, var2, var3, var5, var6, var8, var9, var10, this.func_241737_a_(var4, var7, var11));
   }

   private boolean isLegSlot(м2 var1) {
      return var1 == м2.LEGS;
   }
}
