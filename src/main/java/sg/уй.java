package sg;

import java.lang.constant.Constable;

public enum уй implements Constable, Comparable {
   уй[] $VALUES;
   int size;
   String displayName;
   int glConstant;
   уй FLOAT;
   уй UBYTE;
   уй BYTE;
   уй USHORT;
   уй SHORT;
   уй UINT;
   уй INT;

   private уй(int var3, String var4, int var5) {
      this.size = var3;
      this.displayName = var4;
      this.glConstant = var5;
   }

   public int getSize() {
      return this.size;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public int getGlConstant() {
      return this.glConstant;
   }

   public static void ТЮз() {
      FLOAT = new уй(4, "Float", 5126);
      UBYTE = new уй(1, "Unsigned Byte", 5121);
      BYTE = new уй(1, "Byte", 5120);
      USHORT = new уй(2, "Unsigned Short", 5123);
      SHORT = new уй(2, "Short", 5122);
      UINT = new уй(4, "Unsigned Int", 5125);
      INT = new уй(4, "Int", 5124);
      $VALUES = $values();
   }
}
