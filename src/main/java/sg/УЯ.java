package sg;

import java.lang.constant.Constable;

public enum УЯ implements Constable, Comparable {
   static УЯ[] $VALUES = new УЯ[]{УЯ.SERVER_LIST, УЯ.PENDING_INVITE, УЯ.TRIAL_AVAILABLE, УЯ.LIVE_STATS, УЯ.UNREAD_NEWS};
   УЯ SERVER_LIST;
   УЯ PENDING_INVITE;
   УЯ TRIAL_AVAILABLE;
   УЯ LIVE_STATS;
   УЯ UNREAD_NEWS;

   public static void _ю/* $VF was: 9ю*/() {
      SERVER_LIST = new УЯ();
      PENDING_INVITE = new УЯ();
      TRIAL_AVAILABLE = new УЯ();
      LIVE_STATS = new УЯ();
      UNREAD_NEWS = new УЯ();
      $VALUES = $values();
   }
}
