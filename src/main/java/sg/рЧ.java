package sg;

public class рЧ extends мН implements чр {
   public void write(ЛЛ var1, ЦЪ var2) {
      var1.putString("Name", var2.tagName.toString());
   }

   public ЦЪ read(ЛЛ var1) {
      до var2 = new до(var1.getString("Name"));
      return new ЦЪ(var2);
   }

   public рЧ() {
      super(new до("function_tag"), ЦЪ.class);
   }
}
