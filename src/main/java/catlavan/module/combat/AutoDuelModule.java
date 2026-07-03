package catlavan.module.combat;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BindSetting;
import catlavan.config.ModeSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.network.PacketEntry;
import catlavan.util.IntValuePredicate;
import catlavan.util.McContextHolder;
import catlavan.util.Timer;
import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import sg.Вя;
import sg.ЙЗ;
import sg.КУ;
import sg.ММ;
import sg.ЦФ;
import sg.жм;
import sg.衣б;
import sg.西ж;
import sg.诶O;

public class AutoDuelModule extends Module implements McContextHolder {
   static String MODE_LABEL_RU = "Режим";
   static String MODE_LABEL = "Mode";
   static String MODE_BALL = "Ball";
   static String MODE_EXTRA;
   static String BIND_OFF_KEY_LABEL_RU;
   static String MODE_4;
   static String MODE_5;
   static String MODE_6;
   static String MODE_7;
   static String MODE_8;
   static String MODE_9;
   static String MODE_10;
   ModeSetting modeSetting;
   static String BIND_OFF_KEY_LABEL_RU2 = "Клавиша отключения";
   static String BIND_OFF_KEY_LABEL = "Bind off";
   BindSetting bindOffKey;
   List field_ilList;
   Timer actionTimer;
   int currentTargetIndex;
   static Pattern usernamePattern;
   西ж mc;
   long DUEL_INTERVAL_MS;
   long ACTION_DELAY_MS;
   String GUI_TITLE_KIT_SELECT;
   long KIT_CLICK_DELAY_MS;
   String GUI_TITLE_SETTINGS;
   long SETTINGS_CLICK_DELAY_MS;
   static String DETECT_KEYWORD_START = "начало";
   String DETECT_KEYWORD_THROUGH;
   String DETECT_KEYWORD_SEC;
   String USERNAME_REGEX;

   public AutoDuelModule() {
      this.modeSetting = new ModeSetting(
         MODE_LABEL_RU, MODE_LABEL, MODE_BALL, MODE_EXTRA, BIND_OFF_KEY_LABEL_RU, MODE_4, MODE_5, MODE_6, MODE_7, MODE_8, MODE_9, MODE_10
      );
      this.bindOffKey = new BindSetting(BIND_OFF_KEY_LABEL_RU2, -1, BIND_OFF_KEY_LABEL, null);
      this.field_ilList = Lists.newArrayList();
      this.actionTimer = new Timer();
      this.currentTargetIndex = 0;
      this.addSettings(new AbstractModuleSetting[]{this.modeSetting, this.bindOffKey});
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof IntValuePredicate) {
         IntValuePredicate var2 = (IntValuePredicate)var1;
         if (this.bindOffKey.getKeyCode() == var2.getValue()) {
            this.toggle();
         }
      }

      if (var1 instanceof жм) {
         List var5 = mc.player
            .connection
            .getPlayerInfoMap()
            .stream()
            .map(ЙЗ::getGameProfile)
            .<String>map(GameProfile::getName)
            .filter(var0 -> usernamePattern.matcher(var0).matches())
            .collect(Collectors.toList());
         if (this.actionTimer.hasElapsed(DUEL_INTERVAL_MS * (long)var5.size())) {
            this.field_ilList.clear();
            this.currentTargetIndex = 0;
            this.actionTimer.reset();
         }

         if (!var5.isEmpty()) {
            if (this.actionTimer.hasElapsed(ACTION_DELAY_MS)) {
               if (this.currentTargetIndex >= var5.size()) {
                  this.currentTargetIndex = 0;
               }

               String var3 = (String)var5.get(this.currentTargetIndex);
               if (!this.field_ilList.contains(var3) && !var3.equals(mc.session.getProfile().getName())) {
                  mc.player.sendChatMessage(Xe8.за<"makeConcatWithConstants">(var3));
                  this.field_ilList.add(var3);
               }

               this.currentTargetIndex++;
               this.actionTimer.reset();
            }

            КУ var4 = mc.player.openContainer;
            if (var4 instanceof ЦФ) {
               ЦФ var7 = (ЦФ)var4;
               if (mc.currentScreen.getTitle().getString().contains(GUI_TITLE_KIT_SELECT)) {
                  if (this.actionTimer.hasElapsed(KIT_CLICK_DELAY_MS)) {
                     mc.playerController.windowClick(var7.windowId, 衣б.valueOf(this.modeSetting.getValue()).ordinal(), 0, ММ.QUICK_MOVE, mc.player);
                     this.actionTimer.reset();
                  }
               } else if (mc.currentScreen.getTitle().getString().contains(GUI_TITLE_SETTINGS) && this.actionTimer.hasElapsed(SETTINGS_CLICK_DELAY_MS)) {
                  mc.playerController.windowClick(var7.windowId, 0, 0, ММ.QUICK_MOVE, mc.player);
                  this.actionTimer.reset();
               }
            }
         }
      }

      if (var1 instanceof PacketEntry) {
         PacketEntry var6 = (PacketEntry)var1;
         Вя var9 = var6.getPacket();
         if (var9 instanceof 诶O) {
            诶O var8 = (诶O)var9;
            String var10 = var8.getChatComponent().getString().toLowerCase();
            if (var10.contains(DETECT_KEYWORD_START) && var10.contains(DETECT_KEYWORD_THROUGH) && var10.contains(DETECT_KEYWORD_SEC) || var10.isEmpty()) {
               this.toggle();
            }
         }
      }
   }

   public static void compileUsernamePattern() {
      usernamePattern = Pattern.compile(USERNAME_REGEX);
   }

   static {
      ге = "/duel \u0001";
   }
}
