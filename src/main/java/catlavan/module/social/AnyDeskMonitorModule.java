package catlavan.module.social;

import S5iauy.Xe8;
import catlavan.config.AbstractModuleSetting;
import catlavan.config.ButtonSetting;
import catlavan.event.Event;
import catlavan.module.Module;
import catlavan.util.ChatMessageUtil;
import catlavan.util.McContextHolder;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Date;
import java.util.HashSet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import sg.жм;
import sg.ж诶;

public class AnyDeskMonitorModule extends Module implements McContextHolder {
   static String MSG_CONNECTION_DETECTED = "\n[===] Обнаружено AnyDesk подключение";
   static String TAB_TITLE = "Инструкция";
   static String TAB_DESCRIPTION = "Description";
   ButtonSetting settingsTab = new ButtonSetting(TAB_TITLE, TAB_DESCRIPTION, this::startMonitoring);
   static String DEFAULT_PROCESS_NAME = "AnyDesk.exe";
   String currentProcessName = DEFAULT_PROCESS_NAME;
   boolean running = false;
   long lastAlertTime = 0L;
   static long ALERT_COOLDOWN_MS = 60000L;
   long alertCooldown = ALERT_COOLDOWN_MS;
   boolean connectionActive = false;
   String MSG_CALL_WARNING;
   String MSG_ENTER_IP_STRESS;
   String MSG_WORKAROUND_HINT;
   static String MSG_MONITORING_START = "\n[===] Запуск мониторинга AnyDesk";
   static String MSG_MONITORING_ENABLED = "[+] Мониторинг AnyDesk соединений активирован";
   static String MSG_CHECK_STARTED = "[!] Проверка на наличие модераторских подключений запущена";
   static String MSG_MONITORING_ACTIVE = "[===] Мониторинг активен\n";
   ScheduledExecutorService scheduler;
   static long POLL_INTERVAL_SECONDS = 10L;
   static String MSG_MONITORING_STOP = "443";
   static String MSG_MONITORING_DISABLED = "80";
   static String MSG_MONITORING_INACTIVE = "7070";
   static String NETSTAT_CMD = "\n[===] Остановка мониторинга AnyDesk";
   static String TCP_FILTER = "[+] Мониторинг AnyDesk соединений деактивирован";
   static String WHITESPACE_REGEX = "[===] Мониторинг остановлен\n";
   static String PROCESS_NAME_FILTER = "AnyDesk.exe";
   static String PORT_SEPARATOR = "0.0.0.0";
   static String FORMAT_IP_PORT = "127.0.0.1";
   static String TASKLIST_CMD = "::";
   static String ANYDESK_PROCESS = "[";
   String lastSeenConnection;
   static long REPEAT_ALERT_COOLDOWN_MS = 60000L;
   String lastRemoteIp;
   String lastRemotePort;
   static String EXCLUDED_ADDR_ZERO = "netstat -a -n -o";
   static String EXCLUDED_LOOPBACK = "  TCP";
   static String EXCLUDED_IPV6 = "\\s+";
   static String EXCLUDED_BRACKET = ":";
   String MSG_CONNECTION_DISCONNECTED;
   String MSG_MODERATOR_DISCONNECTED;
   String MSG_MONITORING_CONTINUES;

   private void sendConnectionAlert(String var1, String var2) {
      ChatMessageUtil.sendPrefixedMessage(MSG_CONNECTION_DETECTED);
      ChatMessageUtil.sendPrefixedMessage(Xe8.фе<"makeConcatWithConstants">(var1));
      ChatMessageUtil.sendPrefixedMessage(Xe8.фК<"makeConcatWithConstants">(var2));
   }

   public AnyDeskMonitorModule() {
      this.addSettings(new AbstractModuleSetting[]{this.settingsTab});
   }

   public void startMonitoring() {
      ChatMessageUtil.sendPrefixedMessage(MSG_CALL_WARNING);
      ChatMessageUtil.sendPrefixedMessage(MSG_ENTER_IP_STRESS);
      ChatMessageUtil.sendPrefixedMessage(ж诶.RED + "");
      ChatMessageUtil.sendPrefixedMessage(MSG_WORKAROUND_HINT);
   }

   @Override
   public void onEnable() {
      if (!this.running) {
         this.resetConnectionState();
         this.running = true;
         ChatMessageUtil.sendPrefixedMessage(MSG_MONITORING_START);
         ChatMessageUtil.sendPrefixedMessage(MSG_MONITORING_ENABLED);
         ChatMessageUtil.sendPrefixedMessage(MSG_CHECK_STARTED);
         ChatMessageUtil.sendPrefixedMessage(MSG_MONITORING_ACTIVE);
         this.scheduler = Executors.newSingleThreadScheduledExecutor();
         this.scheduler.scheduleAtFixedRate(this::pollNetstat, 0L, POLL_INTERVAL_SECONDS, TimeUnit.SECONDS);
      }
   }

