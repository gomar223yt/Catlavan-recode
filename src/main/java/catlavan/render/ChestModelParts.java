package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.5г;
import sg.АЗ;
import sg.Аж;
import sg.З3;
import sg.Фы;
import sg.ЭЩ;
import sg.衣Б;

public class ChestModelParts extends З3 implements Consumer {
   ЭЩ partBottom;
   ЭЩ partLid;
   ЭЩ field_Lsg;
   ЭЩ partLatch;
   ЭЩ partLidSmall;
   ЭЩ partBottomSmall;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }

   public ChestModelParts() {
      super(Аж::getEntityCutout);
      АЗ var1 = АЗ.instance;
      Фы var2 = new Фы(var1);
      this.partBottom = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 3);
      this.partLid = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 4);
      this.field_Lsg = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 5);
      this.partLatch = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 6);
      this.partLidSmall = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 7);
      this.partBottomSmall = (ЭЩ)Reflector.tickingTracker2EnumGroup.getElement(var2, 8);
   }

   public 衣Б injectIntoRenderer(衣Б var1) {
      if (!Reflector.tickingTracker2EnumGroup.isFullyResolved()) {
         Config.warn("Field not found: TileEntityChestRenderer.modelRenderers");
         return null;
      } else {
         Reflector.tickingTracker2EnumGroup.setElement(var1, 3, this.partBottom);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 4, this.partLid);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 5, this.field_Lsg);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 6, this.partLatch);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 7, this.partLidSmall);
         Reflector.tickingTracker2EnumGroup.setElement(var1, 8, this.partBottomSmall);
         return var1;
      }
   }
}
