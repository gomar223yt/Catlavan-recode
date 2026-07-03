package catlavan.module.world;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.McContextHolder;
import java.util.ArrayList;
import sg.1Х;
import sg.OД;
import sg.Вя;
import sg.Жа;
import sg.Лд;
import sg.ЪЮ;
import sg.Э诶;
import sg.Юл;
import sg.жм;
import sg.мЕ;
import sg.нр;
import sg.оТ;
import sg.хЩ;
import sg.必п;
import sg.西ж;
import sg.诶ч;

public class EntityCleanerModule extends Module implements McContextHolder {
   BooleanSetting field_Lsg;
   static 西ж mc;
   FloatSliderSetting radiusSetting;
   static String LABEL_ITEM_FRAMES_RU = "Рамки";
   static String LABEL_ITEM_FRAMES = "Item frames";
   BooleanSetting itemFrameToggle = new BooleanSetting(LABEL_ITEM_FRAMES_RU, true, LABEL_ITEM_FRAMES);
   static String LABEL_MAPS_RU = "Карты";
   static String LABEL_MAPS = "Maps";
   BooleanSetting mapToggle = new BooleanSetting(LABEL_MAPS_RU, true, LABEL_MAPS);
   static String LABEL_ARMOR_STANDS_RU = "Стойки брони";
   static String LABEL_ARMOR_STANDS = "Armor stands";
   BooleanSetting armorStandToggle = new BooleanSetting(LABEL_ARMOR_STANDS_RU, false, LABEL_ARMOR_STANDS);
   static String LABEL_PAINTINGS_RU = "Картины";
   static String LABEL_PAINTINGS = "Paintings";
   BooleanSetting paintingToggle = new BooleanSetting(LABEL_PAINTINGS_RU, false, LABEL_PAINTINGS);
   static String LABEL_REMOVE_RU = "Удалять из мира";
   static String LABEL_REMOVE = "Remove from world";
   static String LABEL_RADIUS_RU = "Радиус очистки";
   static float RADIUS_DEFAULT = 64.0F;
   static float RADIUS_MIN = 8.0F;
   static float RADIUS_MAX = 256.0F;
   static String LABEL_RADIUS = "Cleanup radius";
   static EntityCleanerModule instance;

   @Override
   protected void onDisable() {
      super.onDisable();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         this.cleanupEntities();
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         this.handleEntityInteract(var2);
      }
   }

   private static boolean hasMapItem(ЪЮ var0) {
      if (var0 instanceof 必п) {
         return isMapItemStack(((必п)var0).getDisplayedItem());
      } else {
         return var0 instanceof нр ? isMapItemStack(((нр)var0).getItem()) : false;
      }
   }

   private void cleanupEntities() {
      if (this.field_Lsg.getValue()) {
         Э诶 var1 = mc.world;
         if (var1 != null && mc.player != null) {
            ArrayList var2 = null;
            double var3 = this.radiusSetting.get().doubleValue();
            double var5 = var3 * var3;
            double var7 = mc.player.getPosX();
            double var9 = mc.player.getPosY();
            double var11 = mc.player.getPosZ();

            for (ЪЮ var14 : var1.getAllEntities()) {
               if (var14 != null && var14 != mc.player && this.matchesFilter(var14)) {
                  double var15 = var14.getPosX() - var7;
                  double var17 = var14.getPosY() - var9;
                  double var19 = var14.getPosZ() - var11;
                  if (!(var15 * var15 + var17 * var17 + var19 * var19 > var5)) {
                     if (var2 == null) {
                        var2 = new ArrayList();
                     }

                     var2.add(var14);
                  }
               }
            }

            if (var2 != null) {
               boolean var21 = false;

               for (ЪЮ var23 : var2) {
                  if (!var21 && hasMapItem(var23)) {
                     var21 = true;
                  }

                  var23.remove();
               }

               if (var21 && mc.gameRenderer != null && mc.gameRenderer.getMapItemRenderer() != null) {
                  mc.gameRenderer.getMapItemRenderer().clearLoadedMaps();
               }
            }
         }
      }
   }

   private static boolean isMapItemStack(мЕ var0) {
      return var0 != null && !var0.isEmpty() && (var0.getItem() instanceof OД || var0.getItem() == оТ.FILLED_MAP);
   }

   public EntityCleanerModule() {
      this.field_Lsg = new BooleanSetting(LABEL_REMOVE_RU, true, LABEL_REMOVE);
      this.radiusSetting = new FloatSliderSetting(LABEL_RADIUS_RU, RADIUS_DEFAULT, RADIUS_MIN, RADIUS_MAX, 1.0F, LABEL_RADIUS)
         .withSupplier(this.field_Lsg::getValue);
      instance = this;
      this.addSettings(
         new AbstractModuleSetting[]{this.itemFrameToggle, this.mapToggle, this.armorStandToggle, this.paintingToggle, this.field_Lsg, this.radiusSetting}
      );
   }

   public static boolean shouldRemoveEntity(ЪЮ var0) {
      EntityCleanerModule var1 = instance;
      return var1 != null && var1.isEnabled() && var1.matchesFilter(var0);
   }

   private void handleEntityInteract(PacketEntry var1) {
      if (var1.isReceive()) {
         Вя var2 = var1.getPacket();
         if (this.mapToggle.getValue() && var2 instanceof Юл) {
            var1.setCancelled(true);
         } else if (this.paintingToggle.getValue() && var2 instanceof Жа) {
            var1.setCancelled(true);
         } else {
            if (this.itemFrameToggle.getValue() && var2 instanceof хЩ) {
               хЩ var3 = (хЩ)var2;
               if (var3.getType() == 1Х.ITEM_FRAME) {
                  var1.setCancelled(true);
               }
            }
         }
      }
   }

   private boolean matchesFilter(ЪЮ var1) {
      if (var1 == null) {
         return false;
      } else if (var1 instanceof 必п) {
         必п var4 = (必п)var1;
         if (this.itemFrameToggle.getValue()) {
            return true;
         } else {
            if (this.mapToggle.getValue()) {
               мЕ var3 = var4.getDisplayedItem();
               if (isMapItemStack(var3)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         if (this.mapToggle.getValue() && var1 instanceof нр) {
            мЕ var2 = ((нр)var1).getItem();
            if (isMapItemStack(var2)) {
               return true;
            }
         }

         return this.armorStandToggle.getValue() && var1 instanceof 诶ч ? true : this.paintingToggle.getValue() && var1 instanceof Лд;
      }
   }
}
