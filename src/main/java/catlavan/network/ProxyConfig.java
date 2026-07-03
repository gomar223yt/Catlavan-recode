package catlavan.network;

import S5iauy.Xe8;
import java.lang.constant.Constable;
import java.net.Authenticator;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.Proxy.Type;
import java.util.prefs.Preferences;
import sg.Н9;
import sg.ЩЖ;
import sg.ио;

public class ProxyConfig implements Constable, Comparable {
   String username;
   ио proxyType = ио.DIRECT;
   String host = "";
   int port = 0;
   String password;
   boolean enabled;
   String lastError;
   static String NOT_USING_PROXY_MSG = "Не используется прокси";
   String NO_HOST_OR_PORT_MSG;
   static String LOAD_PREFS_KEY = "wtf/expensive/proxy";
   static String PREF_TYPE_KEY = "proxyType";
   static String PREF_HOST_KEY = "host";
   static String PREF_PORT_KEY = "port";
   static String PREF_USERNAME_KEY = "username";
   static String PREF_PASSWORD_KEY = "password";
   static String PREF_ENABLED_KEY = "enabled";
   String SAVE_PREFS_KEY;
   String SAVE_TYPE_KEY;
   String SAVE_HOST_KEY;
   String SAVE_PORT_KEY;
   String SAVE_USERNAME_KEY;
   String SAVE_PASSWORD_KEY;
   String SAVE_ENABLED_KEY;
   String SAVE_ERROR_MSG;
   ЩЖ authenticator;
   String NO_HOST_MSG;
   int MAX_PORT;
   String INVALID_PORT_MSG;
   String MISSING_PASSWORD_MSG;
   String SOCKS4_NO_AUTH_MSG;
   String TEST_NO_HOST_PORT_MSG;
   String PROXY_CREATE_FAIL_MSG;
   String TEST_URL;
   String USER_AGENT_HEADER;
   String USER_AGENT_VALUE;
   String CONNECT_FAIL_MSG;
   String TIMEOUT_MSG;
   String HTTP_407_CODE;
   String AUTH_KEYWORD;
   String UNAUTHORIZED_KEYWORD;
   String AUTH_ERROR_MSG;
   String CONNECTION_REFUSED_KEYWORD;
   String CONNECTION_REFUSED_MSG;
   String SOCKS_USERNAME_PROP;
   String SOCKS_PASSWORD_PROP;
   String SOCKS_USERNAME_CLEAR_PROP;
   String SOCKS_PASSWORD_CLEAR_PROP;

   public String getUsername() {
      return this.username;
   }

   public void reset() {
      this.proxyType = ио.DIRECT;
      this.host = "";
      this.port = 0;
      this.username = "";
      this.password = "";
      this.enabled = false;
      this.lastError = null;
      this.clearProxy();
      this.savePreferences();
   }

   public String getLastError() {
      return this.lastError;
   }

   public void setUsername(String var1) {
      this.username = var1;
   }

   public String getStatus() {
      if (this.proxyType == ио.DIRECT || !this.enabled) {
         return NOT_USING_PROXY_MSG;
      } else {
         return !this.host.isEmpty() && this.port > 0 ? this.proxyType.мж() + this.host + this.port : NO_HOST_OR_PORT_MSG;
      }
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1 && this.proxyType != ио.DIRECT;
      if (this.enabled) {
         this.applyAuthenticator();
      } else {
         this.clearProxy();
      }

      this.savePreferences();
   }

   private void loadPreferences() {
      Preferences var1 = Preferences.userRoot().node(LOAD_PREFS_KEY);
      String var2 = var1.get(PREF_TYPE_KEY, ио.DIRECT.name());
      this.proxyType = ио.valueOf(var2);
      this.host = var1.get(PREF_HOST_KEY, "");
      this.port = var1.getInt(PREF_PORT_KEY, 0);
      this.username = var1.get(PREF_USERNAME_KEY, "");
      this.password = var1.get(PREF_PASSWORD_KEY, "");
      this.enabled = var1.getBoolean(PREF_ENABLED_KEY, false) && this.proxyType != ио.DIRECT;
      if (!this.isValid()) {
         System.err.println(Xe8.Г<"makeConcatWithConstants">(this.lastError));
         this.reset();
      } else {
         if (this.enabled) {
            this.applyAuthenticator();
         }
      }
   }

   private void savePreferences() {
      Preferences var1 = Preferences.userRoot().node(SAVE_PREFS_KEY);
      var1.put(SAVE_TYPE_KEY, this.proxyType.name());
      var1.put(SAVE_HOST_KEY, this.host);
      var1.putInt(SAVE_PORT_KEY, this.port);
      var1.put(SAVE_USERNAME_KEY, this.username);
      var1.put(SAVE_PASSWORD_KEY, this.password);
      var1.putBoolean(SAVE_ENABLED_KEY, this.enabled);
      var1.flush();
   }

   public String getHost() {
      return this.host;
   }

