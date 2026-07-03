package catlavan.network;

import catlavan.event.Event;
import java.lang.constant.Constable;
import sg.Вя;
import sg.Мш;

public class PacketEntry extends Event implements Constable, Comparable {
   Вя packet;
   Мш direction;

   public PacketEntry(Вя var1, Мш var2) {
      this.packet = var1;
      this.direction = var2;
   }

   public boolean method8538() {
      return this.direction == Мш.SEND;
   }

   public boolean isReceive() {
      return this.direction == Мш.RECEIVE;
   }

   public Вя getPacket() {
      return this.packet;
   }

   public void setPacket(Вя var1) {
      this.packet = var1;
   }
}
