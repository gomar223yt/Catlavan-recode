package catlavan.network;

public interface PacketErrorHandler extends ConnectionCallbackInterface {
   void onComplete(String var1, byte[] var2, Throwable var3);
}
