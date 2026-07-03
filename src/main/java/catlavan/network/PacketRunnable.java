package catlavan.network;

import sg.Вя;

public class PacketRunnable implements Runnable {
   Вя packet;
   Runnable delegate;

   public Вя getPacket() {
      return this.packet;
   }

   public PacketRunnable(Вя var1, Runnable var2) {
      this.packet = var1;
      this.delegate = var2;
   }

   @Override
   public String toString() {
      return "PacketRunnable: " + this.packet;
   }

   @Override
   public void run() {
      this.delegate.run();
   }
}
