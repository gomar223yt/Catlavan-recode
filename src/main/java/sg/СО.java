package sg;

import com.mojang.authlib.GameProfile;
import java.math.BigInteger;
import java.security.PrivateKey;
import java.util.Arrays;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class СО implements 2о, я必 {
   AtomicInteger AUTHENTICATOR_THREAD_ID;
   Logger LOGGER;
   static Random RANDOM;
   GameProfile loginGameProfile;
   ОЮ server;
   я衣 networkManager;
   цА currentLoginState;
   ГЕ player;
   int connectionTimer;
   byte[] verifyToken = new byte[4];
   String serverId;
   SecretKey secretKey;

   public static void а弟() {
      AUTHENTICATOR_THREAD_ID = new AtomicInteger(0);
      LOGGER = LogManager.getLogger();
      RANDOM = new Random();
   }

   public void tryAcceptPlayer() {
      if (!this.loginGameProfile.isComplete()) {
         this.loginGameProfile = this.getOfflineProfile(this.loginGameProfile);
      }

      щЖ var1 = this.server.getPlayerList().canPlayerLogin(this.networkManager.getRemoteAddress(), this.loginGameProfile);
      if (var1 != null) {
         this.disconnect(var1);
      } else {
         this.currentLoginState = цА.ACCEPTED;
         if (this.server.getNetworkCompressionThreshold() >= 0 && !this.networkManager.isLocalChannel()) {
            this.networkManager
               .sendPacket(
                  new Ыщ(this.server.getNetworkCompressionThreshold()),
                  var1x -> this.networkManager.setCompressionThreshold(this.server.getNetworkCompressionThreshold())
               );
         }

         this.networkManager.sendPacket(new Iф(this.loginGameProfile));
         ГЕ var2 = this.server.getPlayerList().getPlayerByUUID(this.loginGameProfile.getId());
         if (var2 != null) {
            this.currentLoginState = цА.DELAY_ACCEPT;
            this.player = this.server.getPlayerList().createPlayerForUser(this.loginGameProfile);
         } else {
            this.server
               .getPlayerList()
               .initializeConnectionToPlayer(this.networkManager, this.server.getPlayerList().createPlayerForUser(this.loginGameProfile));
         }
      }
   }

   @Override
   public void onDisconnect(щЖ var1) {
      LOGGER.info("{} lost connection: {}", this.getConnectionInfo(), var1.getString());
   }

   public void tick() {
      if (this.currentLoginState == цА.READY_TO_ACCEPT) {
         this.tryAcceptPlayer();
      } else if (this.currentLoginState == цА.DELAY_ACCEPT) {
         ГЕ var1 = this.server.getPlayerList().getPlayerByUUID(this.loginGameProfile.getId());
         if (var1 == null) {
            this.currentLoginState = цА.READY_TO_ACCEPT;
            this.server.getPlayerList().initializeConnectionToPlayer(this.networkManager, this.player);
            this.player = null;
         }
      }

      if (this.connectionTimer++ == 600) {
         this.disconnect(new йа("multiplayer.disconnect.slow_login"));
      }
   }

   public void disconnect(щЖ var1) {
      LOGGER.info("Disconnecting {}: {}", this.getConnectionInfo(), var1.getString());
      this.networkManager.sendPacket(new 4Г(var1));
      this.networkManager.closeChannel(var1);
   }

   @Override
   public я衣 getNetworkManager() {
      return this.networkManager;
   }

   protected GameProfile getOfflineProfile(GameProfile var1) {
      UUID var2 = М3.getOfflineUUID(var1.getName());
      return new GameProfile(var2, var1.getName());
   }

   public СО(ОЮ var1, я衣 var2) {
      this.currentLoginState = цА.HELLO;
      this.serverId = "";
      this.server = var1;
      this.networkManager = var2;
      RANDOM.nextBytes(this.verifyToken);
   }

   @Override
   public void processLoginStart(ма var1) {
      Validate.validState(this.currentLoginState == цА.HELLO, "Unexpected hello packet", new Object[0]);
      this.loginGameProfile = var1.getProfile();
      if (this.server.isServerInOnlineMode() && !this.networkManager.isLocalChannel()) {
         this.currentLoginState = цА.KEY;
         this.networkManager.sendPacket(new ЗЭ("", this.server.getKeyPair().getPublic().getEncoded(), this.verifyToken));
      } else {
         this.currentLoginState = цА.READY_TO_ACCEPT;
      }
   }

   public String getConnectionInfo() {
      return this.loginGameProfile != null
         ? this.loginGameProfile + " (" + this.networkManager.getRemoteAddress() + ")"
         : String.valueOf(this.networkManager.getRemoteAddress());
   }

   @Override
   public void processCustomPayloadLogin(lБ var1) {
      this.disconnect(new йа("multiplayer.disconnect.unexpected_query_response"));
   }

   @Override
   public void processEncryptionResponse(СВ var1) {
      Validate.validState(this.currentLoginState == цА.KEY, "Unexpected key packet", new Object[0]);
      PrivateKey var2 = this.server.getKeyPair().getPrivate();
      if (!Arrays.equals(this.verifyToken, var1.getVerifyToken(var2))) {
         throw new IllegalStateException("Protocol error");
      } else {
         this.secretKey = var1.getSecretKey(var2);
         Cipher var4 = ФД.createNetCipherInstance(2, this.secretKey);
         Cipher var5 = ФД.createNetCipherInstance(1, this.secretKey);
         String var3 = new BigInteger(ФД.getServerIdHash("", this.server.getKeyPair().getPublic(), this.secretKey)).toString(16);
         this.currentLoginState = цА.AUTHENTICATING;
         this.networkManager.func_244777_a(var4, var5);
         рl var6 = new рl(this, "User Authenticator #" + AUTHENTICATOR_THREAD_ID.incrementAndGet(), var3);
         var6.setUncaughtExceptionHandler(new Эц(LOGGER));
         var6.start();
      }
   }
}
