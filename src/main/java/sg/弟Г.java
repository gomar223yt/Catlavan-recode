package sg;

import java.lang.constant.Constable;

public enum 弟Г implements Constable, Comparable, НO {
   static 弟Г[] $VALUES = new 弟Г[]{弟Г.SAVE, 弟Г.LOAD, 弟Г.CORNER, 弟Г.DATA};
   String name;
   щЖ field_242702_f;
   弟Г SAVE;
   弟Г LOAD;
   弟Г CORNER;
   弟Г DATA;

   private 弟Г(String var3) {
      this.name = var3;
      this.field_242702_f = new йа("structure_block.mode_info." + var3);
   }

   @Override
   public String getString() {
      return this.name;
   }

   public щЖ func_242703_b() {
      return this.field_242702_f;
   }

   public static void 诶ц() {
      SAVE = new 弟Г("save");
      LOAD = new 弟Г("load");
      CORNER = new 弟Г("corner");
      DATA = new 弟Г("data");
      $VALUES = $values();
   }
}
