package catlavan.util;

import catlavan.event.Event;
import sg.Лм;
import sg.ск;
import sg.цМ;

public class BiomeDataEntry extends Event {
   public цМ getPosition() {
      return this.т;
   }

   public BiomeDataEntry(Лм var1, цМ var2, ск var3) {
      this.й = var1;
      this.т = var2;
      this.ы = var3;
   }

   public Лм method3276() {
      return this.й;
   }

   public ск getKey() {
      return this.ы;
   }
}
