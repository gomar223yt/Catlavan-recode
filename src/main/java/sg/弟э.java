package sg;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftSessionService;
import java.math.BigInteger;
import java.security.PublicKey;
import java.util.function.Consumer;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class 弟э implements 2о, е1 {
   я衣 networkManager;
   西ж mc;
   мн previousGuiScreen;
   Consumer statusMessageConsumer;
   Logger LOGGER;
   GameProfile gameProfile;

   public 弟э(я衣 var1, 西ж var2, мн var3, Consumer var4) {
      this.networkManager = var1;
      this.mc = var2;
      this.previousGuiScreen = var3;
      this.statusMessageConsumer = var4;
   }

   @Override
   public void handleEncryptionRequest(ЗЭ var1) {
      SecretKey var6 = ФД.createNewSharedKey();
      PublicKey var7 = var1.getPublicKey();
      String var4 = new BigInteger(ФД.getServerIdHash(var1.getServerId(), var7, var6)).toString(16);
      Cipher var2 = ФД.createNetCipherInstance(2, var6);
      Cipher var3 = ФД.createNetCipherInstance(1, var6);
      СВ var5 = new СВ(var6, var7, var1.getVerifyToken());
      this.statusMessageConsumer.accept(new йа("connect.authorizing"));
      х4.DOWNLOADER_EXECUTOR.submit(() -> {
         щЖ var5x = this.joinServer(var4);
         if (var5x != null) {
            if (this.mc.getCurrentServerData() == null || !this.mc.getCurrentServerData().isOnLAN()) {
               this.networkManager.closeChannel(var5x);
               return;
            }

            LOGGER.warn(var5x.getString());
         }

         this.statusMessageConsumer.accept(new йа("connect.encrypting"));
         this.networkManager.sendPacket(var5, var3xx -> this.networkManager.func_244777_a(var2, var3));
      });
   }

   @Override
   public я衣 getNetworkManager() {
      return this.networkManager;
   }

   @Override
   public void handleLoginSuccess(Iф var1) {
      this.statusMessageConsumer.accept(new йа("connect.joining"));
      this.gameProfile = var1.getProfile();
      this.networkManager.setConnectionState(Дш.PLAY);
      this.networkManager.setNetHandler(new Нг(this.mc, this.previousGuiScreen, this.networkManager, this.gameProfile));
   }

   private MinecraftSessionService getSessionService() {
      return this.mc.getSessionService();
   }

   @Override
   public void onDisconnect(щЖ var1) {
      if (this.previousGuiScreen != null && this.previousGuiScreen instanceof 必2) {
         this.mc.displayGuiScreen(new ШI(this.previousGuiScreen, СТ.CONNECTION_FAILED, var1));
      } else {
         this.mc.displayGuiScreen(new 6Ф(this.previousGuiScreen, СТ.CONNECTION_FAILED, var1));
      }
   }

   private щЖ joinServer(String var1) {
      this.getSessionService().joinServer(this.mc.getSession().getProfile(), this.mc.getSession().getToken(), var1);
      return null;
   }

   @Override
   public void handleEnableCompression(Ыщ var1) {
      if (!this.networkManager.isLocalChannel()) {
         this.networkManager.setCompressionThreshold(var1.getCompressionThreshold());
      }
   }

   @Override
   public void handleDisconnect(4Г var1) {
      this.networkManager.closeChannel(var1.getReason());
   }

   public static void пУ() {
      LOGGER = LogManager.getLogger();
   }

   @Override
   public void handleCustomPayloadLogin(1Й var1) {
      this.statusMessageConsumer.accept(new йа("connect.negotiating"));
      this.networkManager.sendPacket(new lБ(var1.getTransaction(), (6д)null));
   }
}
