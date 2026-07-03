package sg;

public class ту extends ф9 implements Ж弟 {
   String field_219979_b;
   int armorValue;

   public до getArmorTexture() {
      return new до(this.field_219979_b);
   }

   public int getArmorValue() {
      return this.armorValue;
   }

   public ту(int var1, String var2, ф9$西 var3) {
      super(var3);
      this.armorValue = var1;
      this.field_219979_b = "textures/entity/horse/armor/horse_armor_" + var2 + ".png";
   }
}
