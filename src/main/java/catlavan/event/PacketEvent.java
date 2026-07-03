package catlavan.event;

import sg.Вя;
import sg.ж8;

public class PacketEvent extends Event implements Runnable {
   public boolean isReceive() {
      return this.й == ж8.RECEIVE;
   }

   public boolean isSend() {
      return this.й == ж8.SEND;
   }

   public Вя getPacket() {
      return this.я;
   }

   public void setPacket(Вя var1) {
      this.я = var1;
   }

   public ж8 getDirection() {
      return this.й;
   }

   public PacketEvent(Вя var1, ж8 var2) {
      this.я = var1;
      this.й = var2;
   }
}
