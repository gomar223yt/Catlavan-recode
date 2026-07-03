package catlavan.util;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Predicate;
import org.lwjgl.glfw.GLFW;
import sg.Х6;

public class KeyBindingRegistry implements Predicate {
   static Map field_tilMap;
   Map codeByName;
   String field_String;
   String KEY_B;
   String KEY_C;
   String KEY_D;
   String KEY_E;
   String KEY_F;
   String KEY_G;
   String KEY_H;
   String KEY_I;
   String KEY_J;
   String KEY_K;
   String KEY_L;
   String KEY_M;
   String KEY_N;
   String KEY_O;
   String KEY_P;
   String KEY_Q;
   String KEY_R;
   String KEY_S;
   String KEY_T;
   String KEY_U;
   String KEY_V;
   String KEY_W;
   String KEY_X;
   String KEY_Y;
   String KEY_Z;
   String KEY_0;
   String KEY_1;
   String KEY_2;
   String KEY_3;
   String KEY_4;
   String KEY_5;
   String KEY_6;
   String KEY_7;
   String KEY_8;
   String KEY_9;
   String KEY_F1;
   String KEY_F2;
   String KEY_F3;
   String KEY_F4;
   String KEY_F5;
   String KEY_F6;
   String KEY_F7;
   String KEY_F8;
   String KEY_F9;
   String KEY_F10;
   String KEY_F11;
   String KEY_F12;
   String KEY_KP_1;
   String KEY_KP_2;
   String KEY_KP_3;
   String KEY_KP_4;
   String KEY_KP_5;
   String KEY_KP_6;
   String KEY_KP_7;
   String KEY_KP_8;
   String KEY_KP_9;
   String KEY_SPACE;
   String KEY_ENTER;
   String KEY_ESCAPE;
   String KEY_HOME;
   String KEY_PAGE_UP;
   String KEY_DELETE;
   String KEY_END;
   String KEY_PAGE_DOWN;
   String KEY_RIGHT;
   String KEY_LEFT;
   String KEY_DOWN;
   String KEY_UP;
   String KEY_RIGHT_SHIFT;
   String KEY_LEFT_SHIFT;
   String KEY_RIGHT_CONTROL;
   String KEY_LEFT_CONTROL;
   String KEY_RIGHT_ALT;
   String KEY_LEFT_ALT;
   String KEY_RIGHT_SUPER;
   String KEY_LEFT_SUPER;
   String KEY_PRINT_SCREEN;
   String KEY_INSERT;
   String KEY_SCROLL_LOCK;
   String KEY_PAUSE;
   String KEY_NUM_LOCK;
   String KEY_MENU;
   String KEY_LAST;
   String KEY_APOSTROPHE;
   String KEY_SLASH;
   String KEY_MINUS;
   String KEY_EQUAL;
   String KEY_SEMICOLON;
   String KEY_GRAVE_ACCENT;
   String KEY_BACKSLASH;
   String KEY_PERIOD;
   String KEY_COMMA;
   String KEY_PRINT_SCREEN2;
   String KEY_BACK_SLASH2;
   String KEY_DOT;
   String KEY_KP_DECIMAL;
   String KEY_F13;
   String MOUSE_LEFT;
   String MOUSE_RIGHT;
   String MOUSE_MIDDLE;

   public static String getKeyNameByCode(int var0) {
      return field_tilMap.getOrDefault(var0, "");
   }

   public static int method6539(String var0) {
      for (int var1 = 30; var1 < 348; var1++) {
         String var2 = GLFW.glfwGetKeyName(var1, -1);
         if (var2 != null && var2.equalsIgnoreCase(var0)) {
            return var1;
         }
      }

      return -1;
   }

