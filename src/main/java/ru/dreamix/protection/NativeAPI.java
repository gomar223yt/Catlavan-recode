package ru.dreamix.protection;

import java.lang.constant.Constable;
import ru.dreamix.protection.enums.Role;

public class NativeAPI implements Constable, Comparable {
   public static native int getUserIdentifier();

   public static native String getUserName();

   public static native String getUserSubscribeTill();

   public static native Role getRole();
}
