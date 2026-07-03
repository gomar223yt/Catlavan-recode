package sg;

import com.mojang.brigadier.exceptions.BuiltInExceptionProvider;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;

public class бЧ implements BuiltInExceptionProvider {
   SimpleCommandExceptionType DISPATCHER_UNKNOWN_COMMAND;
   SimpleCommandExceptionType READER_EXPECTED_END_OF_QUOTE;
   static SimpleCommandExceptionType READER_EXPECTED_DOUBLE;
   SimpleCommandExceptionType READER_EXPECTED_START_OF_QUOTE;
   Dynamic2CommandExceptionType field_218036_h;
   SimpleCommandExceptionType field_218038_q;
   static SimpleCommandExceptionType READER_EXPECTED_FLOAT;
   static SimpleCommandExceptionType READER_EXPECTED_INT;
   Dynamic2CommandExceptionType FLOAT_TOO_LOW;
   SimpleCommandExceptionType DISPATCHER_UNKNOWN_ARGUMENT;
   DynamicCommandExceptionType READER_INVALID_FLOAT;
   Dynamic2CommandExceptionType FLOAT_TOO_HIGH;
   DynamicCommandExceptionType LITERAL_INCORRECT;
   Dynamic2CommandExceptionType INTEGER_TOO_HIGH;
   Dynamic2CommandExceptionType DOUBLE_TOO_LOW;
   SimpleCommandExceptionType READER_EXPECTED_BOOL;
   DynamicCommandExceptionType READER_INVALID_DOUBLE;
   static DynamicCommandExceptionType READER_INVALID_BOOL;
   SimpleCommandExceptionType DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR;
   DynamicCommandExceptionType READER_INVALID_ESCAPE;
   DynamicCommandExceptionType DISPATCHER_PARSE_EXCEPTION;
   DynamicCommandExceptionType READER_INVALID_INT;
   Dynamic2CommandExceptionType DOUBLE_TOO_HIGH;
   DynamicCommandExceptionType READER_EXPECTED_SYMBOL;
   DynamicCommandExceptionType field_218037_p;
   Dynamic2CommandExceptionType INTEGER_TOO_LOW;
   Dynamic2CommandExceptionType field_218035_g;

   public SimpleCommandExceptionType dispatcherUnknownCommand() {
      return DISPATCHER_UNKNOWN_COMMAND;
   }

   public SimpleCommandExceptionType readerExpectedEndOfQuote() {
      return READER_EXPECTED_END_OF_QUOTE;
   }

   public SimpleCommandExceptionType readerExpectedDouble() {
      return READER_EXPECTED_DOUBLE;
   }

   public SimpleCommandExceptionType readerExpectedStartOfQuote() {
      return READER_EXPECTED_START_OF_QUOTE;
   }

   public Dynamic2CommandExceptionType longTooHigh() {
      return field_218036_h;
   }

   public SimpleCommandExceptionType readerExpectedLong() {
      return field_218038_q;
   }

   public SimpleCommandExceptionType readerExpectedFloat() {
      return READER_EXPECTED_FLOAT;
   }

   public SimpleCommandExceptionType readerExpectedInt() {
      return READER_EXPECTED_INT;
   }

   public Dynamic2CommandExceptionType floatTooLow() {
      return FLOAT_TOO_LOW;
   }

   public SimpleCommandExceptionType dispatcherUnknownArgument() {
      return DISPATCHER_UNKNOWN_ARGUMENT;
   }

   public DynamicCommandExceptionType readerInvalidFloat() {
      return READER_INVALID_FLOAT;
   }

   public Dynamic2CommandExceptionType floatTooHigh() {
      return FLOAT_TOO_HIGH;
   }

   public DynamicCommandExceptionType literalIncorrect() {
      return LITERAL_INCORRECT;
   }

   public Dynamic2CommandExceptionType integerTooHigh() {
      return INTEGER_TOO_HIGH;
   }

   public Dynamic2CommandExceptionType doubleTooLow() {
      return DOUBLE_TOO_LOW;
   }

   public SimpleCommandExceptionType readerExpectedBool() {
      return READER_EXPECTED_BOOL;
   }

   public DynamicCommandExceptionType readerInvalidDouble() {
      return READER_INVALID_DOUBLE;
   }

