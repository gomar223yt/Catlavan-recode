package sg;

import java.util.Objects;
import java.util.function.Function;

public class Оы extends 弟т implements Function {
   Пщ type;
   уЦ formatter;
   Object value;

   public Пщ getType() {
      return this.type;
   }

   public String format(int var1) {
      return this.formatter.format(var1);
   }

   public static String buildName(Пщ var0, Object var1) {
      return locationToKey(2У.STATS.getKey(var0)) + ":" + locationToKey(var0.getRegistry().getKey(var1));
   }

   @Override
   public String toString() {
      return "Stat{name=" + this.getName() + ", formatter=" + this.formatter + "}";
   }

   protected Оы(Пщ var1, Object var2, уЦ var3) {
      super(buildName(var1, var2));
      this.type = var1;
      this.formatter = var3;
      this.value = var2;
   }

   public Object getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      return this.getName().hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof Оы && Objects.equals(this.getName(), ((Оы)var1).getName());
   }

   private static String locationToKey(до var0) {
      return var0.toString().replace(':', '.');
   }
}
