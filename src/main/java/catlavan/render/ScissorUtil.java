package catlavan.render;

import catlavan.util.McContextHolder;
import com.google.common.collect.Lists;
import java.awt.Rectangle;
import java.util.List;
import java.util.function.Predicate;
import org.lwjgl.opengl.GL11;
import sg.щщ;

public class ScissorUtil implements Predicate {
   static List scissorStack;
   static щщ currentState;
   static int GL_ALL_ATTRIB_BITS = 524288;

   public static void method9071(double var0, double var2, double var4, double var6) {
      byte var8 = 2;
      int var9 = (int)(var0 * (double)var8);
      int var10 = (int)(var2 * (double)var8);
      int var11 = (int)(var4 * (double)var8);
      int var12 = (int)(var6 * (double)var8);
      var10 = McContextHolder.mc.getMainWindow().getHeight() - var10 - var12;
      applyScissor(var9, var10, var11, var12);
   }

   public static void init() {
      scissorStack.add(currentState.3());
      GL11.glPushAttrib(GL_ALL_ATTRIB_BITS);
   }

   public static void pushScissorScaled(double var0, double var2, double var4, double var6, float var8) {
      float var9 = var8 <= 0.0F ? 2.0F : var8;
      int var10 = (int)(var0 * (double)var9);
      int var11 = (int)(var2 * (double)var9);
      int var12 = (int)(var4 * (double)var9);
      int var13 = (int)(var6 * (double)var9);
      var11 = McContextHolder.mc.getMainWindow().getHeight() - var11 - var13;
      applyScissor(var10, var11, var12, var13);
   }

   public static void pushState() {
      currentState = new щщ();
      scissorStack = Lists.newArrayList();
   }

   public static void popState() {
      currentState = (щщ)scissorStack.remove(scissorStack.size() - 1);
      GL11.glPopAttrib();
   }

   public static void applyScissor(int var0, int var1, int var2, int var3) {
      Rectangle var4 = new Rectangle(0, 0, McContextHolder.mc.getMainWindow().getWidth(), McContextHolder.mc.getMainWindow().getHeight());
      Rectangle var5;
      if (currentState.я_) {
         var5 = new Rectangle(currentState.е弟, currentState.еб, currentState.еЦ, currentState.ев);
      } else {
         var5 = var4;
      }

      Rectangle var6 = new Rectangle(var0 + currentState.еВ, var1 + currentState.е8, var2, var3);
      Rectangle var7 = var5.intersection(var6);
      var7 = var7.intersection(var4);
      if (var7.width < 0) {
         var7.width = 0;
      }

      if (var7.height < 0) {
         var7.height = 0;
      }

      currentState.я_ = true;
      currentState.е弟 = var7.x;
      currentState.еб = var7.y;
      currentState.еЦ = var7.width;
      currentState.ев = var7.height;
      GL11.glEnable(3089);
      GL11.glScissor(var7.x, var7.y, var7.width, var7.height);
   }

   private ScissorUtil() {
   }

   public static void disableScissor() {
      GL11.glDisable(3089);
      currentState.я_ = false;
   }

   public static void setScissorOffset(int var0, int var1) {
      currentState.еВ = var0;
      currentState.е8 = var1;
   }

   public static void setScissorOffsetScaled(int var0, int var1) {
      int var2 = McContextHolder.mc.getMainWindow().getScaledHeight();
      int var3 = (int)McContextHolder.mc.getMainWindow().getGuiScaleFactor();
      int var4 = var0 * var3;
      int var5 = var1 * var3;
      var5 = var2 * var3 - var5;
      setScissorOffset(var4, var5);
   }

   public static void pushScissorGui(int var0, int var1, int var2, int var3) {
      byte var4 = 2;
      int var5 = var0 * var4;
      int var6 = var1 * var4;
      int var7 = var2 * var4;
      int var8 = var3 * var4;
      var6 = McContextHolder.mc.getMainWindow().getHeight() - var6 - var8;
      applyScissor(var5, var6, var7, var8);
   }
}
