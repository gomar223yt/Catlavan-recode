package dvm.jmx;

import java.lang.management.ClassLoadingMXBean;
import java.lang.management.PlatformManagedObject;
import javax.management.ObjectName;

public class InitializedClassLoadingMXBean implements PlatformManagedObject, ClassLoadingMXBean {
   @Override
   public long getTotalLoadedClassCount() {
      return 0L;
   }

   @Override
   public int getLoadedClassCount() {
      return 0;
   }

   @Override
   public long getUnloadedClassCount() {
      return 0L;
   }

   @Override
   public boolean isVerbose() {
      return false;
   }

   @Override
   public void setVerbose(boolean var1) {
   }

   @Override
   public ObjectName getObjectName() {
      return new ObjectName("dvm-class-loading-mx-bean");
   }
}
