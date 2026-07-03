package sg;

import java.lang.constant.Constable;

enum Ъ衣 implements Constable, Comparable {
   static Ъ衣[] $VALUES = new Ъ衣[]{Ъ衣.SURVIVAL, Ъ衣.HARDCORE, Ъ衣.CREATIVE, Ъ衣.DEBUG};
   String field_228217_e_;
   ТШ field_228218_f_;
   Ъ衣 SURVIVAL;
   Ъ衣 HARDCORE;
   Ъ衣 CREATIVE;
   Ъ衣 DEBUG;

   private Ъ衣(String var3, ТШ var4) {
      this.field_228217_e_ = var3;
      this.field_228218_f_ = var4;
   }

   public static void зН() {
      SURVIVAL = new Ъ衣("survival", ТШ.SURVIVAL);
      HARDCORE = new Ъ衣("hardcore", ТШ.SURVIVAL);
      CREATIVE = new Ъ衣("creative", ТШ.CREATIVE);
      DEBUG = new Ъ衣("spectator", ТШ.SPECTATOR);
      $VALUES = $values();
   }
}
