package sg;

import catlavan.render.GlStateManager;
import java.lang.constant.Constable;
import java.util.function.IntConsumer;

public enum Же implements Constable, Comparable {
   Же[] $VALUES;
   String displayName;
   фЦ setupState;
   IntConsumer clearState;
   Же POSITION;
   Же NORMAL;
   Же COLOR;
   Же UV;
   Же PADDING;
   Же GENERIC;

   private Же(String var3, фЦ var4, IntConsumer var5) {
      this.displayName = var3;
      this.setupState = var4;
      this.clearState = var5;
   }

   private void setupBufferState(int var1, int var2, int var3, long var4, int var6) {
      this.setupState.setupBufferState(var1, var2, var3, var4, var6);
   }

   public void clearBufferState(int var1) {
      this.clearState.accept(var1);
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public static void ЮЬ() {
      POSITION = new Же("Position", (var0, var1, var2, var3, var5) -> {
         GlStateManager.vertexPointer(var0, var1, var2, var3);
         GlStateManager.enableClientState(32884);
      }, var0 -> GlStateManager.enableClient(32884));
      NORMAL = new Же("Normal", (var0, var1, var2, var3, var5) -> {
         GlStateManager.normalPointer(var1, var2, var3);
         GlStateManager.enableClientState(32885);
      }, var0 -> GlStateManager.enableClient(32885));
      COLOR = new Же("Vertex Color", (var0, var1, var2, var3, var5) -> {
         GlStateManager.colorPointer(var0, var1, var2, var3);
         GlStateManager.enableClientState(32886);
      }, var0 -> {
         GlStateManager.enableClient(32886);
         GlStateManager.disableNormalize();
      });
      UV = new Же("UV", (var0, var1, var2, var3, var5) -> {
         GlStateManager.clientActiveTexture(33984 + var5);
         GlStateManager.texCoordPointer(var0, var1, var2, var3);
         GlStateManager.enableClientState(32888);
         GlStateManager.clientActiveTexture(33984);
      }, var0 -> {
         GlStateManager.clientActiveTexture(33984 + var0);
         GlStateManager.enableClient(32888);
         GlStateManager.clientActiveTexture(33984);
      });
      PADDING = new Же("Padding", (var0, var1, var2, var3, var5) -> {
      }, var0 -> {
      });
      GENERIC = new Же("Generic", (var0, var1, var2, var3, var5) -> {
         GlStateManager.enableVertexAttribArray(var5);
         GlStateManager.vertexAttribPointer(var5, var0, var1, false, var2, var3);
      }, GlStateManager::enableVertexAttribArrayAlt);
      $VALUES = $values();
   }
}
