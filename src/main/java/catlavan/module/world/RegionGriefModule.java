package catlavan.module.world;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.AutoRegionCommand;
import catlavan.util.BiConsumerImpl;
import catlavan.util.ChatMessageUtil;
import catlavan.util.IntValuePredicate;
import catlavan.util.MathUtil;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import sg.Вя;
import sg.жм;
import sg.ж诶;
import sg.п7;
import sg.西ж;
import sg.诶O;

public class RegionGriefModule extends Module implements McContextHolder {
   static ModeSetting senderModeOption;
   static ServerSocket serverSocket;
   static boolean serverRunning = false;
   static String SERVER_STOPPED_MSG = "§cСервер остановлен";
   Timer senderTimer = new Timer();
   boolean sentFirstCmd;
   西ж mc;
   String pos1Cmd;
   boolean sentSecondCmd;
   String pos2Cmd;
   boolean sentThirdCmd;
   static int receivedX = 0;
   int receivedY;
   static int receivedZ = 0;
   String SENDER_MODE_NAME;
   String SENDER_MODE_LABEL;
   String SENDER_MODE_VANILLA;
   String RECEIVER_MODE_NAME;
   String RECEIVER_MODE_LABEL;
   static ModeSetting receiverModeOption;
   String RECEIVER_MODE_SENDER;
   String RECEIVER_MODE_LABEL2;
   String RECEIVER_MODE_ENTRY;
   String CLAIM_MODE_NAME;
   String CLAIM_MODE_LABEL;
   String CLAIM_MODE_ENTRY;
   String CLAIM_MODE_REGION_KEY;
   static BindSetting claimModeOption;
   String RADIUS_SETTING_NAME;
   float RADIUS_MIN;
   float RADIUS_DEFAULT;
   float RADIUS_MAX;
   String RADIUS_LABEL;
   static FloatSliderSetting radiusSetting;
   static int senderPort = 25578;
   int receiverPort;
   int cmdStep;
   Timer receiverTimer = new Timer();
   static String DEFAULT_POS1_CMD = "1";
   static String DEFAULT_POS2_CMD = "2";
   String regionName;
   int receivedData;
   String TRIGGER_REGION_CLAIMED;
   String SENDER_HOST_CLAIM;
   String TRIGGER_REGION_OVERLAP;
   String SENDER_HOST_OVERLAP;
   String TRIGGER_NEW_OWNERS;
   String SENDER_HOST_NEW_OWNERS;
   String SENDER_HOST_SEND;
   float MAX_COORD_RANGE;
   String claimCode;

   public static void stopServer() {
      serverRunning = false;
      if (serverSocket != null && !serverSocket.isClosed()) {
         serverSocket.close();
         ChatMessageUtil.sendPrefixedMessage(SERVER_STOPPED_MSG);
      }
   }

   public static void connectAndSend(int var0) {
      if (!serverRunning) {
         new Thread(() -> {
            serverSocket = new ServerSocket(var0);
            serverRunning = true;
            ChatMessageUtil.sendPrefixedMessage(var0 + "");

            while (serverRunning) {
               Socket var1 = serverSocket.accept();
               method8645(var1);
            }

            stopServer();
         }).start();
      }
   }

   public void method8758(int var1, int var2, String var3) {
      int var6 = AutoRegionCommand.regionRadius;
      int var8 = var1 - var6;
      int var9 = var2 + var6;
      int var10 = var1 + var6;
      int var11 = var2 - var6;
      String var12 = AutoRegionCommand.playerNick;
      short var13 = 500;
      if (AutoRegionCommand.regionName == null && AutoRegionCommand.regionRadius == 0 && AutoRegionCommand.regionX == 0 && AutoRegionCommand.regionZ == 0) {
         this.senderTimer.reset();
      } else {
         if (this.senderTimer.hasElapsed((long)var13) && !this.sentFirstCmd) {
            mc.player.sendChatMessage(this.pos1Cmd + var8 + var9);
            this.sentFirstCmd = true;
         }

         if (this.senderTimer.hasElapsed((long)(var13 * 2)) && !this.sentSecondCmd) {
            mc.player.sendChatMessage(this.pos2Cmd + var10 + var11);
            this.sentSecondCmd = true;
         }

         if (this.senderTimer.hasElapsed((long)(var13 * 3)) && !this.sentThirdCmd) {
            mc.player.sendChatMessage(Xe8.ЕС<"makeConcatWithConstants">(var3));
            this.sentThirdCmd = true;
            if (AutoRegionCommand.playerNick == null) {
               AutoRegionCommand.regionName = null;
               AutoRegionCommand.regionRadius = 0;
               AutoRegionCommand.regionX = 0;
               AutoRegionCommand.regionZ = 0;
               this.toggle();
               this.senderTimer.reset();
            }
         }

         if (this.senderTimer.hasElapsed((long)(var13 * 4))) {
            mc.player.sendChatMessage(var3 + var12);
            AutoRegionCommand.regionName = null;
            AutoRegionCommand.regionRadius = 0;
            AutoRegionCommand.regionX = 0;
            AutoRegionCommand.regionZ = 0;
            AutoRegionCommand.playerNick = null;
            this.senderTimer.reset();
            this.toggle();
         }
      }
   }

