package sg;

import java.util.function.Function;

public final class хм implements Function {
   String gameRuleName;
   Пь category;

   @Override
   public boolean equals(Object var1) {
      return this == var1 ? true : var1 instanceof хм && ((хм)var1).gameRuleName.equals(this.gameRuleName);
   }

   @Override
   public int hashCode() {
      return this.gameRuleName.hashCode();
   }

   @Override
   public String toString() {
      return this.gameRuleName;
   }

   public хм(String var1, Пь var2) {
      this.gameRuleName = var1;
      this.category = var2;
   }

   public String getName() {
      return this.gameRuleName;
   }

   public String getLocaleString() {
      return "gamerule." + this.gameRuleName;
   }

   public Пь getCategory() {
      return this.category;
   }
}
