package sg;

import java.lang.constant.Constable;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum Ню$西 implements Constable, Comparable {
   Ню$西[] $VALUES;
   String canonicalName;
   boolean allowedInChat;
   Map NAME_MAPPING;
   Ню$西 OPEN_URL;
   Ню$西 OPEN_FILE;
   Ню$西 RUN_COMMAND;
   Ню$西 SUGGEST_COMMAND;
   Ню$西 CHANGE_PAGE;
   Ню$西 COPY_TO_CLIPBOARD;

   private Ню$西(String var3, boolean var4) {
      this.canonicalName = var3;
      this.allowedInChat = var4;
   }

   public boolean shouldAllowInChat() {
      return this.allowedInChat;
   }

   public String getCanonicalName() {
      return this.canonicalName;
   }

   public static Ню$西 getValueByCanonicalName(String var0) {
      return (Ню$西)NAME_MAPPING.get(var0);
   }

   public static void еХа() {
      OPEN_URL = new Ню$西("open_url", true);
      OPEN_FILE = new Ню$西("open_file", false);
      RUN_COMMAND = new Ню$西("run_command", true);
      SUGGEST_COMMAND = new Ню$西("suggest_command", true);
      CHANGE_PAGE = new Ню$西("change_page", true);
      COPY_TO_CLIPBOARD = new Ню$西("copy_to_clipboard", true);
      $VALUES = $values();
      NAME_MAPPING = Arrays.stream(values()).collect(Collectors.toMap(Ню$西::getCanonicalName, var0 -> (Ню$西)var0));
   }
}
