package sg;

import java.lang.constant.Constable;

public enum ЩС implements Constable, Comparable {
   static ЩС[] $VALUES = new ЩС[]{ЩС.CLIENT_RESOURCES, ЩС.SERVER_DATA};
   String directoryName;
   ЩС CLIENT_RESOURCES;
   ЩС SERVER_DATA;

   private ЩС(String var3) {
      this.directoryName = var3;
   }

   public String getDirectoryName() {
      return this.directoryName;
   }

   public static void шК() {
      CLIENT_RESOURCES = new ЩС("assets");
      SERVER_DATA = new ЩС("data");
      $VALUES = $values();
   }
}
