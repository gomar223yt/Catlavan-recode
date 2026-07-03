package sg;

import catlavan.render.BlendState;
import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import com.ibm.icu.text.ArabicShaping;
import com.ibm.icu.text.Bidi;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class бщ implements Comparable {
   в西 field_238402_e_;
   Function font;
   static 0с field_238401_c_;
   int FONT_HEIGHT = 9;
   Random random = new Random();
   boolean blend = false;
   BlendState oldBlendState = new BlendState();
   Ъх glyphAdvanceSpace = new ъ8(4.0F);

   public void func_238418_a_(эГ var1, int var2, int var3, int var4, int var5) {
      Ф8 var6 = АЫ.identity().getMatrix();

      for (и诶 var8 : this.trimStringToWidth(var1, var4)) {
         this.func_238415_a_(var8, (float)var2, (float)var3, var5, var6, false);
         var3 += 9;
      }
   }

   public в西 getCharacterManager() {
      return this.field_238402_e_;
   }

   private ЦO getFont(до var1) {
      return (ЦO)this.font.apply(var1);
   }

   public эГ func_238417_a_(эГ var1, int var2) {
      return this.field_238402_e_.func_238358_a_(var1, var2, 衣8.EMPTY);
   }

   public static void вв() {
      field_238401_c_ = new 0с(0.0F, 0.0F, 0.03F);
   }

   private void drawGlyph(
      н必 var1, boolean var2, boolean var3, float var4, float var5, float var6, Ф8 var7, 5г var8, float var9, float var10, float var11, float var12, int var13
   ) {
      var1.render(var3, var5, var6, var7, var8, var9, var10, var11, var12, var13);
      if (var2) {
         var1.render(var3, var5 + var4, var6, var7, var8, var9, var10, var11, var12, var13);
      }
   }

   public int func_238411_a_(String var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10, boolean var11) {
      return this.func_238423_b_(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   private float renderStringAtPos(String var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      Пс var11 = new Пс(this, var7, var2, var3, var4, var5, var6, var8, var10);
      Я.func_238346_c_(var1, 衣8.EMPTY, var11);
      return var11.func_238441_a_(var9, var2);
   }

   public boolean getBidiFlag() {
      return ЖЦ.getInstance().func_230505_b_();
   }

   public int drawString(MatrixStack var1, String var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.renderString(var2, var3, var4, var5, var1.peek().getKey(), false, this.getBidiFlag());
   }

   private int renderString(String var1, float var2, float var3, int var4, Ф8 var5, boolean var6, boolean var7) {
      if (var1 == null) {
         return 0;
      } else {
         _щ var8 = ЫК.getImpl(Я3.getInstance().getBuffer());
         int var9 = this.func_238411_a_(var1, var2, var3, var4, var6, var5, var8, false, 0, 15728880, var7);
         var8.finish();
         return var9;
      }
   }

   private int func_238423_b_(String var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10, boolean var11) {
      if (var11) {
         var1 = this.bidiReorder(var1);
      }

      var4 = func_238403_a_(var4);
      Ф8 var12 = var6.copy();
      if (var5) {
         this.renderStringAtPos(var1, var2, var3, var4, true, var6, var7, var8, var9, var10);
         var12.translate(field_238401_c_);
      }

      var2 = this.renderStringAtPos(var1, var2, var3, var4, false, var12, var7, var8, var9, var10);
      return (int)var2 + (var5 ? 1 : 0);
   }

   public int draw(MatrixStack var1, и诶 var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.func_238415_a_(var2, var3, var4, var5, var1.peek().getKey(), false);
   }

   public String func_238412_a_(String var1, int var2) {
      return this.field_238402_e_.func_238361_b_(var1, var2, 衣8.EMPTY);
   }

   private static int func_238403_a_(int var0) {
      return (var0 & -67108864) == 0 ? var0 | 0xFF000000 : var0;
   }

   public int func_238406_a_(MatrixStack var1, String var2, float var3, float var4, int var5, boolean var6) {
      RenderSystem.clearBuffer();
      return this.renderString(var2, var3, var4, var5, var1.peek().getKey(), true, var6);
   }

   public int getStringPropertyWidth(эГ var1) {
      return УХ.ceil(this.field_238402_e_.func_238356_a_(var1));
   }

   public int func_243248_b(MatrixStack var1, щЖ var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.func_238415_a_(var2.func_241878_f(), var3, var4, var5, var1.peek().getKey(), false);
   }

   public int func_243246_a(MatrixStack var1, щЖ var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.func_238415_a_(var2.func_241878_f(), var3, var4, var5, var1.peek().getKey(), true);
   }

   private int func_238424_b_(и诶 var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      var4 = func_238403_a_(var4);
      Ф8 var11 = var6.copy();
      if (var5) {
         this.func_238426_c_(var1, var2, var3, var4, true, var6, var7, var8, var9, var10);
         var11.translate(field_238401_c_);
      }

      var2 = this.func_238426_c_(var1, var2, var3, var4, false, var11, var7, var8, var9, var10);
      return (int)var2 + (var5 ? 1 : 0);
   }

   public int func_243247_a(щЖ var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      return this.func_238416_a_(var1.func_241878_f(), var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   private float func_238426_c_(и诶 var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      Пс var11 = new Пс(this, var7, var2, var3, var4, var5, var6, var8, var10);
      var1.accept(var11);
      return var11.func_238441_a_(var9, var2);
   }

   public int drawStringWithShadow(MatrixStack var1, String var2, float var3, float var4, int var5) {
      return this.renderString(var2, var3, var4, var5, var1.peek().getKey(), true, this.getBidiFlag());
   }

   public String func_238413_a_(String var1, int var2, boolean var3) {
      return var3 ? this.field_238402_e_.func_238364_c_(var1, var2, 衣8.EMPTY) : this.field_238402_e_.func_238361_b_(var1, var2, 衣8.EMPTY);
   }

   public List trimStringToWidth(эГ var1, int var2) {
      return ЖЦ.getInstance().func_244260_a(this.field_238402_e_.func_238362_b_(var1, var2, 衣8.EMPTY));
   }

   public int func_238422_b_(MatrixStack var1, и诶 var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.func_238415_a_(var2, var3, var4, var5, var1.peek().getKey(), false);
   }

   private int func_238415_a_(и诶 var1, float var2, float var3, int var4, Ф8 var5, boolean var6) {
      _щ var7 = ЫК.getImpl(Я3.getInstance().getBuffer());
      int var8 = this.func_238416_a_(var1, var2, var3, var4, var6, var5, var7, false, 0, 15728880);
      var7.finish();
      return var8;
   }

   public int func_238416_a_(и诶 var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      return this.func_238424_b_(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public int renderString(String var1, float var2, float var3, int var4, boolean var5, Ф8 var6, ЫК var7, boolean var8, int var9, int var10) {
      return this.func_238411_a_(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, this.getBidiFlag());
   }

   public бщ(Function var1) {
      this.font = var1;
      this.field_238402_e_ = new в西((var1x, var2) -> this.getFont(var2.getFontId()).func_238557_a_(var1x).getAdvance(var2.getBold()));
   }

   public int func_243245_a(и诶 var1) {
      return УХ.ceil(this.field_238402_e_.func_243238_a(var1));
   }

   public int getStringWidth(String var1) {
      return УХ.ceil(this.field_238402_e_.func_238350_a_(var1));
   }

   public void renderStrings(List var1, цЦ[] var2, int var3, Ф8 var4, boolean var5, boolean var6) {
      _щ var7 = ЫК.getImpl(Я3.getInstance().getBuffer());

      for (int var8 = 0; var8 < var1.size(); var8++) {
         String var9 = (String)var1.get(var8);
         if (var9 != null && !var9.isEmpty()) {
            цЦ var10 = var2[var8];
            if (var10 != null) {
               float var11 = (float)var10.УВ();
               float var12 = (float)var10.УУ();
               this.func_238411_a_(var9, var11, var12, var3, var5, var4, var7, false, 0, 15728880, var6);
            }
         }
      }

      var7.finish();
   }

   public int getWordWrappedHeight(String var1, int var2) {
      return 9 * this.field_238402_e_.func_238365_g_(var1, var2, 衣8.EMPTY).size();
   }

   public String bidiReorder(String var1) {
      Bidi var2 = new Bidi(new ArabicShaping(8).shape(var1), 127);
      var2.setReorderingMode(0);
      return var2.writeReordered(2);
   }

   public int func_238407_a_(MatrixStack var1, и诶 var2, float var3, float var4, int var5) {
      RenderSystem.clearBuffer();
      return this.func_238415_a_(var2, var3, var4, var5, var1.peek().getKey(), true);
   }
}
