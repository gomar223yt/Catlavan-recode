package catlavan.render;

import java.lang.constant.Constable;

public enum RenderPhase implements Constable, Comparable {
   static RenderPhase[] $VALUES = new RenderPhase[]{RenderPhase.S, RenderPhase.T, RenderPhase.R, RenderPhase.Q};
   RenderPhase S;
   RenderPhase T;
   RenderPhase R;
   RenderPhase Q;

   public static void init() {
      S = new RenderPhase();
      T = new RenderPhase();
      R = new RenderPhase();
      Q = new RenderPhase();
      $VALUES = $values();
   }
}
