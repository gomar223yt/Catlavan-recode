package catlavan.config;

import catlavan.event.Event;
import catlavan.util.McContextHolder;
import sg.ЪЮ;
import sg.ск;

public class SettingNode extends Event implements McContextHolder {
   public SettingNode(ск var1, ЪЮ var2, int var3, float var4) {
      this.к = var1;
      this.а = var2;
      this.тх = var3;
      this.КЬ = var4;
   }

   public void setScale(float var1) {
      this.КЬ = var1;
   }

   public ЪЮ getParent() {
      return this.а;
   }

   public ск getCategory() {
      return this.к;
   }

   public int getIndex() {
      return this.тх;
   }

   public float getScale() {
      return this.КЬ;
   }
}
