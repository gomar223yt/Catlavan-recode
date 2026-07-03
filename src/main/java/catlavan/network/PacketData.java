package catlavan.network;

import catlavan.event.Event;
import sg.ММ;
import sg.мЕ;

public class PacketData extends Event {
   public void setCount(int var1) {
      this.йк = var1;
   }

   public int getCount() {
      return this.йк;
   }

   public void setDirection(ММ var1) {
      this.й = var1;
   }

   public int method6259() {
      return this.йд;
   }

   public void setY(int var1) {
      this.йд = var1;
   }

   public void setX(int var1) {
      this.йФ = var1;
   }

   public short getSlot() {
      return this.ы;
   }

   public void setSlot(short var1) {
      this.ы = var1;
   }

   public void setType(мЕ var1) {
      this.Ъ = var1;
   }

   public мЕ getType() {
      return this.Ъ;
   }

   public PacketData(int var1, int var2, int var3, ММ var4, мЕ var5, short var6) {
      this.йФ = var1;
      this.йд = var2;
      this.йк = var3;
      this.й = var4;
      this.Ъ = var5;
      this.ы = var6;
   }

   public int getX() {
      return this.йФ;
   }

   public ММ getDirection() {
      return this.й;
   }
}
