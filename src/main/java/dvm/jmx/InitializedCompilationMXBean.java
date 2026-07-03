package dvm.jmx;

import java.lang.management.CompilationMXBean;
import java.lang.management.PlatformManagedObject;
import javax.management.ObjectName;

public class InitializedCompilationMXBean implements PlatformManagedObject, CompilationMXBean {
   @Override
   public String getName() {
      return "privet";
   }

   @Override
   public boolean isCompilationTimeMonitoringSupported() {
      return false;
   }

   @Override
   public long getTotalCompilationTime() {
      return 0L;
   }

   @Override
   public ObjectName getObjectName() {
      return new ObjectName("dvm-compilation-mx-bean");
   }
}