   public DynamicCommandExceptionType readerInvalidBool() {
      return READER_INVALID_BOOL;
   }

   public SimpleCommandExceptionType dispatcherExpectedArgumentSeparator() {
      return DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR;
   }

   public DynamicCommandExceptionType readerInvalidEscape() {
      return READER_INVALID_ESCAPE;
   }

   public DynamicCommandExceptionType dispatcherParseException() {
      return DISPATCHER_PARSE_EXCEPTION;
   }

   public DynamicCommandExceptionType readerInvalidInt() {
      return READER_INVALID_INT;
   }

   public Dynamic2CommandExceptionType doubleTooHigh() {
      return DOUBLE_TOO_HIGH;
   }

   public DynamicCommandExceptionType readerExpectedSymbol() {
      return READER_EXPECTED_SYMBOL;
   }

   public DynamicCommandExceptionType readerInvalidLong() {
      return field_218037_p;
   }

   public Dynamic2CommandExceptionType integerTooLow() {
      return INTEGER_TOO_LOW;
   }

   public static void НЩ() {
      DOUBLE_TOO_LOW = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.double.low", var1, var0));
      DOUBLE_TOO_HIGH = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.double.big", var1, var0));
      FLOAT_TOO_LOW = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.float.low", var1, var0));
      FLOAT_TOO_HIGH = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.float.big", var1, var0));
      INTEGER_TOO_LOW = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.integer.low", var1, var0));
      INTEGER_TOO_HIGH = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.integer.big", var1, var0));
      field_218035_g = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.long.low", var1, var0));
      field_218036_h = new Dynamic2CommandExceptionType((var0, var1) -> new йа("argument.long.big", var1, var0));
      LITERAL_INCORRECT = new DynamicCommandExceptionType(var0 -> new йа("argument.literal.incorrect", var0));
      READER_EXPECTED_START_OF_QUOTE = new SimpleCommandExceptionType(new йа("parsing.quote.expected.start"));
      READER_EXPECTED_END_OF_QUOTE = new SimpleCommandExceptionType(new йа("parsing.quote.expected.end"));
      READER_INVALID_ESCAPE = new DynamicCommandExceptionType(var0 -> new йа("parsing.quote.escape", var0));
      READER_INVALID_BOOL = new DynamicCommandExceptionType(var0 -> new йа("parsing.bool.invalid", var0));
      READER_INVALID_INT = new DynamicCommandExceptionType(var0 -> new йа("parsing.int.invalid", var0));
      READER_EXPECTED_INT = new SimpleCommandExceptionType(new йа("parsing.int.expected"));
      field_218037_p = new DynamicCommandExceptionType(var0 -> new йа("parsing.long.invalid", var0));
      field_218038_q = new SimpleCommandExceptionType(new йа("parsing.long.expected"));
      READER_INVALID_DOUBLE = new DynamicCommandExceptionType(var0 -> new йа("parsing.double.invalid", var0));
      READER_EXPECTED_DOUBLE = new SimpleCommandExceptionType(new йа("parsing.double.expected"));
      READER_INVALID_FLOAT = new DynamicCommandExceptionType(var0 -> new йа("parsing.float.invalid", var0));
      READER_EXPECTED_FLOAT = new SimpleCommandExceptionType(new йа("parsing.float.expected"));
      READER_EXPECTED_BOOL = new SimpleCommandExceptionType(new йа("parsing.bool.expected"));
      READER_EXPECTED_SYMBOL = new DynamicCommandExceptionType(var0 -> new йа("parsing.expected", var0));
      DISPATCHER_UNKNOWN_COMMAND = new SimpleCommandExceptionType(new йа("command.unknown.command"));
      DISPATCHER_UNKNOWN_ARGUMENT = new SimpleCommandExceptionType(new йа("command.unknown.argument"));
      DISPATCHER_EXPECTED_ARGUMENT_SEPARATOR = new SimpleCommandExceptionType(new йа("command.expected.separator"));
      DISPATCHER_PARSE_EXCEPTION = new DynamicCommandExceptionType(var0 -> new йа("command.exception", var0));
   }

   public Dynamic2CommandExceptionType longTooLow() {
      return field_218035_g;
   }
}
