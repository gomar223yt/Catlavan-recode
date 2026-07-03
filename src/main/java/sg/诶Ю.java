package sg;

import com.google.common.collect.Maps;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonSerializer;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 诶Ю implements JsonSerializer, JsonDeserializer {
   西ж mc;
   6а selectedTab;
   Иа listener;
   Х弟 advancementList = new Х弟();
   Map advancementToProgress = Maps.newHashMap();
   Logger LOGGER;

   public void setSelectedTab(6а var1, boolean var2) {
      Нг var3 = this.mc.getConnection();
      if (var3 != null && var1 != null && var2) {
         var3.sendPacket(7э.openedTab(var1));
      }

      if (this.selectedTab != var1) {
         this.selectedTab = var1;
         if (this.listener != null) {
            this.listener.setSelectedTab(var1);
         }
      }
   }

   public 诶Ю(西ж var1) {
      this.mc = var1;
   }

   public static void нз() {
      LOGGER = LogManager.getLogger();
   }

   public Х弟 getAdvancementList() {
      return this.advancementList;
   }

   public void setListener(Иа var1) {
      this.listener = var1;
      this.advancementList.setListener(var1);
      if (var1 != null) {
         for (Entry var3 : this.advancementToProgress.entrySet()) {
            var1.onUpdateAdvancementProgress((6а)var3.getKey(), (к5)var3.getValue());
         }

         var1.setSelectedTab(this.selectedTab);
      }
   }

   public void read(8х var1) {
      if (var1.isFirstSync()) {
         this.advancementList.clear();
         this.advancementToProgress.clear();
      }

      this.advancementList.removeAll(var1.getAdvancementsToRemove());
      this.advancementList.loadAdvancements(var1.getAdvancementsToAdd());

      for (Entry var3 : var1.getProgressUpdates().entrySet()) {
         6а var4 = this.advancementList.getAdvancement((до)var3.getKey());
         if (var4 != null) {
            к5 var5 = (к5)var3.getValue();
            var5.update(var4.getCriteria(), var4.getRequirements());
            this.advancementToProgress.put(var4, var5);
            if (this.listener != null) {
               this.listener.onUpdateAdvancementProgress(var4, var5);
            }

            if (!var1.isFirstSync() && var5.isDone() && var4.getDisplay() != null && var4.getDisplay().shouldShowToast()) {
               this.mc.getToastGui().add(new 诶э(var4));
            }
         } else {
            LOGGER.warn("Server informed client about progress for unknown advancement {}", var3.getKey());
         }
      }
   }
}
