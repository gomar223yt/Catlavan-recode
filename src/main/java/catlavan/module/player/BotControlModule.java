package catlavan.module.player;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.BooleanSetting;
import catlavan.config.FloatSliderSetting;
import catlavan.config.MultiBoxSetting;
import catlavan.config.StringSetting;
import catlavan.event.Event;
import catlavan.event.PacketEvent;
import catlavan.module.Module;
import catlavan.util.BiConsumerImpl;
import catlavan.util.BotManager;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import sg.Iн;
import sg.Ас;
import sg.ПВ;
import sg.аЖ;
import sg.аЮ;
import sg.жм;
import sg.зР;
import sg.мО;

public class BotControlModule extends Module implements McContextHolder {
   Object fileLock;
   String dateTimePattern;
   DateTimeFormatter dateFormatter;
   MultiBoxSetting displayModeSetting;
   static String DISPLAY_RU = "Отображать";
   static String DISPLAY_EN = "Display";
   static String CHAT_OPTION;
   static String BOSS_BAR_OPTION = "Chat";
   static String CHAT_OPT_KEY;
   static String BOSS_BAR_OPT_KEY = "BossBar";
   static String ALLOW_BOTS_MOVE_RU = "Позволять ботам двигаться";
   static String ALLOW_BOTS_MOVE_EN = "Allow bots to move";
   BooleanSetting allowBotsMoveSetting;
   static String BOT_NAME_RU = "Ник бота";
   static String BOT_NAME_DEFAULT = "Rickstone";
   static String BOT_NAME_EN = "Bot name";
   StringSetting botNameInput;
   static String DELAY_RU = "Задержка сек";
   static float DELAY_MIN = 8.0F;
   static float DELAY_STEP = 3.0F;
   static float DELAY_MAX = 60.0F;
   static String DELAY_EN = "Delay sec";
   FloatSliderSetting delaySecSetting;
   static String RESOURCE_SPOOFER_RU = "Спуфер ресурспака";
   static String RESOURCE_SPOOFER_EN = "Resource pack spoofer";
   BooleanSetting resourceSpooferToggle;
   static String BOTS_PASSWORD_RU = "Пароль ботов";
   static String BOTS_PASSWORD_DEFAULT = "Rick123";
   static String BOTS_PASSWORD_EN = "Bots password";
   StringSetting botsPasswordInput;
   static String CLOSE_RW_MENU_RU = "Закрывать меню RW";
   static String CLOSE_RW_MENU_EN = "Close RW menu";
   BooleanSetting closeRwMenuToggle;
   static String SWITCH_SCREEN_RU = "Переключать экран";
   static String SWITCH_SCREEN_EN = "Switch screen";
   BooleanSetting switchScreenToggle;
   int tickCountdown;
   String LOG_FORMAT;
   String LOG_DIR;
   String LOG_FILE;
   String BOSSBAR_TRIGGER_TEXT;
   String BOT_SAVED_SYMBOLS_MSG;
   String CLOSING_WINDOW_MSG;

   public static void initStatic() {
      fileLock = new Object();
      dateFormatter = DateTimeFormatter.ofPattern(dateTimePattern);
   }

   public MultiBoxSetting getDisplaySetting() {
      return this.displayModeSetting;
   }

