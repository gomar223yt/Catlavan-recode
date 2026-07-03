package sg;

import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Either;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;

public class Ю3 implements Consumer {
   static List LAYERS;

   private List getBlockParts(int var1, String var2, Фн var3) {
      HashMap var4 = Maps.newHashMap();
      var4.put(弟l.SOUTH, new сл((弟l)null, var1, var2, new еЫ(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0)));
      var4.put(弟l.NORTH, new сл((弟l)null, var1, var2, new еЫ(new float[]{16.0F, 0.0F, 0.0F, 16.0F}, 0)));
      ArrayList var5 = Lists.newArrayList();
      var5.add(new ья(new 0с(0.0F, 0.0F, 7.5F), new 0с(16.0F, 16.0F, 8.5F), var4, (бЭ)null, true));
      var5.addAll(this.getBlockParts(var3, var2, var1));
      return var5;
   }

   public static void Хl() {
      LAYERS = Lists.newArrayList(new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"});
   }

   private List getSpans(Фн var1) {
      int var2 = var1.getWidth();
      int var3 = var1.getHeight();
      ArrayList var4 = Lists.newArrayList();

      for (int var5 = 0; var5 < var1.getFrameCount(); var5++) {
         for (int var6 = 0; var6 < var3; var6++) {
            for (int var7 = 0; var7 < var2; var7++) {
               boolean var8 = !this.isTransparent(var1, var5, var7, var6, var2, var3);
               this.checkTransition(ыо.UP, var4, var1, var5, var7, var6, var2, var3, var8);
               this.checkTransition(ыо.DOWN, var4, var1, var5, var7, var6, var2, var3, var8);
               this.checkTransition(ыо.LEFT, var4, var1, var5, var7, var6, var2, var3, var8);
               this.checkTransition(ыо.RIGHT, var4, var1, var5, var7, var6, var2, var3, var8);
            }
         }
      }

      return var4;
   }

   private void createOrExpandSpan(List var1, ыо var2, int var3, int var4) {
      сЭ var5 = null;

      for (сЭ var7 : var1) {
         if (var7.getFacing() == var2) {
            int var8 = var2.isHorizontal() ? var4 : var3;
            if (var7.getAnchor() == var8) {
               var5 = var7;
               break;
            }
         }
      }

      int var9 = var2.isHorizontal() ? var4 : var3;
      int var10 = var2.isHorizontal() ? var3 : var4;
      if (var5 == null) {
         var1.add(new сЭ(var2, var10, var9));
      } else {
         var5.expand(var10);
      }
   }

   private void checkTransition(ыо var1, List var2, Фн var3, int var4, int var5, int var6, int var7, int var8, boolean var9) {
      boolean var10 = this.isTransparent(var3, var4, var5 + var1.getXOffset(), var6 + var1.getYOffset(), var7, var8) && var9;
      if (var10) {
         this.createOrExpandSpan(var2, var1, var5, var6);
      }
   }

   private List getBlockParts(Фн var1, String var2, int var3) {
      float var4 = (float)var1.getWidth();
      float var5 = (float)var1.getHeight();
      ArrayList var6 = Lists.newArrayList();

      for (сЭ var8 : this.getSpans(var1)) {
         float var9 = 0.0F;
         float var10 = 0.0F;
         float var11 = 0.0F;
         float var12 = 0.0F;
         float var13 = 0.0F;
         float var14 = 0.0F;
         float var15 = 0.0F;
         float var16 = 0.0F;
         float var17 = 16.0F / var4;
         float var18 = 16.0F / var5;
         float var19 = (float)var8.getMin();
         float var20 = (float)var8.getMax();
         float var21 = (float)var8.getAnchor();
         ыо var22 = var8.getFacing();
         switch (0К.$SwitchMap$net$minecraft$client$renderer$model$ItemModelGenerator$SpanFacing[var22.ordinal()]) {
            case 1:
               var13 = var19;
               var9 = var19;
               var11 = var14 = var20 + 1.0F;
               var15 = var21;
               var10 = var21;
               var12 = var21;
               var16 = var21 + 1.0F;
               break;
            case 2:
               var15 = var21;
               var16 = var21 + 1.0F;
               var13 = var19;
               var9 = var19;
               var11 = var14 = var20 + 1.0F;
               var10 = var21 + 1.0F;
               var12 = var21 + 1.0F;
               break;
            case 3:
               var13 = var21;
               var9 = var21;
               var11 = var21;
               var14 = var21 + 1.0F;
               var16 = var19;
               var10 = var19;
               var12 = var15 = var20 + 1.0F;
               break;
            case 4:
               var13 = var21;
               var14 = var21 + 1.0F;
               var9 = var21 + 1.0F;
               var11 = var21 + 1.0F;
               var16 = var19;
               var10 = var19;
               var12 = var15 = var20 + 1.0F;
         }

         var9 *= var17;
         var11 *= var17;
         var10 *= var18;
         var12 *= var18;
         var10 = 16.0F - var10;
         var12 = 16.0F - var12;
         var13 *= var17;
         var14 *= var17;
         var15 *= var18;
         var16 *= var18;
         HashMap var23 = Maps.newHashMap();
         var23.put(var22.getFacing(), new сл((弟l)null, var3, var2, new еЫ(new float[]{var13, var15, var14, var16}, 0)));
         switch (0К.$SwitchMap$net$minecraft$client$renderer$model$ItemModelGenerator$SpanFacing[var22.ordinal()]) {
            case 1:
               var6.add(new ья(new 0с(var9, var10, 7.5F), new 0с(var11, var10, 8.5F), var23, (бЭ)null, true));
               break;
            case 2:
               var6.add(new ья(new 0с(var9, var12, 7.5F), new 0с(var11, var12, 8.5F), var23, (бЭ)null, true));
               break;
            case 3:
               var6.add(new ья(new 0с(var9, var10, 7.5F), new 0с(var9, var12, 8.5F), var23, (бЭ)null, true));
               break;
            case 4:
               var6.add(new ья(new 0с(var11, var10, 7.5F), new 0с(var11, var12, 8.5F), var23, (бЭ)null, true));
         }
      }

      return var6;
   }

   public вЬ makeItemModel(Function var1, вЬ var2) {
      HashMap var3 = Maps.newHashMap();
      ArrayList var4 = Lists.newArrayList();

      for (int var5 = 0; var5 < LAYERS.size(); var5++) {
         String var6 = (String)LAYERS.get(var5);
         if (!var2.isTexturePresent(var6)) {
            break;
         }

         Жч var7 = var2.resolveTextureName(var6);
         var3.put(var6, Either.left(var7));
         Фн var8 = (Фн)var1.apply(var7);
         var4.addAll(this.getBlockParts(var5, var6, var8));
      }

      var3.put("particle", var2.isTexturePresent("particle") ? Either.left(var2.resolveTextureName("particle")) : (Either)var3.get("layer0"));
      вЬ var9 = new вЬ((до)null, var4, var3, false, var2.getGuiLight(), var2.getAllTransforms(), var2.getOverrides());
      var9.name = var2.name;
      return var9;
   }

   private boolean isTransparent(Фн var1, int var2, int var3, int var4, int var5, int var6) {
      return var3 >= 0 && var4 >= 0 && var3 < var5 && var4 < var6 ? var1.isPixelTransparent(var2, var3, var4) : true;
   }
}
