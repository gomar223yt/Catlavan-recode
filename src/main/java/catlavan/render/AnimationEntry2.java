package catlavan.render;

import sg.3й;
import sg.Рр;
import sg.衣х;

public class AnimationEntry2 {
   public void setContext(衣х var1) {
      this.ф = var1;
   }

   public int getFrameCount() {
      return this.к3;
   }

   public void setNextNode(3й var1) {
      this.Ъ = var1;
   }

   public int getId() {
      return this.кO;
   }

   public void onStart() {
   }

   public void setFrameCount(int var1) {
      this.к3 = var1;
   }

   public 3й method7782() {
      return this.Ъ;
   }

   public void clearAll() {
      this.й = null;
      this.Ъ = null;
      this.ф = null;
   }

   public String getName() {
      return this.йЛ;
   }

   public int getFlag() {
      return this.к衣;
   }

   public 3й getNextNode() {
      return this.й;
   }

   public void setId(int var1) {
      this.кO = var1;
   }

   public 衣х getContext() {
      return this.ф;
   }

   public void resetCounters() {
      this.кO = 0;
      this.к3 = 0;
   }

   public void setFlag(int var1) {
      this.к衣 = var1;
   }

   public void setPrevNode(3й var1) {
      this.й = var1;
   }

   public AnimationEntry2(String var1, Рр var2) {
      this.йЛ = var1;
      this.й = var2;
   }

   public Рр getLinkedEntry() {
      return this.й;
   }

   public boolean hasFlag() {
      return this.к衣 != 0;
   }

   @Override
   public String toString() {
      return "name: " + this.йЛ + ", id: " + this.кO;
   }
}
