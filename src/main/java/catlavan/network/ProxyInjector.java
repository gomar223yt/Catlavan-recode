package catlavan.network;

import S5iauy.Xe8;
import catlavan.util.BiConsumerImpl;
import java.lang.reflect.Field;
import java.net.Proxy;
import java.util.function.Supplier;
import sg.西ж;

public class ProxyInjector implements Supplier {
   static boolean initialized = true;
   static Field proxyField;
   String msgNotInitialized;
   String msgMcNull;
   String field_String;
   String msgProxyConnectionNull;
   static String msgProxyUpdated = "Система прокси успешно инициализирована";
   String msgFieldNotFound;
   static String msgInitSuccess = "proxy";
   static String field_String2 = "field_71390_s";
   static String field_String3 = "f_91062_";
   String msgSearchingField;
   String msgNoProxyField;

   public static void applyProxy() {
      if (initialized && proxyField != null) {
         西ж var0 = 西ж.getInstance();
         if (var0 == null) {
            System.err.println(msgMcNull);
         } else {
            ProxyConfig var1 = BiConsumerImpl.Ъ;
            if (var1 == null) {
               System.err.println(field_String);
            } else {
               Proxy var2 = var1.buildProxy();
               if (!proxyField.isAccessible()) {
                  proxyField.setAccessible(true);
               }

               Object var3 = proxyField.get(var0);
               proxyField.set(var0, var2);
               String var4 = var1.getStatus();
               System.out.println(Xe8.н<"makeConcatWithConstants">(var4));
               System.out.println(Xe8.т<"makeConcatWithConstants">(var3 != null ? var3.toString() : msgProxyConnectionNull));
            }
         }
      } else {
         System.err.println(msgNotInitialized);
      }
   }

   public static void initialize() {
      if (!initialized) {
         proxyField = method7020();
         if (proxyField != null) {
            proxyField.setAccessible(true);
            initialized = true;
            System.out.println(msgProxyUpdated);
            applyProxy();
         } else {
            System.err.println(msgFieldNotFound);
         }
      }
   }

   public static boolean isInitialized() {
      return initialized;
   }

   public static Proxy getCurrentProxy() {
      if (initialized && proxyField != null) {
         西ж var0 = 西ж.getInstance();
         return var0 == null ? null : (Proxy)proxyField.get(var0);
      } else {
         return null;
      }
   }

   public static void disable() {
      initialized = false;
      proxyField = null;
   }

   public static void reset() {
      initialized = false;
      proxyField = null;
   }

   private static Field method7020() {
      Class<西ж> var0 = 西ж.class;
      String[] var1 = new String[]{msgInitSuccess, field_String2, field_String3};

      for (String var5 : var1) {
         Field var6 = var0.getDeclaredField(var5);
         if (var6.getType() == Proxy.class) {
            System.out.println(Xe8.衣<"makeConcatWithConstants">(var5));
            return var6;
         }
      }

      System.out.println(msgSearchingField);
      Field[] var10 = var0.getDeclaredFields();
      Field var11 = null;
      int var12 = 0;

      for (Field var8 : var10) {
         if (var8.getType() == Proxy.class) {
            var11 = var8;
            var12++;
            System.out.println(Xe8.Р<"makeConcatWithConstants">(var8.getName()));
         }
      }

      if (var12 == 1) {
         System.out.println(Xe8.2<"makeConcatWithConstants">(var11.getName()));
         return var11;
      } else if (var12 > 1) {
         System.err.println(var12 + "");
         return var11;
      } else {
         System.err.println(msgNoProxyField);

         for (Class var14 = var0.getSuperclass(); var14 != null && var14 != Object.class; var14 = var14.getSuperclass()) {
            System.out.println(Xe8.в<"makeConcatWithConstants">(var14.getName()));

            for (Field var9 : var14.getDeclaredFields()) {
               if (var9.getType() == Proxy.class) {
                  System.out.println(Xe8.Ц<"makeConcatWithConstants">(var9.getName()));
                  return var9;
               }
            }
         }

         return null;
      }
   }

   static {
      8Ц = "Ошибка инициализации системы прокси: \u0001";
      8и = "Прокси обновлен в Minecraft: \u0001";
      8п = "Предыдущий прокси: \u0001";
      8Ь = "Нет доступа к полю proxy: \u0001";
      87 = "Ошибка обновления прокси в Minecraft: \u0001";
      8ъ = "Ошибка получения текущего прокси сервера: \u0001";
      8Я = "Найдено поле proxy с именем: \u0001";
      8П = "Найдено поле Proxy: \u0001";
      8l = "Выбран уникальный поле Proxy: \u0001";
      81 = "Найдено несколько полей Proxy (\u0001), выбираем первый";
      8щ = "Проверяем в классе: \u0001";
      8Й = "Найдено поле proxy в суперклассе: \u0001";
      8诶 = "Ошибка поиска поля proxy: \u0001";
   }
}
