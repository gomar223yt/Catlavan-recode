package catlavan.module.combat;

import catlavan.event.Event;
import catlavan.render.MatrixStack;
import java.util.Comparator;
import sg.Ф8;
import sg.пЪ;

public class TargetComparator extends Event implements Comparator {
   float threshold;
   пЪ targetSelector;
   MatrixStack range;
   Ф8 sortKey;
   int sortMode;

   public TargetComparator(float var1, MatrixStack var2, пЪ var3, Ф8 var4, int var5) {
      this.threshold = var1;
      this.targetSelector = var3;
      this.range = var2;
      this.sortKey = var4;
      this.sortMode = var5;
   }
}
