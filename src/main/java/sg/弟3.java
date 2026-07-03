package sg;

public interface 弟3 {
   弟3 FALSE;
   弟3 NOT_OR;
   弟3 ONLY_SECOND;
   弟3 NOT_FIRST;
   弟3 ONLY_FIRST;
   弟3 NOT_SECOND;
   弟3 NOT_SAME;
   弟3 NOT_AND;
   弟3 AND;
   弟3 SAME;
   弟3 SECOND;
   弟3 CAUSES;
   弟3 FIRST;
   弟3 CAUSED_BY;
   弟3 OR;
   弟3 TRUE;

   static void ЪЬ() {
      FALSE = (var0, var1) -> false;
      NOT_OR = (var0, var1) -> !var0 && !var1;
      ONLY_SECOND = (var0, var1) -> var1 && !var0;
      NOT_FIRST = (var0, var1) -> !var0;
      ONLY_FIRST = (var0, var1) -> var0 && !var1;
      NOT_SECOND = (var0, var1) -> !var1;
      NOT_SAME = (var0, var1) -> var0 != var1;
      NOT_AND = (var0, var1) -> !var0 || !var1;
      AND = (var0, var1) -> var0 && var1;
      SAME = (var0, var1) -> var0 == var1;
      SECOND = (var0, var1) -> var1;
      CAUSES = (var0, var1) -> !var0 || var1;
      FIRST = (var0, var1) -> var0;
      CAUSED_BY = (var0, var1) -> var0 || !var1;
      OR = (var0, var1) -> var0 || var1;
      TRUE = (var0, var1) -> true;
   }

   boolean apply(boolean var1, boolean var2);
}
