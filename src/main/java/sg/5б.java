package sg;

import catlavan.render.EmissiveTextureManager;
import catlavan.render.MatrixStack;
import com.mojang.authlib.GameProfile;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.function.ToIntFunction;
import org.apache.commons.lang3.StringUtils;

public class 5б implements ToIntFunction {
   Ру banner;
   ся bed;
   цл conduit;
   7Д chestBasic = new 7Д();
   诶Ш enderChest;
   7Д chestTrap = new Г8();
   1Д SHULKER_BOX;
   1Д[] SHULKER_BOXES;
   хХ modelShield;
   ЦБ trident;
   5б instance;

   public void renderRaw(мЕ var1, MatrixStack var2, ЫК var3, int var4, int var5) {
      ф9 var6 = var1.getItem();
      if (var6 instanceof 8) {
         Лм var7 = ((8)var6).getBlock();
         if (var7 instanceof Дс) {
            GameProfile var8 = null;
            if (var1.hasTag()) {
               ЛЛ var9 = var1.getTag();
               if (var9.contains("SkullOwner", 10)) {
                  var8 = ЦР.readGameProfile(var9.getCompound("SkullOwner"));
               } else if (var9.contains("SkullOwner", 8) && !StringUtils.isBlank(var9.getString("SkullOwner"))) {
                  GameProfile var10 = new GameProfile((UUID)null, var9.getString("SkullOwner"));
                  var8 = дп.updateGameProfile(var10);
                  var9.remove("SkullOwner");
                  var9.put("SkullOwner", ЦР.writeGameProfile(new ЛЛ(), var8));
               }
            }

            БТ.render((弟l)null, 180.0F, ((Дс)var7).getSkullType(), var8, 0.0F, var2, var3, var4);
         } else {
            Object var13;
            if (var7 instanceof щи) {
               this.banner.loadFromItemStack(var1, ((щи)var7).getColor());
               var13 = this.banner;
            } else if (var7 instanceof КI) {
               this.bed.setColor(((КI)var7).getColor());
               var13 = this.bed;
            } else if (var7 == Рщ.CONDUIT) {
               var13 = this.conduit;
            } else if (var7 == Рщ.CHEST) {
               var13 = this.chestBasic;
            } else if (var7 == Рщ.ENDER_CHEST) {
               var13 = this.enderChest;
            } else if (var7 == Рщ.TRAPPED_CHEST) {
               var13 = this.chestTrap;
            } else {
               if (!(var7 instanceof о7)) {
                  return;
               }

               лЗ var15 = о7.getColorFromItem(var6);
               if (var15 == null) {
                  var13 = SHULKER_BOX;
               } else {
                  var13 = SHULKER_BOXES[var15.getId()];
               }
            }

            АЗ.instance.renderItem((ев)var13, var2, var3, var4, var5);
         }
      } else if (var6 == оТ.SHIELD) {
         boolean var11 = var1.getChildTag("BlockEntityTag") != null;
         var2.push();
         var2.scale(1.0F, -1.0F, -1.0F);
         Жч var14 = var11 ? 必Т.LOCATION_SHIELD_BASE : 必Т.LOCATION_SHIELD_NO_PATTERN;
         5г var16 = var14.getSprite()
            .wrapBuffer(2я.getEntityGlintVertexBuilder(var3, this.modelShield.getRenderType(var14.getAtlasLocation()), true, var1.hasEffect()));
         this.modelShield.func_228294_b_().render(var2, var16, var4, var5, 1.0F, 1.0F, 1.0F, 1.0F);
         if (var11) {
            List var17 = Ру.getPatternColorData(Яр.getColor(var1), Ру.getPatternData(var1));
            8ц.func_241717_a_(var2, var3, var4, var5, this.modelShield.func_228293_a_(), var14, false, var17, var1.hasEffect());
         } else {
            this.modelShield.func_228293_a_().render(var2, var16, var4, var5, 1.0F, 1.0F, 1.0F, 1.0F);
         }

         var2.pop();
      } else if (var6 == оТ.TRIDENT) {
         var2.push();
         var2.scale(1.0F, -1.0F, -1.0F);
         5г var12 = 2я.getEntityGlintVertexBuilder(var3, this.trident.getRenderType(ЦБ.TEXTURE_LOCATION), false, var1.hasEffect());
         this.trident.render(var2, var12, var4, var5, 1.0F, 1.0F, 1.0F, 1.0F);
         var2.pop();
      }
   }

   public void func_239207_a_(мЕ var1, В3 var2, MatrixStack var3, ЫК var4, int var5, int var6) {
      if (EmissiveTextureManager.isEmissiveEnabled()) {
         EmissiveTextureManager.pushRenderDepth();
      }

      this.renderRaw(var1, var3, var4, var5, var6);
      if (EmissiveTextureManager.isEmissiveEnabled()) {
         if (EmissiveTextureManager.hasEmissiveSprite()) {
            EmissiveTextureManager.beginEmissivePass();
            this.renderRaw(var1, var3, var4, 4Щ.MAX_BRIGHTNESS, var6);
            EmissiveTextureManager.clear();
         }

         EmissiveTextureManager.endEmissivePass();
      }
   }

   public static void _0/* $VF was: 50*/() {
      SHULKER_BOXES = Arrays.stream(лЗ.values()).sorted(Comparator.comparingInt(лЗ::getId)).map(1Д::new).toArray(1Д[]::new);
      SHULKER_BOX = new 1Д((лЗ)null);
      instance = new 5б();
   }

   public _б/* $VF was: 5б*/() {
      this.enderChest = new 诶Ш();
      this.banner = new Ру();
      this.bed = new ся();
      this.conduit = new цл();
      this.modelShield = new хХ();
      this.trident = new ЦБ();
   }
}