   public static void method5998(String var0, int var1, int var2, int var3, int var4, String var5, int var6, int var7) {
      new Thread(() -> {
         Socket var8 = new Socket(var0, var1);
         DataOutputStream var9 = new DataOutputStream(var8.getOutputStream());
         var9.writeInt(var2);
         var9.writeInt(var3);
         var9.writeInt(var4);
         var9.writeInt(var6);
         var9.writeUTF(var5);
         var9.writeInt(var7);
         ChatMessageUtil.sendPrefixedMessage(ж诶.GREEN + "");
         var9.close();
         var8.close();
      }).start();
   }

   public static void initSettings() {
      serverRunning = false;
      receivedX = 0;
      receivedY = 0;
      receivedZ = 0;
      receiverModeOption = new ModeSetting(SENDER_MODE_NAME, SENDER_MODE_LABEL, SENDER_MODE_VANILLA, RECEIVER_MODE_NAME, RECEIVER_MODE_LABEL);
      senderModeOption = new ModeSetting(RECEIVER_MODE_SENDER, RECEIVER_MODE_LABEL2, RECEIVER_MODE_ENTRY, CLAIM_MODE_NAME, CLAIM_MODE_LABEL)
         .setVisibility(() -> receiverModeOption.getIndex() == 0);
      claimModeOption = new BindSetting(CLAIM_MODE_ENTRY, 0, CLAIM_MODE_REGION_KEY, null)
         .withSupplier(() -> senderModeOption.getIndex() == 0 && senderModeOption.getVisibility());
      radiusSetting = new FloatSliderSetting(RADIUS_SETTING_NAME, RADIUS_MIN, RADIUS_DEFAULT, RADIUS_MAX, 1.0F, RADIUS_LABEL)
         .withSupplier(() -> senderModeOption.getIndex() == 0 && senderModeOption.getVisibility());
      senderPort = 25578;
      receiverPort = 25579;
   }

   @Override
   public void onDisable() {
      stopServer();
      receivedX = 0;
      receivedZ = 0;
      this.cmdStep = 0;
   }

   public RegionGriefModule() {
      this.cmdStep = 0;
      this.sentFirstCmd = false;
      this.sentSecondCmd = false;
      this.sentThirdCmd = false;
      this.pos1Cmd = DEFAULT_POS1_CMD;
      this.pos2Cmd = DEFAULT_POS2_CMD;
      this.addSettings(new AbstractModuleSetting[]{receiverModeOption, senderModeOption, claimModeOption, radiusSetting});
   }

