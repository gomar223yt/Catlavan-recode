package sg;

import java.io.DataOutput;

public interface 衣弟 {
   ж诶 SYNTAX_HIGHLIGHTING_KEY;
   ж诶 SYNTAX_HIGHLIGHTING_STRING;
   ж诶 SYNTAX_HIGHLIGHTING_NUMBER;
   ж诶 SYNTAX_HIGHLIGHTING_NUMBER_TYPE;

   щЖ toFormattedComponent(String var1, int var2);

   @Override
   String toString();

   byte getId();

   ею getType();

   void write(DataOutput var1);

   default щЖ toFormattedComponent() {
      return this.toFormattedComponent("", 0);
   }

   static void ООЬ() {
      SYNTAX_HIGHLIGHTING_KEY = ж诶.AQUA;
      SYNTAX_HIGHLIGHTING_STRING = ж诶.GREEN;
      SYNTAX_HIGHLIGHTING_NUMBER = ж诶.GOLD;
      SYNTAX_HIGHLIGHTING_NUMBER_TYPE = ж诶.RED;
   }

   default String getString() {
      return this.toString();
   }

   衣弟 copy();
}
