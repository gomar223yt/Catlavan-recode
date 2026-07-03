package catlavan.util;

import catlavan.event.Event;
import sg.ЗЖ;
import sg.йщ;
import sg.цМ;
import sg.弟l;

public class BlockInfoEntry extends Event {
   цМ blockPos;
   йщ category;
   ЗЖ subCategory;
   弟l data;

   public цМ getBlockPos() {
      return this.blockPos;
   }

   public void method1202(йщ var1) {
      this.category = var1;
   }

   public ЗЖ method1313() {
      return this.subCategory;
   }

   public 弟l getData() {
      return this.data;
   }

   public йщ getCategory() {
      return this.category;
   }

   public BlockInfoEntry(йщ var1, цМ var2, ЗЖ var3, 弟l var4) {
      this.category = var1;
      this.blockPos = var2;
      this.subCategory = var3;
      this.data = var4;
   }

   public void setBlockPos(цМ var1) {
      this.blockPos = var1;
   }
}