   private static void populateNameToCodeMap() {
      codeByName.put(field_String, 65);
      codeByName.put(KEY_B, 66);
      codeByName.put(KEY_C, 67);
      codeByName.put(KEY_D, 68);
      codeByName.put(KEY_E, 69);
      codeByName.put(KEY_F, 70);
      codeByName.put(KEY_G, 71);
      codeByName.put(KEY_H, 72);
      codeByName.put(KEY_I, 73);
      codeByName.put(KEY_J, 74);
      codeByName.put(KEY_K, 75);
      codeByName.put(KEY_L, 76);
      codeByName.put(KEY_M, 77);
      codeByName.put(KEY_N, 78);
      codeByName.put(KEY_O, 79);
      codeByName.put(KEY_P, 80);
      codeByName.put(KEY_Q, 81);
      codeByName.put(KEY_R, 82);
      codeByName.put(KEY_S, 83);
      codeByName.put(KEY_T, 84);
      codeByName.put(KEY_U, 85);
      codeByName.put(KEY_V, 86);
      codeByName.put(KEY_W, 87);
      codeByName.put(KEY_X, 88);
      codeByName.put(KEY_Y, 89);
      codeByName.put(KEY_Z, 90);
      codeByName.put(KEY_0, 48);
      codeByName.put(KEY_1, 49);
      codeByName.put(KEY_2, 50);
      codeByName.put(KEY_3, 51);
      codeByName.put(KEY_4, 52);
      codeByName.put(KEY_5, 53);
      codeByName.put(KEY_6, 54);
      codeByName.put(KEY_7, 55);
      codeByName.put(KEY_8, 56);
      codeByName.put(KEY_9, 57);
      codeByName.put(KEY_F1, 290);
      codeByName.put(KEY_F2, 291);
      codeByName.put(KEY_F3, 292);
      codeByName.put(KEY_F4, 293);
      codeByName.put(KEY_F5, 294);
      codeByName.put(KEY_F6, 295);
      codeByName.put(KEY_F7, 296);
      codeByName.put(KEY_F8, 297);
      codeByName.put(KEY_F9, 298);
      codeByName.put(KEY_F10, 299);
      codeByName.put(KEY_F11, 300);
      codeByName.put(KEY_F12, 301);
      codeByName.put(KEY_KP_1, 321);
      codeByName.put(KEY_KP_2, 322);
      codeByName.put(KEY_KP_3, 323);
      codeByName.put(KEY_KP_4, 324);
      codeByName.put(KEY_KP_5, 325);
      codeByName.put(KEY_KP_6, 326);
      codeByName.put(KEY_KP_7, 327);
      codeByName.put(KEY_KP_8, 328);
      codeByName.put(KEY_KP_9, 329);
      codeByName.put(KEY_SPACE, 32);
      codeByName.put(KEY_ENTER, 257);
      codeByName.put(KEY_ESCAPE, 256);
      codeByName.put(KEY_HOME, 268);
      codeByName.put(KEY_PAGE_UP, 260);
      codeByName.put(KEY_DELETE, 261);
      codeByName.put(KEY_END, 269);
      codeByName.put(KEY_PAGE_DOWN, 266);
      codeByName.put(KEY_RIGHT, 267);
      codeByName.put(KEY_LEFT, 262);
      codeByName.put(KEY_DOWN, 263);
      codeByName.put(KEY_UP, 264);
      codeByName.put(KEY_RIGHT_SHIFT, 265);
      codeByName.put(KEY_LEFT_SHIFT, 344);
      codeByName.put(KEY_RIGHT_CONTROL, 340);
      codeByName.put(KEY_LEFT_CONTROL, 345);
      codeByName.put(KEY_RIGHT_ALT, 341);
      codeByName.put(KEY_LEFT_ALT, 346);
      codeByName.put(KEY_RIGHT_SUPER, 342);
      codeByName.put(KEY_LEFT_SUPER, 347);
      codeByName.put(KEY_PRINT_SCREEN, 343);
      codeByName.put(KEY_INSERT, 348);
      codeByName.put(KEY_SCROLL_LOCK, 280);
      codeByName.put(KEY_PAUSE, 282);
      codeByName.put(KEY_NUM_LOCK, 281);
      codeByName.put(KEY_MENU, 330);
      codeByName.put(KEY_LAST, 331);
      codeByName.put(KEY_APOSTROPHE, 332);
      codeByName.put(KEY_SLASH, 333);
      codeByName.put(KEY_MINUS, 334);
      codeByName.put(KEY_EQUAL, 335);
      codeByName.put(KEY_SEMICOLON, 336);
      codeByName.put(KEY_GRAVE_ACCENT, 39);
      codeByName.put(KEY_BACKSLASH, 47);
      codeByName.put(KEY_PERIOD, 45);
      codeByName.put(KEY_COMMA, 61);
      codeByName.put(KEY_PRINT_SCREEN2, 259);
      codeByName.put(KEY_BACK_SLASH2, 92);
      codeByName.put(KEY_DOT, 46);
      codeByName.put(KEY_KP_DECIMAL, 44);
      codeByName.put(KEY_F13, 284);
   }

   public static void init() {
      codeByName = new HashMap();
      field_tilMap = new HashMap();
      populateNameToCodeMap();
      buildReverseMap();
   }

   private static void buildReverseMap() {
      for (Entry var1 : codeByName.entrySet()) {
         field_tilMap.put((Integer)var1.getValue(), (String)var1.getKey());
      }
   }

   public static String getDisplayName(int var0) {
      if (var0 < 0) {
         String var10000;
         switch (var0) {
            case -100:
               var10000 = Х6.format(MOUSE_LEFT);
               break;
            case -99:
               var10000 = Х6.format(MOUSE_RIGHT);
               break;
            case -98:
               var10000 = Х6.format(MOUSE_MIDDLE);
               break;
            default:
               var10000 = var0 + 101 + "";
         }

         return var10000;
      } else {
         return getKeyNameByCode(var0);
      }
   }

   static {
      ю衣_ = "MOUSE\u0001";
   }
}
