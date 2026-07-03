package sg;

import catlavan.render.MatrixStack;
import catlavan.render.RenderSystem;
import java.lang.constant.Constable;

public enum ЛЫ implements Constable, Comparable {
   ЛЫ[] $VALUES;
   int column;
   int row;
   ЛЫ MOVEMENT_KEYS;
   ЛЫ MOUSE;
   ЛЫ TREE;
   ЛЫ RECIPE_BOOK;
   ЛЫ WOODEN_PLANKS;
   ЛЫ SOCIAL_INTERACTIONS;

   private ЛЫ(int var3, int var4) {
      this.column = var3;
      this.row = var4;
   }

   public void func_238543_a_(MatrixStack var1, ФЛ var2, int var3, int var4) {
      RenderSystem.clearDepth();
      var2.blit(var1, var3, var4, 176 + this.column * 20, this.row * 20, 20, 20);
      RenderSystem.clearDepth();
   }

   public static void Шя() {
      MOVEMENT_KEYS = new ЛЫ(0, 0);
      MOUSE = new ЛЫ(1, 0);
      TREE = new ЛЫ(2, 0);
      RECIPE_BOOK = new ЛЫ(0, 1);
      WOODEN_PLANKS = new ЛЫ(1, 1);
      SOCIAL_INTERACTIONS = new ЛЫ(2, 1);
      $VALUES = $values();
   }
}