   public void setPassword(String var1) {
      this.password = var1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public static void clearAuthenticator() {
      authenticator = null;
   }

   public void setPort(int var1) {
      this.port = var1;
   }

   public boolean isValid() {
      if (this.proxyType == ио.DIRECT) {
         return true;
      } else if (this.host == null || this.host.trim().isEmpty()) {
         this.lastError = NO_HOST_MSG;
         return false;
      } else if (this.port > 0 && this.port <= MAX_PORT) {
         if (this.proxyType.46()) {
            if (!this.username.isEmpty() && this.password.isEmpty()) {
               this.lastError = MISSING_PASSWORD_MSG;
               return false;
            }
         } else if (this.proxyType == ио.SOCKS4 && (!this.username.isEmpty() || !this.password.isEmpty())) {
            this.lastError = SOCKS4_NO_AUTH_MSG;
            return false;
         }

         return true;
      } else {
         this.lastError = INVALID_PORT_MSG;
         return false;
      }
   }

   public boolean testConnection() {
      if (this.proxyType == ио.DIRECT) {
         return true;
      } else if (!this.host.isEmpty() && this.port > 0) {
         this.applyAuthenticator();
         Proxy var1 = this.buildProxy();
         if (var1 == Proxy.NO_PROXY) {
            this.lastError = PROXY_CREATE_FAIL_MSG;
            return false;
         } else {
            URL var2 = new URL(TEST_URL);
            URLConnection var3 = var2.openConnection(var1);
            var3.setConnectTimeout(10000);
            var3.setReadTimeout(10000);
            if (this.proxyType == ио.HTTP) {
               var3.setRequestProperty(USER_AGENT_HEADER, USER_AGENT_VALUE);
            }

            var3.connect();
            var3.getInputStream().close();
            this.lastError = null;
            return true;
         }
      } else {
         this.lastError = TEST_NO_HOST_PORT_MSG;
         return false;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Proxy buildProxy() {
      if (this.enabled && this.proxyType != ио.DIRECT && !this.host.isEmpty() && this.port > 0) {
         InetSocketAddress var1 = new InetSocketAddress(this.host, this.port);
         Proxy var10000;
         switch (Н9.Й[this.proxyType.ordinal()]) {
            case 1:
               var10000 = new Proxy(Type.HTTP, var1);
               break;
            case 2:
            case 3:
               var10000 = new Proxy(Type.SOCKS, var1);
               break;
            default:
               var10000 = Proxy.NO_PROXY;
         }

         return var10000;
      } else {
         return Proxy.NO_PROXY;
      }
   }

   public ProxyConfig() {
      this.username = "";
      this.password = "";
      this.enabled = false;
      this.lastError = null;
      this.loadPreferences();
   }

   public boolean configure(ио var1, String var2, int var3, String var4, String var5) {
      this.proxyType = var1;
      this.host = var2 != null ? var2.trim() : "";
      this.port = var3;
      this.username = var4 != null ? var4.trim() : "";
      this.password = var5 != null ? var5.trim() : "";
      this.lastError = null;
      if (var1 == ио.DIRECT) {
         this.enabled = false;
         this.clearProxy();
      } else {
         this.enabled = true;
         this.applyAuthenticator();
      }

      this.savePreferences();
      return true;
   }

   private void applyAuthenticator() {
      this.clearProxy();
      if (this.hasCredentials()) {
         if (this.proxyType == ио.SOCKS4 || this.proxyType == ио.SOCKS5) {
            System.setProperty(SOCKS_USERNAME_PROP, this.username);
            System.setProperty(SOCKS_PASSWORD_PROP, this.password);
         } else if (this.proxyType == ио.HTTP) {
            if (authenticator == null) {
               authenticator = new ЩЖ();
               Authenticator.setDefault(authenticator);
            }

            authenticator.7(this.username, this.password);
         }
      }
   }

   public ио getProxyType() {
      return this.proxyType;
   }

   public void setHost(String var1) {
      this.host = var1;
   }

   private void clearProxy() {
      System.clearProperty(SOCKS_USERNAME_CLEAR_PROP);
      System.clearProperty(SOCKS_PASSWORD_CLEAR_PROP);
      if (authenticator != null) {
         authenticator.МЮ();
      }
   }

   public String getPassword() {
      return this.password;
   }

   private boolean hasCredentials() {
      return this.proxyType.46() && !this.username.isEmpty() && !this.password.isEmpty();
   }

   public int getPort() {
      return this.port;
   }

   static {
      弟Х = "Ошибка настройки прокси: \u0001";
      弟р = "Ошибка создания прокси: \u0001";
      弟_ = "Ошибка настройки системных свойств: \u0001";
      бК = "Ошибка тестирования: \u0001";
      бт = "Ошибка тестирования: \u0001";
      б衣 = "\u0001\u0001:\u0001";
      б弟 = "Ошибка сохранения настроек: \u0001";
      бх = "Неизвестный тип прокси: \u0001";
      б7 = "Недействительные настройки: \u0001";
      бъ = "Ошибка загрузки настроек: \u0001";
   }
}