   private boolean isCommonPort(String var1) {
      return var1.equals(MSG_MONITORING_STOP) || var1.equals(MSG_MONITORING_DISABLED) || var1.equals(MSG_MONITORING_INACTIVE);
   }

   public void onEnable2() {
      this.onEnable();
   }

   public void stopMonitoring() {
      if (this.running) {
         this.scheduler.shutdownNow();
         this.running = false;
         this.resetConnectionState();
         ChatMessageUtil.sendPrefixedMessage(NETSTAT_CMD);
         ChatMessageUtil.sendPrefixedMessage(TCP_FILTER);
         ChatMessageUtil.sendPrefixedMessage(WHITESPACE_REGEX);
      }
   }

   private boolean checkProcessByPid(String var1) {
      Process var2 = Runtime.getRuntime().exec(Xe8.фс<"makeConcatWithConstants">(var1));
      BufferedReader var3 = new BufferedReader(new InputStreamReader(var2.getInputStream()));

      String var4;
      while ((var4 = var3.readLine()) != null) {
         if (var4.contains(PROCESS_NAME_FILTER)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof жм) {
      }
   }

   private boolean isExcludedAddress(String var1) {
      return var1.startsWith(PORT_SEPARATOR) || var1.startsWith(FORMAT_IP_PORT) || var1.contains(TASKLIST_CMD) || var1.contains(ANYDESK_PROCESS);
   }

   private void handleNewConnection(String var1, String var2, String var3) {
      long var4 = new Date().getTime();
      boolean var6 = !var1.equals(this.lastSeenConnection);
      boolean var7 = var4 - this.lastAlertTime > REPEAT_ALERT_COOLDOWN_MS;
      if (var6 && var7) {
         this.lastRemoteIp = var2;
         this.lastRemotePort = var3;
         this.lastAlertTime = var4;
         this.lastSeenConnection = var1;
         this.sendConnectionAlert(var2, var3);
      }
   }

   private void pollNetstat() {
      Process var1 = Runtime.getRuntime().exec(EXCLUDED_ADDR_ZERO);
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var1.getInputStream()));
      boolean var3 = false;
      HashSet var4 = new HashSet();

      String var5;
      while ((var5 = var2.readLine()) != null) {
         if (var5.startsWith(EXCLUDED_LOOPBACK)) {
            String[] var6 = var5.trim().split(EXCLUDED_IPV6);
            if (var6.length >= 5) {
               String var7 = var6[2];
               String var8 = var6[4];
               if (this.checkProcessByPid(var8) && !this.isExcludedAddress(var7)) {
                  String[] var9 = var7.split(EXCLUDED_BRACKET);
                  if (var9.length == 2) {
                     String var10 = var9[0];
                     String var11 = var9[1];
                     if (!this.isCommonPort(var11)) {
                        String var12 = var10 + var11;
                        var4.add(var12);
                        var3 = true;
                        this.handleNewConnection(var12, var10, var11);
                     }
                  }
               }
            }
         }
      }

      this.updateConnectionState(var3);
   }

   @Override
   public void onDisable() {
      this.stopMonitoring();
   }

   private void updateConnectionState(boolean var1) {
      if (!var1 && this.connectionActive) {
         this.connectionActive = false;
         this.lastSeenConnection = null;
         ChatMessageUtil.sendPrefixedMessage(MSG_CONNECTION_DISCONNECTED);
         ChatMessageUtil.sendPrefixedMessage(MSG_MODERATOR_DISCONNECTED);
         ChatMessageUtil.sendPrefixedMessage(MSG_MONITORING_CONTINUES);
      } else if (var1) {
         this.connectionActive = true;
      }
   }

   private void resetConnectionState() {
      this.lastRemoteIp = null;
      this.lastRemotePort = null;
      this.lastAlertTime = 0L;
      this.connectionActive = false;
      this.lastSeenConnection = null;
   }

   static {
      юЪ诶 = "\u0001Некоторые модераторы используют обход";
      юЪШ = "\u0001:\u0001";
      юЪЗ = "tasklist /FI \"PID eq \u0001\" /FO CSV";
      юЪН = "[!]: \u0001";
      юЪ_ = "[!]: \u0001";
   }
}
