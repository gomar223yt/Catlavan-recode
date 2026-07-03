package sg;

import java.security.PublicKey;

public class ЗЭ implements Вя {
   String hashedServerId;
   byte[] publicKey;
   byte[] verifyToken;

   public ЗЭ(String var1, byte[] var2, byte[] var3) {
      this.hashedServerId = var1;
      this.publicKey = var2;
      this.verifyToken = var3;
   }

   @Override
   public void readPacketData(6д var1) {
      this.hashedServerId = var1.readString(20);
      this.publicKey = var1.readByteArray();
      this.verifyToken = var1.readByteArray();
   }

   public PublicKey getPublicKey() {
      return ФД.decodePublicKey(this.publicKey);
   }

   public String getServerId() {
      return this.hashedServerId;
   }

   public ЗЭ() {
   }

   public byte[] getVerifyToken() {
      return this.verifyToken;
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeString(this.hashedServerId);
      var1.writeByteArray(this.publicKey);
      var1.writeByteArray(this.verifyToken);
   }

   public void processPacket(е1 var1) {
      var1.handleEncryptionRequest(this);
   }
}
