package dvm.internal.misc;

import java.lang.constant.Constable;

public class VM implements Constable, Comparable {
   public static native boolean initialize(byte[] var0);

   public static native void identifyKlass(Class var0, String var1);

   public static native void closeLauncherWeb();
}
