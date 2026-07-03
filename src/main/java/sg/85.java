package sg;

import java.util.Objects;

public final class 85 implements Comparable {
   бв type;
   long timestamp;
   int level;
   Object value;

   protected boolean isExpired(long var1) {
      long var3 = this.type.getLifespan();
      return var3 != 0L && var1 - this.timestamp > var3;
   }

   protected void setTimestamp(long var1) {
      this.timestamp = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof 85)) {
         return false;
      } else {
         85 var2 = (85)var1;
         return this.level == var2.level && Objects.equals(this.type, var2.type) && Objects.equals(this.value, var2.value);
      }
   }

   public бв getType() {
      return this.type;
   }

   public int getLevel() {
      return this.level;
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.type, this.level, this.value);
   }

   public int compareTo(85 var1) {
      int var2 = Integer.compare(this.level, var1.level);
      if (var2 != 0) {
         return var2;
      } else {
         int var3 = Integer.compare(System.identityHashCode(this.type), System.identityHashCode(var1.type));
         return var3 != 0 ? var3 : this.type.getComparator().compare(this.value, var1.value);
      }
   }

   @Override
   public String toString() {
      return "Ticket[" + this.type + " " + this.level + " (" + this.value + ")] at " + this.timestamp;
   }

   protected _5/* $VF was: 85*/(бв var1, int var2, Object var3) {
      this.type = var1;
      this.level = var2;
      this.value = var3;
   }
}
