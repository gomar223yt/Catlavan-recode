package sg;

import java.util.Objects;

public class Ио implements Вя {
   int position;
   String scoreName;

   public Ио(int var1, зI var2) {
      this.position = var1;
      if (var2 == null) {
         this.scoreName = "";
      } else {
         this.scoreName = var2.getName();
      }
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByte(this.position);
      var1.writeString(this.scoreName);
   }

   public int getPosition() {
      return this.position;
   }

   public void processPacket(8_ var1) {
      var1.handleDisplayObjective(this);
   }

   public String getName() {
      return Objects.equals(this.scoreName, "") ? null : this.scoreName;
   }

   public Ио() {
   }

   @Override
   public void readPacketData(6д var1) {
      this.position = var1.readByte();
      this.scoreName = var1.readString(16);
   }
}
