package catlavan.gui.hud;

import catlavan.font.CustomFontRenderer;
import catlavan.font.FontManager;
import catlavan.render.MatrixStack;
import catlavan.util.ColorUtil;
import catlavan.util.McContextHolder;
import java.util.ArrayList;
import java.util.LinkedList;
import sg.УХ;
import sg.до;
import sg.мЕ;
import sg.щЖ;

public class NotificationRenderer implements Runnable {
   static Object queueLock;
   static LinkedList notificationQueue;
   String STATE_UNKNOWN;
   String KEY_ENABLE;
   String KEY_ON;
   String KEY_PLUS;
   String STATE_ENABLED;
   String KEY_DISABLE;
   String KEY_OFF;
   String KEY_MINUS;
   String STATE_DISABLED;
   String STATE_DEFAULT;
   long DEFAULT_DURATION_MS;
   static long MIN_DURATION_MS = 250L;
   int COLOR_BG_DARK;
   int COLOR_BG_DARKER;
   int COLOR_BG_MID;
   int COLOR_BG_LIGHT;
   int COLOR_TEXT;
   long ENTITY_NOTIFICATION_DURATION_MS;
   static float MAX_ALPHA = 255.0F;
   String BOOL_ENABLE;
   String BOOL_ON;
   String BOOL_PLUS;
   String BOOL_DISABLE;
   String BOOL_OFF;
   String BOOL_MINUS;
   long MODULE_ENABLE_DURATION_MS;
   long MODULE_DISABLE_DURATION_MS;
   static float VERTICAL_OFFSET = 21.0F;
   static float NOTIFICATION_SPACING = 28.0F;

   private static CustomFontRenderer getActiveFont() {
      return FontManager.fontsSize24[15];
   }

   private static CustomFontRenderer getFallbackFont() {
      CustomFontRenderer var0 = FontManager.fontsSize18[14];
      if (var0 != null) {
         return var0;
      } else {
         CustomFontRenderer var1 = FontManager.fontsSize15[14];
         return var1 != null ? var1 : FontManager.fontsSize14[14];
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void enqueue(ToastNotification var0) {
      if (var0 != null) {
         Object var1 = queueLock;
         synchronized (queueLock){} // $VF: monitorenter 
         notificationQueue.addFirst(var0);
         if (notificationQueue.size() > 10) {
            for (int var2 = 10; var2 < notificationQueue.size(); var2++) {
               ((ToastNotification)notificationQueue.get(var2)).dismiss();
            }
         }

         // $VF: monitorexit
      }
   }

   private static String resolveStateLabel(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase();
         if (var1.contains(KEY_ENABLE) || var1.contains(KEY_ON) || var1.contains(KEY_PLUS)) {
            return STATE_ENABLED;
         } else {
            return !var1.contains(KEY_DISABLE) && !var1.contains(KEY_OFF) && !var1.contains(KEY_MINUS) ? STATE_DEFAULT : STATE_DISABLED;
         }
      } else {
         return STATE_UNKNOWN;
      }
   }

   public static void pushTextNotification(String var0, String var1, int var2) {
      enqueue(new ToastNotification(var1 == null ? "" : var1, null, мЕ.EMPTY, var2, resolveStateLabel(var0), DEFAULT_DURATION_MS, parseEnabledState(var0)));
   }

   public static void pushModuleNotification(String var0, int var1, boolean var2, String var3) {
      enqueue(new ToastNotification(var0 == null ? "" : var0, null, мЕ.EMPTY, null, var3, Math.max(MIN_DURATION_MS, (long)var1), var2));
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean hasQueued() {
      Object var0 = queueLock;
      synchronized (queueLock){} // $VF: monitorenter 
      boolean var10000 = !notificationQueue.isEmpty();
      // $VF: monitorexit
      return var10000;
   }

   public static void init() {
      queueLock = new Object();
      notificationQueue = new LinkedList();
      COLOR_BG_DARK = ColorUtil.method5926(26, 26, 28, 255);
      COLOR_BG_DARKER = ColorUtil.method5926(19, 19, 20, 255);
      COLOR_BG_MID = ColorUtil.method5926(22, 22, 23, 255);
      COLOR_BG_LIGHT = ColorUtil.method5926(41, 41, 43, 255);
      COLOR_TEXT = ColorUtil.method5926(163, 163, 166, 255);
   }

   public static void pushComponentNotification(мЕ var0, щЖ var1) {
      enqueue(new ToastNotification(var1 == null ? "" : var1.getString(), null, var0, null, null, ENTITY_NOTIFICATION_DURATION_MS, null));
   }

   private NotificationRenderer() {
   }

   private static int applyAlpha(int var0, float var1) {
      int var2 = Math.round(УХ.clamp(var1, 0.0F, 1.0F) * MAX_ALPHA);
      return ColorUtil.setAlpha(var0, var2);
   }

   private static Boolean parseEnabledState(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.toLowerCase();
         if (var1.contains(BOOL_ENABLE) || var1.contains(BOOL_ON) || var1.contains(BOOL_PLUS)) {
            return Boolean.TRUE;
         } else {
            return !var1.contains(BOOL_DISABLE) && !var1.contains(BOOL_OFF) && !var1.contains(BOOL_MINUS) ? null : Boolean.FALSE;
         }
      } else {
         return null;
      }
   }

   public static void pushEntityNotification(до var0, щЖ var1) {
      enqueue(new ToastNotification(var1 == null ? "" : var1.getString(), var0, мЕ.EMPTY, null, null, MODULE_ENABLE_DURATION_MS, null));
   }

   public static void pushEntityNotificationWithDuration(до var0, щЖ var1, int var2) {
      enqueue(new ToastNotification(var1 == null ? "" : var1.getString(), var0, мЕ.EMPTY, var2, null, MODULE_DISABLE_DURATION_MS, null));
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void render(MatrixStack var0) {
      if (var0 != null && McContextHolder.mc != null && McContextHolder.mc.getMainWindow() != null) {
         int var1 = McContextHolder.mc.getMainWindow().getScaledWidth();
         int var2 = McContextHolder.mc.getMainWindow().getScaledHeight();
         float var3 = (float)var2 / 2.0F + VERTICAL_OFFSET;
         Object var5 = queueLock;
         synchronized (queueLock){} // $VF: monitorenter 
         ArrayList var4 = new ArrayList(notificationQueue);
         // $VF: monitorexit
         float var11 = (float)var1 / 2.0F;

         for (ToastNotification var7 : var4) {
            float var8 = var7.getComputedWidth();
            float var9 = var11 - var8 / 2.0F;
            var7.render(var0, var9, var3);
            var3 += NOTIFICATION_SPACING;
         }

         Object var12 = queueLock;
         synchronized (queueLock){} // $VF: monitorenter 
         notificationQueue.removeIf(ToastNotification::isExpired);
         // $VF: monitorexit
      }
   }

   static {
      е诶 = 0;
      Н = 0L;
      Ащ = 0.0F;
      АЙ = 0.0F;
      А诶 = 0.0F;
      Аз = 0.0F;
   }
}
