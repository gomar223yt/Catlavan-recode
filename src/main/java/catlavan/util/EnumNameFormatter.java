package catlavan.util;

class EnumNameFormatter implements Stringifier {
   public String enumToString(Enum var1) {
      return var1.name();
   }
}
