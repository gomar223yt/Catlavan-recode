package sg;

public class чщ {
   int id;
   Чм serializer;

   public чщ(int var1, Чм var2) {
      this.id = var1;
      this.serializer = var2;
   }

   public Чм getSerializer() {
      return this.serializer;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         чщ var2 = (чщ)var1;
         return this.id == var2.id;
      } else {
         return false;
      }
   }

   public int getId() {
      return this.id;
   }

   @Override
   public int hashCode() {
      return this.id;
   }

   @Override
   public String toString() {
      return "<entity data: " + this.id + ">";
   }
}
