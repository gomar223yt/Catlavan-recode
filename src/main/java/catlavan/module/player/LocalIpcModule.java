package catlavan.module.player;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.gui.hud.DraggableHudElement;
import catlavan.module.Module;
import catlavan.module.combat.KillAuraModule;
import catlavan.module.combat.TargetComparator;
import catlavan.render.RenderUtil;
import catlavan.util.ChatMessageUtil;
import catlavan.util.ClientInitializer;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import java.awt.Color;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import sg.2У;
import sg.ЦФ;
import sg.до;
import sg.жм;
import sg.кШ;
import sg.мЕ;
import sg.ск;
import sg.ф9;
import sg.西ж;

public class LocalIpcModule extends Module implements McContextHolder {
   static String receivedCommandString = "";
   static String receivedArgString = "";
   static ModeSetting modeOption;
   static int serverPort = 25580;
   static int clientPort = 25581;
   static ServerSocket serverSocket;
   static boolean serverRunning = true;
   static String serverStoppedMessage = "§cСервер остановлен";
   String delimiter;
   double itemsPerRow;
   DraggableHudElement positionComponent;
   float slotWidth;
   float slotHeight;
   float slotPadding;
   float cornerRadius;
   String itemSeparator;
   float itemOffsetX;
   float itemOffsetY;
   float itemScale;
   String localIpSend;
   static String localIpListen = "127.0.0.1";
   Timer field_Lsg;
   long sendIntervalMs;
   String lastSentCommand;
   static 西ж mc;
   String keyValueSeparator;
   String itemEntrySeparator;
   String invSendIp;
   String noContainerIp;
   String modeOptionName1;
   String modeOptionName2;
   String modeOptionName3;
   String disconnectSendIp;
   String connectSendIp;
   int selectedSlotIndex;
   boolean hasPendingTarget;
   Timer tickTimer;
   static String playerNameForInvsee;
   static float guiScaleX = 40.0F;
   static float guiScaleY = 5.0F;
   static String onDisconnectIp = "127.0.0.1";
   static String onConnectIp = "127.0.0.1";

   public static void receiveSocketData(Socket var0) {
      DataInputStream var1 = new DataInputStream(var0.getInputStream());
      String var2 = var1.readUTF();
      String var3 = var1.readUTF();
      receivedCommandString = var2;
      receivedArgString = var3;
      var1.close();
   }

   @Override
   public void onEnable() {
      if (modeOption.getIndex() == 0) {
         method5936(serverPort);
      } else if (modeOption.getIndex() == 1) {
         method5936(clientPort);
      }
   }

