package sg;

import com.google.common.collect.Lists;
import java.util.List;

class Пс implements хА {
   float field_238439_m_;
   float field_238438_l_;
   List field_238440_n_;
   бщ this$0;
   ЫК field_238427_a_;
   boolean field_238436_j_;
   Ф8 field_238435_i_;
   int field_238437_k_;
   boolean field_238429_c_;
   float field_238430_d_;
   float field_238431_e_;
   float field_238432_f_;
   float field_238433_g_;
   float field_238434_h_;
   衣8 lastStyle;
   ЦO lastStyleFont;

   public float func_238441_a_(int var1, float var2) {
      if (var1 != 0) {
         float var3 = (float)(var1 >> 24 & 0xFF) / 255.0F;
         float var4 = (float)(var1 >> 16 & 0xFF) / 255.0F;
         float var5 = (float)(var1 >> 8 & 0xFF) / 255.0F;
         float var6 = (float)(var1 & 0xFF) / 255.0F;
         this.func_238442_a_(
            new цЫ(var2 - 1.0F, this.field_238439_m_ + 9.0F, this.field_238438_l_ + 1.0F, this.field_238439_m_ - 1.0F, 0.01F, var4, var5, var6, var3)
         );
      }

      if (this.field_238440_n_ != null) {
         н必 var7 = this.this$0.getFont(衣8.DEFAULT_FONT).getWhiteGlyph();
         5г var8 = this.field_238427_a_.getBuffer(var7.getRenderType(this.field_238436_j_));

         for (цЫ var10 : this.field_238440_n_) {
            var7.renderEffect(var10, this.field_238435_i_, var8, this.field_238437_k_);
         }
      }

      return this.field_238438_l_;
   }

   public Пс(бщ var1, ЫК var2, float var3, float var4, int var5, boolean var6, Ф8 var7, boolean var8, int var9) {
      this.this$0 = var1;
      super();
      this.field_238427_a_ = var2;
      this.field_238438_l_ = var3;
      this.field_238439_m_ = var4;
      this.field_238429_c_ = var6;
      this.field_238430_d_ = var6 ? 0.25F : 1.0F;
      this.field_238431_e_ = (float)(var5 >> 16 & 0xFF) / 255.0F * this.field_238430_d_;
      this.field_238432_f_ = (float)(var5 >> 8 & 0xFF) / 255.0F * this.field_238430_d_;
      this.field_238433_g_ = (float)(var5 & 0xFF) / 255.0F * this.field_238430_d_;
      this.field_238434_h_ = (float)(var5 >> 24 & 0xFF) / 255.0F;
      this.field_238435_i_ = var7.isIdentity() ? н必.MATRIX_IDENTITY : var7;
      this.field_238436_j_ = var8;
      this.field_238437_k_ = var9;
   }

   private ЦO getFont(衣8 var1) {
      if (var1 == this.lastStyle) {
         return this.lastStyleFont;
      } else {
         this.lastStyle = var1;
         this.lastStyleFont = this.this$0.getFont(var1.getFontId());
         return this.lastStyleFont;
      }
   }

   @Override
   public boolean accept(int var1, 衣8 var2, int var3) {
      ЦO var4 = this.getFont(var2);
      Ъх var5 = var4.func_238557_a_(var3);
      н必 var6 = var2.getObfuscated() && var3 != 32 ? var4.obfuscate(var5) : var4.func_238559_b_(var3);
      boolean var7 = var2.getBold();
      float var8 = this.field_238434_h_;
      г必 var9 = var2.getColor();
      float var10;
      float var11;
      float var12;
      if (var9 != null) {
         int var13 = var9.getColor();
         var10 = (float)(var13 >> 16 & 0xFF) / 255.0F * this.field_238430_d_;
         var11 = (float)(var13 >> 8 & 0xFF) / 255.0F * this.field_238430_d_;
         var12 = (float)(var13 & 0xFF) / 255.0F * this.field_238430_d_;
      } else {
         var10 = this.field_238431_e_;
         var11 = this.field_238432_f_;
         var12 = this.field_238433_g_;
      }

      if (!(var6 instanceof Лп)) {
         float var16 = var7 ? var5.getBoldOffset() : 0.0F;
         float var14 = this.field_238429_c_ ? var5.getShadowOffset() : 0.0F;
         5г var15 = this.field_238427_a_.getBuffer(var6.getRenderType(this.field_238436_j_));
         this.this$0
            .drawGlyph(
               var6,
               var7,
               var2.getItalic(),
               var16,
               this.field_238438_l_ + var14,
               this.field_238439_m_ + var14,
               this.field_238435_i_,
               var15,
               var10,
               var11,
               var12,
               var8,
               this.field_238437_k_
            );
      }

      float var17 = var5.getAdvance(var7);
      float var18 = this.field_238429_c_ ? 1.0F : 0.0F;
      if (var2.getStrikethrough()) {
         this.func_238442_a_(
            new цЫ(
               this.field_238438_l_ + var18 - 1.0F,
               this.field_238439_m_ + var18 + 4.5F,
               this.field_238438_l_ + var18 + var17,
               this.field_238439_m_ + var18 + 4.5F - 1.0F,
               0.01F,
               var10,
               var11,
               var12,
               var8
            )
         );
      }

      if (var2.getUnderlined()) {
         this.func_238442_a_(
            new цЫ(
               this.field_238438_l_ + var18 - 1.0F,
               this.field_238439_m_ + var18 + 9.0F,
               this.field_238438_l_ + var18 + var17,
               this.field_238439_m_ + var18 + 9.0F - 1.0F,
               0.01F,
               var10,
               var11,
               var12,
               var8
            )
         );
      }

      this.field_238438_l_ += var17;
      return true;
   }

   private void func_238442_a_(цЫ var1) {
      if (this.field_238440_n_ == null) {
         this.field_238440_n_ = Lists.newArrayList();
      }

      this.field_238440_n_.add(var1);
   }
}
