package sg;

import java.lang.constant.Constable;
import java.util.List;

public enum Ъу implements Constable, Comparable {
   static Ъу[] $VALUES = new Ъу[]{Ъу.REPLACE, Ъу.APPEND, Ъу.MERGE};
   String op;
   Ъу REPLACE;
   Ъу APPEND;
   Ъу MERGE;

   public abstract void runAction(衣弟 var1, й2 var2, List var3);

   private Ъу(String var3) {
      this.op = var3;
   }

   public static Ъу getByName(String var0) {
      for (Ъу var4 : values()) {
         if (var4.op.equals(var0)) {
            return var4;
         }
      }

      throw new IllegalArgumentException("Invalid merge strategy" + var0);
   }

   public static void ЕГ() {
      REPLACE = new иж("replace");
      APPEND = new нГ("append");
      MERGE = new lс("merge");
      $VALUES = $values();
   }
}
