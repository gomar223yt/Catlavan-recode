package catlavan.module.player;

import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.BiConsumerImpl;
import catlavan.util.McContextHolder;
import catlavan.util.SoundUtil;
import catlavan.util.StringPredicate;
import catlavan.util.Timer;
import java.util.Arrays;
import sg.Вя;
import sg.ж诶;
import sg.西ж;
import sg.诶O;

public class TpAcceptModule extends Module implements McContextHolder {
   static String serverNameFuntime = "funtime";
   String excludeChar;
   String excludePrefix;
   String excludeStart;
   String[] teleportKeywords;
   BooleanSetting field_Lsg;
   西ж mc;
   String acceptCommand;
   static String onlyFriendsNameRu = "Только друзья";
   static String onlyFriendsNameEn = "Only friends";
   boolean onlyFriendsEnabled;
   Timer targetPlayer;
   static String keywordEn1 = "has requested teleport";
   static String keywordRu1 = "просит телепортироваться";
   static String keywordRu2 = "просит к вам телепортироваться";
   static String keywordRu3 = "хочет телепортироваться к вам";

   private void checkAndNotifyFriends(String var1) {
      for (StringPredicate var3 : BiConsumerImpl.й.getList()) {
         StringBuilder var4 = new StringBuilder();
         char[] var5 = var1.toCharArray();

         for (int var6 = 0; var6 < var5.length; var6++) {
            char var7 = var5[var6];
            if (var7 == 167) {
               var6++;
            } else {
               var4.append(var7);
            }
         }

         if (var4.toString().contains(var3.getValue())) {
            this.sendTpAccept();
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof PacketEntry) {
         PacketEntry var2 = (PacketEntry)var1;
         if (var2.isReceive()) {
            Вя var4 = var2.getPacket();
            if (var4 instanceof 诶O) {
               诶O var3 = (诶O)var4;
               String var5 = ж诶.getTextWithoutFormattingCodes(var3.getChatComponent().getString());
               if (SoundUtil.isOnServer(serverNameFuntime)) {
                  if (this.containsTeleportKeyword(var5) && !var5.contains(excludeChar)) {
                     if (this.isOnlyFriendsEnabled()) {
                        this.checkAndNotifyFriends(var5);
                        return;
                     }

                     this.sendTpAccept();
                  }
               } else if (this.containsTeleportKeyword(var5) && !var5.contains(excludePrefix) && !var5.startsWith(excludeStart)) {
                  if (this.isOnlyFriendsEnabled()) {
                     this.checkAndNotifyFriends(var5);
                     return;
                  }

                  this.sendTpAccept();
               }
            }
         }
      }
   }

   private boolean containsTeleportKeyword(String var1) {
      return Arrays.stream(this.teleportKeywords).map(String::toLowerCase).anyMatch(var1::contains);
   }

   private boolean isOnlyFriendsEnabled() {
      return this.field_Lsg.getValue();
   }

   private void sendTpAccept() {
      mc.player.sendChatMessage(acceptCommand);
   }

   public TpAcceptModule() {
      this.field_Lsg = new BooleanSetting(onlyFriendsNameRu, true, onlyFriendsNameEn);
      this.onlyFriendsEnabled = false;
      this.targetPlayer = new Timer();
      this.teleportKeywords = new String[]{keywordEn1, keywordRu1, keywordRu2, keywordRu3};
      this.addSettings(new AbstractModuleSetting[]{this.field_Lsg});
   }
}
