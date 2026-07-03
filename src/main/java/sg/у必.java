package sg;

public class у必 extends мН implements чр {
   public void write(ЛЛ var1, дЙ var2) {
      var1.putString("Name", var2.field_216318_a.toString());
   }

   public дЙ read(ЛЛ var1) {
      до var2 = new до(var1.getString("Name"));
      return new дЙ(var2);
   }

   public у必() {
      super(new до("function"), дЙ.class);
   }
}
