package sg;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 必У implements Вя {
   цМ pos;
   йщ state;
   必И action;
   boolean successful;
   Logger LOGGER;

   public 必У() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.pos = var1.readBlockPos();
      this.state = (йщ)Лм.BLOCK_STATE_IDS.getByValue(var1.readVarInt());
      this.action = (必И)var1.readEnumValue(必И.class);
      this.successful = var1.readBoolean();
   }

   public 必И getAction() {
      return this.action;
   }

   public йщ getBlockState() {
      return this.state;
   }

   public void processPacket(8_ var1) {
      var1.handleAcknowledgePlayerDigging(this);
   }

   public boolean wasSuccessful() {
      return this.successful;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeBlockPos(this.pos);
      var1.writeVarInt(Лм.getStateId(this.state));
      var1.writeEnumValue(this.action);
      var1.writeBoolean(this.successful);
   }

   public цМ getPosition() {
      return this.pos;
   }

   public 必У(цМ var1, йщ var2, 必И var3, boolean var4, String var5) {
      this.pos = var1.toImmutable();
      this.state = var2;
      this.action = var3;
      this.successful = var4;
   }

   public static void Iз() {
      LOGGER = LogManager.getLogger();
   }
}
