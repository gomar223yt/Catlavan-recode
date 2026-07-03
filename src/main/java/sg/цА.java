package sg;

import java.lang.constant.Constable;

enum цА implements Constable, Comparable {
   цА[] $VALUES;
   цА HELLO;
   цА KEY;
   цА AUTHENTICATING;
   цА NEGOTIATING;
   цА READY_TO_ACCEPT;
   цА DELAY_ACCEPT;
   цА ACCEPTED;

   public static void Мй() {
      HELLO = new цА();
      KEY = new цА();
      AUTHENTICATING = new цА();
      NEGOTIATING = new цА();
      READY_TO_ACCEPT = new цА();
      DELAY_ACCEPT = new цА();
      ACCEPTED = new цА();
      $VALUES = $values();
   }
}
