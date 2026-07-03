package catlavan.module.render;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.event.Event;
import catlavan.event.RenderEventData;
import catlavan.module.Module;
import catlavan.render.RenderUtil;
import catlavan.util.McContextHolder;
import java.awt.Color;
import sg.1Д;
import sg.7Д;
import sg.ЪЮ;
import sg.ев;
import sg.нЖ;
import sg.хВ;
import sg.西ж;
import sg.诶Ш;

public class ChestEspModule extends Module implements McContextHolder {
   static 西ж mc;
   static MultiBoxSetting multiOption;
   String selectBlocksName;
   String selectBlocksKey;
   String chestsName;
   String chestsKey;
   String enderName;
   String enderKey;
   String spawnersName;
   String spawnersKey;
   String shulkersName;
   String shulkersKey;
   String shulkerEntityKey;

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof RenderEventData) {
         RenderEventData var2 = (RenderEventData)var1;
         if (var2.is3D()) {
            for (ев var4 : mc.world.loadedTileEntityList) {
               if (var4 instanceof 7Д && multiOption.isCheckedByIndex(0)) {
                  RenderUtil.drawBlockOutline(var4.getPos(), new Color(188, 246, 13, 255).getRGB());
               }

               if (var4 instanceof 诶Ш && multiOption.isCheckedByIndex(1)) {
                  RenderUtil.drawBlockOutline(var4.getPos(), new Color(0, 0, 0, 255).getRGB());
               }

               if (var4 instanceof нЖ && multiOption.isCheckedByIndex(2)) {
                  RenderUtil.drawBlockOutline(var4.getPos(), new Color(141, 13, 246, 255).getRGB());
               }

               if (var4 instanceof 1Д && multiOption.isCheckedByIndex(3)) {
                  RenderUtil.drawBlockOutline(var4.getPos(), new Color(255, 0, 0, 255).getRGB());
               }
            }

            if (multiOption.isCheckedByIndex(4)) {
               for (ЪЮ var6 : mc.world.getAllEntities()) {
                  if (var6 instanceof хВ) {
                     RenderUtil.drawBlockOutline(var6.getPosition(), new Color(255, 165, 0, 255).getRGB());
                  }
               }
            }
         }
      }
   }

   public ChestEspModule() {
      this.addSettings(new AbstractModuleSetting[]{multiOption});
   }

   public static void init() {
      multiOption = new MultiBoxSetting(
         selectBlocksName,
         selectBlocksKey,
         new BooleanSetting(chestsName, true, chestsKey),
         new BooleanSetting(enderName, true, enderKey),
         new BooleanSetting(spawnersName, true, spawnersKey),
         new BooleanSetting(shulkersName, true, shulkersKey),
         new BooleanSetting(shulkerEntityKey, true, "")
      );
   }
}
