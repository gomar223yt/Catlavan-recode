package sg;

public class еъ$м implements еъ$Л {
   еъ$Л entry;
   String identifier;

   public еъ$Л getEntry() {
      return this.entry;
   }

   @Override
   public String toString() {
      return this.entry.toString() + " (from " + this.identifier + ")";
   }

   private еъ$м(еъ$Л var1, String var2) {
      this.entry = var1;
      this.identifier = var2;
   }
}
