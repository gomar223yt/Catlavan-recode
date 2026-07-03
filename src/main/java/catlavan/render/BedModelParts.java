package catlavan.render;

import catlavan.lib.optifine.Config;
import catlavan.util.Reflector;
import java.util.function.Consumer;
import sg.5г;
import sg.АЗ;
import sg.Аж;
import sg.З3;
import sg.ЭЩ;
import sg.кг;
import sg.衣Б;

public class BedModelParts extends З3 implements Consumer {
   ЭЩ[] legModels = new ЭЩ[4];
   ЭЩ headModel;
   ЭЩ field_Lsg;

   @Override
   public void render(MatrixStack var1, 5г var2, int var3, int var4, float var5, float var6, float var7, float var8) {
   }

   public BedModelParts() {
      super(Аж::getEntityCutoutNoCull);
      АЗ var1 = АЗ.instance;
      кг var2 = new кг(var1);
      this.headModel = (ЭЩ)Reflector.entitySectionStorageField.1(var2);
      this.field_Lsg = (ЭЩ)Reflector.entitySectionClassifyField.1(var2);
      this.legModels = (ЭЩ[])Reflector.entitySectionStorageAllField.1(var2);
   }

   public 衣Б injectIntoRenderer(衣Б var1) {
      if (!Reflector.entitySectionStorageField.ь必()) {
         Config.warn("Field not found: TileEntityBedRenderer.head");
         return null;
      } else if (!Reflector.entitySectionClassifyField.ь必()) {
         Config.warn("Field not found: TileEntityBedRenderer.footModel");
         return null;
      } else if (!Reflector.entitySectionStorageAllField.ь必()) {
         Config.warn("Field not found: TileEntityBedRenderer.legModels");
         return null;
      } else {
         Reflector.setField(var1, Reflector.entitySectionStorageField, this.headModel);
         Reflector.setField(var1, Reflector.entitySectionClassifyField, this.field_Lsg);
         Reflector.setField(var1, Reflector.entitySectionStorageAllField, this.legModels);
         return var1;
      }
   }
}