   private static void method8645(Socket var0) {
      DataInputStream var1 = new DataInputStream(var0.getInputStream());
      int var2 = var1.readInt();
      int var3 = var1.readInt();
      int var4 = var1.readInt();
      int var5 = var1.readInt();
      String var6 = var1.readUTF();
      int var7 = var1.readInt();
      receivedX = var2;
      receivedY = var3;
      receivedZ = var4;
      regionName = var6;
      receivedData = var5;
      if (var7 == 1) {
         ChatMessageUtil.sendPrefixedMessage(ж诶.GREEN + "");
      }

      if (var7 == 2) {
         ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
      }

      if (var7 == 3) {
         ChatMessageUtil.sendPrefixedMessage(ж诶.GREEN + "");
      }

      var1.close();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.isReceive()) {
            Вя var4 = var2.getPacket();
            if (var4 instanceof 诶O) {
               诶O var3 = (诶O)var4;
               String var15 = ж诶.getTextWithoutFormattingCodes(var3.getChatComponent().getString());
               if (var15.contains(TRIGGER_REGION_CLAIMED)) {
                  method5998(SENDER_HOST_CLAIM, senderPort, 0, 0, 0, "", 0, 1);
               }

               if (var15.contains(TRIGGER_REGION_OVERLAP)) {
                  method5998(SENDER_HOST_OVERLAP, senderPort, 0, 0, 0, "", 0, 2);
               }

               if (var15.contains(TRIGGER_NEW_OWNERS)) {
                  method5998(SENDER_HOST_NEW_OWNERS, senderPort, 0, 0, 0, "", 0, 3);
               }
            }
         }
      }

      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var9 = (IntValuePredicate)var1;
         if (var9.value == claimModeOption.getKeyCode() && claimModeOption.getVisibility()) {
            п7 var12 = mc.player;
            int var16 = (int)var12.getPosX();
            int var5 = (int)var12.getPosY();
            int var6 = (int)var12.getPosZ();
            String var7 = mc.player.getName().getString();
            if (BiConsumerImpl.й.module55.enabled) {
               var7 = BiConsumerImpl.й != null ? BiConsumerImpl.й.readLastUsername() : mc.player.getName().getString();
            }

            method5998(SENDER_HOST_SEND, receiverPort, var16, var5, var6, var7, radiusSetting.get().intValue(), 0);
         }
      }

      if (var1 instanceof жм) {
         if (receiverModeOption.getIndex() == 0) {
            if (receivedX != 0 && receivedZ != 0 && senderModeOption.getIndex() == 1) {
               String var10 = String.valueOf((int)MathUtil.method1659(0.0F, MAX_COORD_RANGE));
               int var13 = receivedData;
               int var17 = receivedX - var13;
               int var19 = receivedZ + var13;
               int var20 = receivedX + var13;
               int var21 = receivedZ - var13;
               short var8 = 500;
               if (this.receiverTimer.hasElapsed((long)var8) && this.cmdStep == -1) {
                  mc.player.sendChatMessage(Xe8.Ет<"makeConcatWithConstants">(this.claimCode));
                  this.cmdStep++;
                  this.receiverTimer.reset();
               }

               if (this.receiverTimer.hasElapsed((long)var8) && this.cmdStep == 0) {
                  mc.player.sendChatMessage(this.pos1Cmd + var17 + var19);
                  this.cmdStep++;
                  this.receiverTimer.reset();
               }

               if (this.receiverTimer.hasElapsed((long)var8) && this.cmdStep == 1) {
                  mc.player.sendChatMessage(this.pos2Cmd + var20 + var21);
                  this.cmdStep++;
                  this.receiverTimer.reset();
               }

               if (this.receiverTimer.hasElapsed((long)var8) && this.cmdStep == 2) {
                  mc.player.sendChatMessage(Xe8.Ер<"makeConcatWithConstants">(var10));
                  this.cmdStep++;
                  this.receiverTimer.reset();
                  this.claimCode = var10;
               }

               if (this.receiverTimer.hasElapsed((long)var8) && this.cmdStep == 3) {
                  mc.player.sendChatMessage(this.claimCode + regionName);
                  receivedX = 0;
                  receivedZ = 0;
                  this.cmdStep = -1;
                  this.receiverTimer.reset();
               }
            } else {
               receivedX = 0;
               receivedZ = 0;
            }
         }

         if (receiverModeOption.getIndex() == 1) {
            int var11 = AutoRegionCommand.regionX;
            int var14 = AutoRegionCommand.regionZ;
            String var18 = AutoRegionCommand.regionName;
            this.method8758(var11, var14, var18);
         }
      }
   }

   @Override
   public void onEnable() {
      super.onEnable();
      if (senderModeOption.getIndex() == 0) {
         connectAndSend(senderPort);
      } else if (senderModeOption.getIndex() == 1) {
         connectAndSend(receiverPort);
      }

      this.senderTimer.reset();
      this.sentFirstCmd = false;
      this.sentSecondCmd = false;
      this.sentThirdCmd = false;
   }

   static {
      йб = 0;
      ю弟ч = "/rg remove \u0001";
      ю弟о = "//\u0001 \u0001,0,\u0001";
      ю弟9 = "//\u0001 \u0001,0,\u0001";
      ю弟ш = "/rg claim \u0001";
      ю弟0 = "/rg addowner \u0001 \u0001";
      ю弟Д = "//\u0001 \u0001,0,\u0001";
      ю弟4 = "//\u0001 \u0001,255,\u0001";
      ю弟э = "/rg claim \u0001";
      ю弟Б = "/rg addowner \u0001 \u0001";
      ю弟В = "\u0001Запривачен регион!";
      ю弟8 = "\u0001Возле вас присутствует чужой регион!";
      ю弟弟 = "\u0001Вы добавлены в регион!";
      ю弟Ц = "\u0001Команда для региона была отправлена";
      ю弟в = "§aСервер запущен на localhost:\u0001";
   }
}
