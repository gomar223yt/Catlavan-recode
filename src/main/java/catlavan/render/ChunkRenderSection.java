package catlavan.render;

import catlavan.config.SettingsChain;
import catlavan.module.render.PlayerEspModule;
import sg.мЕ;

final class ChunkRenderSection {
   ItemStackRenderState[] renderSlots = new ItemStackRenderState[6];
   static int MIN_VALUE_A = Integer.MIN_VALUE;
   int passIndex = MIN_VALUE_A;
   static int MIN_VALUE_B = Integer.MIN_VALUE;
   int renderCount = MIN_VALUE_B;
   SettingsChain primaryBuffer = SettingsChain.emptyInstance;
   мЕ blockData = мЕ.EMPTY;
   SettingsChain secondaryBuffer = SettingsChain.emptyInstance;
   static int MIN_VALUE_C = Integer.MIN_VALUE;
   boolean dirty;
   int vertexCount;

   private ChunkRenderSection(PlayerEspModule var1) {
      for (int var2 = 0; var2 < this.renderSlots.length; var2++) {
         this.renderSlots[var2] = new ItemStackRenderState(var1);
      }
   }

   private void reset(int var1) {
      this.passIndex = var1;
      this.renderCount = MIN_VALUE_C;
      this.primaryBuffer = SettingsChain.emptyInstance;
      this.blockData = мЕ.EMPTY;
      this.secondaryBuffer = SettingsChain.emptyInstance;
      this.dirty = false;
      this.vertexCount = 0;

      for (ItemStackRenderState var5 : this.renderSlots) {
         var5.reset();
      }
   }
}
