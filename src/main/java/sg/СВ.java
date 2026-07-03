package sg;

import java.security.PrivateKey;
import java.security.PublicKey;
import javax.crypto.SecretKey;

public class СВ implements Вя {
   byte[] secretKeyEncrypted = new byte[0];
   byte[] verifyTokenEncrypted = new byte[0];

   public SecretKey getSecretKey(PrivateKey var1) {
      return ФД.decryptSharedKey(var1, this.secretKeyEncrypted);
   }

   public СВ(SecretKey var1, PublicKey var2, byte[] var3) {
      this.secretKeyEncrypted = ФД.encryptData(var2, var1.getEncoded());
      this.verifyTokenEncrypted = ФД.encryptData(var2, var3);
   }

   public byte[] getVerifyToken(PrivateKey var1) {
      return ФД.decryptData(var1, this.verifyTokenEncrypted);
   }

   @Override
   public void writePacketData(6д var1) {
      var1.writeByteArray(this.secretKeyEncrypted);
      var1.writeByteArray(this.verifyTokenEncrypted);
   }

   public void processPacket(я必 var1) {
      var1.processEncryptionResponse(this);
   }

   @Override
   public void readPacketData(6д var1) {
      this.secretKeyEncrypted = var1.readByteArray();
      this.verifyTokenEncrypted = var1.readByteArray();
   }

   public СВ() {
   }
}