   public static void stopServer() {
      serverRunning = false;
      if (serverSocket != null && !serverSocket.isClosed()) {
         serverSocket.close();
         ChatMessageUtil.sendPrefixedMessage(serverStoppedMessage);
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof TargetComparator) {
         TargetComparator var2 = (TargetComparator)var1;
         if (modeOption.getIndex() == 0 && receivedArgString != null && !receivedArgString.isEmpty()) {
            String[] var3 = receivedArgString.split(delimiter);
            byte var4 = 9;
            int var5 = (int)Math.ceil((double)var3.length / itemsPerRow);
            float var6 = this.positionComponent.getY();
            float var7 = this.positionComponent.getSavedHeight();
            float var8 = slotWidth;
            float var9 = slotHeight;
            float var10 = slotPadding;
            float var11 = 2.0F;
            float var12 = var8 * (float)var4 + var10 * 2.0F;
            float var13 = var9 * (float)var5 + var11 * 2.0F;
            float var14 = var6;
            float var16 = var6;
            float var17 = var7;
            RenderUtil.drawSimpleRoundedRect(var6 - var10, var7 - var11, var12, var13, cornerRadius, new Color(0, 0, 0, 195).getRGB());
            int var18 = 0;

            for (int var19 = 0; var19 < var3.length; var19++) {
               мЕ var20 = мЕ.EMPTY;
               String var21 = var3[var19];
               if (!var21.isEmpty()) {
                  String[] var22 = var21.split(itemSeparator);
                  if (var22.length >= 3) {
                     String var23 = var22[0] + var22[1];
                     int var24 = 0;
                     var24 = Integer.parseInt(var22[2]);
                     ф9 var25 = (ф9)2У.ITEM.getOrDefault(new до(var23));
                     var20 = new мЕ(var25, var24);
                  }
               }

               кШ.О(var20, var16 + itemOffsetX, var17 + itemOffsetY, true, true, itemScale);
               var18++;
               var16 += var8;
               if (var18 == var4) {
                  var18 = 0;
                  var16 = var14;
                  var17 += var9;
               }
            }

            this.positionComponent.setWidth(var12);
            this.positionComponent.setY(var13);
         }
      }

      if (var1 instanceof жм) {
         if (modeOption.getIndex() == 0) {
            if (KillAuraModule.target != null) {
               ск var27 = KillAuraModule.target;
               String var29 = var27.getName().getString();
               sendDataAsync(localIpSend, clientPort, var29, "");
            } else {
               sendDataAsync(localIpListen, clientPort, "", "");
            }
         } else if (modeOption.getIndex() == 1) {
            if (receivedCommandString != null
               && !receivedCommandString.equals("")
               && field_Lsg.hasElapsed(sendIntervalMs)
               && (!receivedCommandString.equals(lastSentCommand) || !(mc.player.openContainer instanceof ЦФ) || lastSentCommand.equals(""))) {
               mc.player.sendChatMessage(Xe8.Ю<"makeConcatWithConstants">(receivedCommandString));
               lastSentCommand = receivedCommandString;
               field_Lsg.reset();
            }

            if (mc.player.openContainer instanceof ЦФ) {
               ЦФ var28 = (ЦФ)mc.player.openContainer;
               StringBuilder var30 = new StringBuilder();
               int var31 = var28.inventorySlots.size();
               int var32 = var31 > 36 ? var31 - 36 : var31;

               for (int var33 = 0; var33 < var32; var33++) {
                  мЕ var35 = var28.getSlot(var33).getStack();
                  String var36 = 2У.ITEM.getKey(var35.getItem()).toString();
                  int var37 = var35.getCount();
                  var30.append(var36).append(keyValueSeparator).append(var37).append(itemEntrySeparator);
               }

               String var34 = var30.toString();
               sendDataAsync(invSendIp, serverPort, "", var34);
            } else {
               sendDataAsync(noContainerIp, serverPort, "", "");
            }
         }
      }
   }

   public static void initFields() {
      modeOption = new ModeSetting(modeOptionName1, modeOptionName2, modeOptionName3, disconnectSendIp, connectSendIp);
      selectedSlotIndex = -1;
      hasPendingTarget = false;
      serverPort = 25580;
      clientPort = 25581;
      receivedCommandString = null;
      lastSentCommand = "";
      receivedArgString = null;
      field_Lsg = new Timer();
      serverRunning = false;
      tickTimer = new Timer();
   }

   public static void sendDataAsync(String var0, int var1, String var2, String var3) {
      new Thread(() -> {
         Socket var4 = new Socket(var0, var1);
         DataOutputStream var5 = new DataOutputStream(var4.getOutputStream());
         var5.writeUTF(var2);
         var5.writeUTF(var3);
         var5.close();
         var4.close();
      }).start();
   }

   public LocalIpcModule() {
      this.positionComponent = ClientInitializer.registerHudElement(
         this, playerNameForInvsee, (float)mc.getMainWindow().scaledWidth() / guiScaleX, (float)mc.getMainWindow().scaledHeight() / guiScaleY
      );
      this.addSettings(new AbstractModuleSetting[]{modeOption});
   }

   public static void method5936(int var0) {
      if (!serverRunning) {
         new Thread(() -> {
            serverSocket = new ServerSocket(var0);
            serverRunning = true;
            ChatMessageUtil.sendPrefixedMessage(var0 + "");

            while (serverRunning) {
               Socket var1 = serverSocket.accept();
               receiveSocketData(var1);
            }

            stopServer();
         }).start();
      }
   }

   @Override
   public void onDisable() {
      sendDataAsync(onDisconnectIp, clientPort, "", "");
      sendDataAsync(onConnectIp, serverPort, "", "");
      receivedCommandString = null;
      stopServer();
   }

   static {
      Ыэ = "\u0001:\u0001";
      Ыв = "/invsee \u0001";
      Ыъ = "§aСервер запущен на localhost:\u0001";
   }
}