   public BotControlModule() {
      this.displayModeSetting = new MultiBoxSetting(
         DISPLAY_RU, DISPLAY_EN, new BooleanSetting(CHAT_OPTION, true, BOSS_BAR_OPTION), new BooleanSetting(CHAT_OPT_KEY, false, BOSS_BAR_OPT_KEY)
      );
      this.allowBotsMoveSetting = new BooleanSetting(ALLOW_BOTS_MOVE_RU, true, ALLOW_BOTS_MOVE_EN);
      this.botNameInput = new StringSetting(BOT_NAME_RU, BOT_NAME_DEFAULT, BOT_NAME_EN);
      this.delaySecSetting = new FloatSliderSetting(DELAY_RU, DELAY_MIN, DELAY_STEP, DELAY_MAX, 1.0F, DELAY_EN);
      this.resourceSpooferToggle = new BooleanSetting(RESOURCE_SPOOFER_RU, true, RESOURCE_SPOOFER_EN);
      this.botsPasswordInput = new StringSetting(BOTS_PASSWORD_RU, BOTS_PASSWORD_DEFAULT, BOTS_PASSWORD_EN);
      this.closeRwMenuToggle = new BooleanSetting(CLOSE_RW_MENU_RU, true, CLOSE_RW_MENU_EN);
      this.switchScreenToggle = new BooleanSetting(SWITCH_SCREEN_RU, true, SWITCH_SCREEN_EN);
      this.tickCountdown = -1;
      this.addSettings(
         new AbstractModuleSetting[]{
            this.displayModeSetting,
            this.allowBotsMoveSetting,
            this.resourceSpooferToggle,
            this.botNameInput,
            this.botsPasswordInput,
            this.delaySecSetting,
            this.closeRwMenuToggle,
            this.switchScreenToggle
         }
      );
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void logBotConnection(String var1, String var2) {
      if (var1 != null && !var1.isEmpty() && var2 != null && !var2.isEmpty()) {
         String var3 = LocalDateTime.now().format(dateFormatter);
         String var4 = String.format(LOG_FORMAT, var3, var1, var2);
         Path var5 = Path.of(LOG_DIR);
         Path var6 = var5.resolve(LOG_FILE);
         Object var7 = fileLock;
         synchronized (fileLock){} // $VF: monitorenter 
         if (!Files.exists(var5)) {
            Files.createDirectories(var5);
         }

         Files.write(var6, var4.getBytes(StandardCharsets.UTF_8), StandardOpenOption.CREATE, StandardOpenOption.APPEND);
         // $VF: monitorexit
      }
   }

   public static boolean isChatEnabled() {
      BotControlModule var0 = method4044();
      return var0 == null || var0.allowBotsMoveSetting.getValue();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
         BotManager.setMasterName(this.getBotName());
         if (this.tickCountdown > 0) {
            this.tickCountdown--;
         } else if (this.tickCountdown == 0) {
            this.tickCountdown = -1;

            for (Iн var3 : BotManager.botList) {
               if (var3 != null && var3.й != null) {
                  var3.3(var3.й);
               }
            }
         }
      }

      if (var1 instanceof PacketEvent) {
         this.handleTitleEvent((PacketEvent)var1);
      }
   }

   public boolean isDisplayEnabled() {
      return this.isEnabled();
   }

   public String getBotName() {
      return this.botsPasswordInput.getValue();
   }

   public static BotControlModule method4044() {
      return BiConsumerImpl.й == null ? null : BiConsumerImpl.й.module80;
   }

   public static boolean isBotsPasswordEnabled() {
      BotControlModule var0 = method4044();
      return var0 == null || !var0.isDisplayEnabled() || var0.switchScreenToggle.getValue();
   }

   public String getDisplayedBotName() {
      String var1 = this.botNameInput.getValue();
      return var1 != null && !var1.trim().isEmpty() ? var1 : BOSSBAR_TRIGGER_TEXT;
   }

   @Override
   protected void onDisable() {
      if (!BotManager.botList.isEmpty()) {
         мО.Ът();
      }

      super.onDisable();
   }

   public int getDelaySec() {
      int var1 = this.delaySecSetting.get().intValue();
      if (var1 < 3) {
         var1 = 3;
      }

      if (var1 > 20) {
         var1 = 20;
      }

      return var1;
   }

   private void handleTitleEvent(PacketEvent var1) {
      if (var1.getPacket() instanceof зР || var1.getPacket() instanceof аЮ) {
         this.tickCountdown = 20;
      }

      if (this.closeRwMenuToggle.getValue() && var1.getPacket() instanceof ПВ) {
         ПВ var2 = (ПВ)var1.getPacket();
         if (var2.getTitle().getString().contains(BOT_SAVED_SYMBOLS_MSG)) {
            for (Iн var4 : BotManager.botList) {
               if (var4.я != null && var4.я.ticksExisted < 200) {
                  ChatMessageUtil.sendRawComponent(new аЖ(Xe8.а<"makeConcatWithConstants">(var4.я.getName().getString())));
                  var4.я.Ъ.Ц(new Ас(var2.getWindowId()));
               }
            }

            ChatMessageUtil.sendRawComponent(new аЖ(CLOSING_WINDOW_MSG));
            var1.setCancelled(true);
         }
      }
   }

   static {
      ЯП = "спарсил символы для \u0001";
   }
}
