package sg;

import com.google.common.collect.Lists;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType.Function;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class 1г implements Function {
   StringReader reader;
   SimpleCommandExceptionType ERROR_EXPECTED_KEY;
   SimpleCommandExceptionType ERROR_EXPECTED_VALUE;
   static Pattern FLOAT_PATTERN;
   static Pattern BYTE_PATTERN;
   static Pattern LONG_PATTERN;
   static Pattern SHORT_PATTERN;
   static Pattern INT_PATTERN;
   Pattern DOUBLE_PATTERN;
   Pattern DOUBLE_PATTERN_NOSUFFIX;
   Dynamic2CommandExceptionType ERROR_INSERT_MIXED_ARRAY;
   DynamicCommandExceptionType ERROR_INVALID_ARRAY;
   Dynamic2CommandExceptionType ERROR_INSERT_MIXED_LIST;
   SimpleCommandExceptionType ERROR_TRAILING_DATA;

   protected String readKey() {
      this.reader.skipWhitespace();
      if (!this.reader.canRead()) {
         throw ERROR_EXPECTED_KEY.createWithContext(this.reader);
      } else {
         return this.reader.readString();
      }
   }

   public ЛЛ readStruct() {
      this.expect('{');
      ЛЛ var1 = new ЛЛ();
      this.reader.skipWhitespace();

      while (this.reader.canRead() && this.reader.peek() != '}') {
         int var2 = this.reader.getCursor();
         String var3 = this.readKey();
         if (var3.isEmpty()) {
            this.reader.setCursor(var2);
            throw ERROR_EXPECTED_KEY.createWithContext(this.reader);
         }

         this.expect(':');
         var1.put(var3, this.readValue());
         if (!this.hasElementSeparator()) {
            break;
         }

         if (!this.reader.canRead()) {
            throw ERROR_EXPECTED_KEY.createWithContext(this.reader);
         }
      }

      this.expect('}');
      return var1;
   }

   protected 衣弟 readList() {
      return this.reader.canRead(3) && !StringReader.isQuotedStringStart(this.reader.peek(1)) && this.reader.peek(2) == ';'
         ? this.readArrayTag()
         : this.readListTag();
   }

   protected 衣弟 readTypedValue() {
      this.reader.skipWhitespace();
      int var1 = this.reader.getCursor();
      if (StringReader.isQuotedStringStart(this.reader.peek())) {
         return яф.valueOf(this.reader.readQuotedString());
      } else {
         String var2 = this.reader.readUnquotedString();
         if (var2.isEmpty()) {
            this.reader.setCursor(var1);
            throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
         } else {
            return this.type(var2);
         }
      }
   }

   private boolean hasElementSeparator() {
      this.reader.skipWhitespace();
      if (this.reader.canRead() && this.reader.peek() == ',') {
         this.reader.skip();
         this.reader.skipWhitespace();
         return true;
      } else {
         return false;
      }
   }

   public _г/* $VF was: 1г*/(StringReader var1) {
      this.reader = var1;
   }

   private 衣弟 type(String var1) {
      if (FLOAT_PATTERN.matcher(var1).matches()) {
         return нх.valueOf(Float.parseFloat(var1.substring(0, var1.length() - 1)));
      } else if (BYTE_PATTERN.matcher(var1).matches()) {
         return фI.valueOf(Byte.parseByte(var1.substring(0, var1.length() - 1)));
      } else if (LONG_PATTERN.matcher(var1).matches()) {
         return Ув.valueOf(Long.parseLong(var1.substring(0, var1.length() - 1)));
      } else if (SHORT_PATTERN.matcher(var1).matches()) {
         return Эж.valueOf(Short.parseShort(var1.substring(0, var1.length() - 1)));
      } else if (INT_PATTERN.matcher(var1).matches()) {
         return Йй.valueOf(Integer.parseInt(var1));
      } else if (DOUBLE_PATTERN.matcher(var1).matches()) {
         return РШ.valueOf(Double.parseDouble(var1.substring(0, var1.length() - 1)));
      } else if (DOUBLE_PATTERN_NOSUFFIX.matcher(var1).matches()) {
         return РШ.valueOf(Double.parseDouble(var1));
      } else if ("true".equalsIgnoreCase(var1)) {
         return фI.ONE;
      } else {
         return (衣弟)("false".equalsIgnoreCase(var1) ? фI.ZERO : яф.valueOf(var1));
      }
   }

   public static ЛЛ getTagFromJson(String var0) {
      return new 1г(new StringReader(var0)).readSingleStruct();
   }

   private List getNumberList(ею var1, ею var2) {
      ArrayList var3 = Lists.newArrayList();

      while (this.reader.peek() != ']') {
         int var4 = this.reader.getCursor();
         衣弟 var5 = this.readValue();
         ею var6 = var5.getType();
         if (var6 != var2) {
            this.reader.setCursor(var4);
            throw ERROR_INSERT_MIXED_ARRAY.createWithContext(this.reader, var6.getTagName(), var1.getTagName());
         }

         if (var2 == фI.TYPE) {
            var3.add(((Ив)var5).getByte());
         } else if (var2 == Ув.TYPE) {
            var3.add(((Ив)var5).getLong());
         } else {
            var3.add(((Ив)var5).getInt());
         }

         if (!this.hasElementSeparator()) {
            break;
         }

         if (!this.reader.canRead()) {
            throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
         }
      }

      this.expect(']');
      return var3;
   }

   private 衣弟 readArrayTag() {
      this.expect('[');
      int var1 = this.reader.getCursor();
      char var2 = this.reader.read();
      this.reader.read();
      this.reader.skipWhitespace();
      if (!this.reader.canRead()) {
         throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
      } else if (var2 == 'B') {
         return new ИЦ(this.getNumberList(ИЦ.TYPE, фI.TYPE));
      } else if (var2 == 'L') {
         return new 7н(this.getNumberList(7н.TYPE, Ув.TYPE));
      } else if (var2 == 'I') {
         return new йь(this.getNumberList(йь.TYPE, Йй.TYPE));
      } else {
         this.reader.setCursor(var1);
         throw ERROR_INVALID_ARRAY.createWithContext(this.reader, String.valueOf(var2));
      }
   }

   private 衣弟 readListTag() {
      this.expect('[');
      this.reader.skipWhitespace();
      if (!this.reader.canRead()) {
         throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
      } else {
         Мк var1 = new Мк();
         ею var2 = null;

         while (this.reader.peek() != ']') {
            int var3 = this.reader.getCursor();
            衣弟 var4 = this.readValue();
            ею var5 = var4.getType();
            if (var2 == null) {
               var2 = var5;
            } else if (var5 != var2) {
               this.reader.setCursor(var3);
               throw ERROR_INSERT_MIXED_LIST.createWithContext(this.reader, var5.getTagName(), var2.getTagName());
            }

            var1.add(var4);
            if (!this.hasElementSeparator()) {
               break;
            }

            if (!this.reader.canRead()) {
               throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
            }
         }

         this.expect(']');
         return var1;
      }
   }

   private void expect(char var1) {
      this.reader.skipWhitespace();
      this.reader.expect(var1);
   }

   public 衣弟 readValue() {
      this.reader.skipWhitespace();
      if (!this.reader.canRead()) {
         throw ERROR_EXPECTED_VALUE.createWithContext(this.reader);
      } else {
         char var1 = this.reader.peek();
         if (var1 == '{') {
            return this.readStruct();
         } else {
            return var1 == '[' ? this.readList() : this.readTypedValue();
         }
      }
   }

   ЛЛ readSingleStruct() {
      ЛЛ var1 = this.readStruct();
      this.reader.skipWhitespace();
      if (this.reader.canRead()) {
         throw ERROR_TRAILING_DATA.createWithContext(this.reader);
      } else {
         return var1;
      }
   }

   public static void цР() {
      ERROR_TRAILING_DATA = new SimpleCommandExceptionType(new йа("argument.nbt.trailing"));
      ERROR_EXPECTED_KEY = new SimpleCommandExceptionType(new йа("argument.nbt.expected.key"));
      ERROR_EXPECTED_VALUE = new SimpleCommandExceptionType(new йа("argument.nbt.expected.value"));
      ERROR_INSERT_MIXED_LIST = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.nbt.list.mixed", var0, var1));
      ERROR_INSERT_MIXED_ARRAY = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.nbt.array.mixed", var0, var1));
      ERROR_INVALID_ARRAY = new DynamicCommandExceptionType(var0 -> new йа("argument.nbt.array.invalid", var0));
      DOUBLE_PATTERN_NOSUFFIX = Pattern.compile("[-+]?(?:[0-9]+[.]|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?", 2);
      DOUBLE_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?d", 2);
      FLOAT_PATTERN = Pattern.compile("[-+]?(?:[0-9]+[.]?|[0-9]*[.][0-9]+)(?:e[-+]?[0-9]+)?f", 2);
      BYTE_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)b", 2);
      LONG_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)l", 2);
      SHORT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)s", 2);
      INT_PATTERN = Pattern.compile("[-+]?(?:0|[1-9][0-9]*)");
   }
}
