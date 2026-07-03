package sg;

import java.util.Objects;

public class ьЙ implements Вя {
   int value;
   lп$西 action;
   String name = "";
   String objective;

   public void processPacket(8_ var1) {
      var1.handleUpdateScore(this);
   }

   public int getScoreValue() {
      return this.value;
   }

   public lп$西 getAction() {
      return this.action;
   }

   public ьЙ() {
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.name);
      var1.writeEnumValue(this.action);
      var1.writeString(this.objective == null ? "" : this.objective);
      if (this.action != lп$西.REMOVE) {
         var1.writeVarInt(this.value);
      }
   }

   public ьЙ(lп$西 var1, String var2, String var3, int var4) {
      if (var1 != lп$西.REMOVE && var2 == null) {
         throw new IllegalArgumentException("Need an objective name");
      } else {
         this.name = var3;
         this.objective = var2;
         this.value = var4;
         this.action = var1;
      }
   }

   @Override
   public void readPacketData(6д var1) {
      this.name = var1.readString(40);
      this.action = (lп$西)var1.readEnumValue(lп$西.class);
      String var2 = var1.readString(16);
      this.objective = Objects.equals(var2, "") ? null : var2;
      if (this.action != lп$西.REMOVE) {
         this.value = var1.readVarInt();
      }
   }

   public String getPlayerName() {
      return this.name;
   }

   public String getObjectiveName() {
      return this.objective;
   }
}
