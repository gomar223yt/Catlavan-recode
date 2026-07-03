package sg;

import java.io.IOException;

public class Ат implements Вя {
   до channel;
   6д data;
   до BRAND;
   до DEBUG_PATH;
   до DEBUG_NEIGHBORS_UPDATE;
   до DEBUG_CAVES;
   до DEBUG_STRUCTURES;
   до DEBUG_WORLDGEN_ATTEMPT;
   до DEBUG_POI_TICKET_COUNT;
   до DEBUG_POI_ADDED;
   до DEBUG_POI_REMOVED;
   до DEBUG_VILLAGE_SECTIONS;
   до DEBUG_GOAL_SELECTOR;
   до DEBUG_BRAIN;
   до field_229727_m_;
   до field_229728_n_;
   до field_229729_o_;
   до field_229730_p_;
   до DEBUG_RAIDS;

   public Ат() {
   }

   public до getChannelName() {
      return this.channel;
   }

   public 6д getBufferData() {
      return new 6д(this.data.copy());
   }

   @Override
   public void readPacketData(6д var1) {
      this.channel = var1.readResourceLocation();
      int var2 = var1.readableBytes();
      if (var2 >= 0 && var2 <= 1048576) {
         this.data = new 6д(var1.readBytes(var2));
      } else {
         throw new IOException("Payload may not be larger than 1048576 bytes");
      }
   }

   public void processPacket(8_ var1) {
      var1.handleCustomPayload(this);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeResourceLocation(this.channel);
      var1.writeBytes(this.data.copy());
   }

   public static void Вю() {
      BRAND = new до("brand");
      DEBUG_PATH = new до("debug/path");
      DEBUG_NEIGHBORS_UPDATE = new до("debug/neighbors_update");
      DEBUG_CAVES = new до("debug/caves");
      DEBUG_STRUCTURES = new до("debug/structures");
      DEBUG_WORLDGEN_ATTEMPT = new до("debug/worldgen_attempt");
      DEBUG_POI_TICKET_COUNT = new до("debug/poi_ticket_count");
      DEBUG_POI_ADDED = new до("debug/poi_added");
      DEBUG_POI_REMOVED = new до("debug/poi_removed");
      DEBUG_VILLAGE_SECTIONS = new до("debug/village_sections");
      DEBUG_GOAL_SELECTOR = new до("debug/goal_selector");
      DEBUG_BRAIN = new до("debug/brain");
      field_229727_m_ = new до("debug/bee");
      field_229728_n_ = new до("debug/hive");
      field_229729_o_ = new до("debug/game_test_add_marker");
      field_229730_p_ = new до("debug/game_test_clear");
      DEBUG_RAIDS = new до("debug/raids");
   }

   public Ат(до var1, 6д var2) {
      this.channel = var1;
      this.data = var2;
      if (var2.writerIndex() > 1048576) {
         throw new IllegalArgumentException("Payload may not be larger than 1048576 bytes");
      }
   }
}
