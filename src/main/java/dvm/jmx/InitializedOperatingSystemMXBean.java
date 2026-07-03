package dvm.jmx;

import java.lang.management.OperatingSystemMXBean;
import java.lang.management.PlatformManagedObject;
import javax.management.ObjectName;

public class InitializedOperatingSystemMXBean implements PlatformManagedObject, OperatingSystemMXBean {
   @Override
   public String getName() {
      return "winda";
   }

   @Override
   public String getArch() {
      return "26";
   }

   @Override
   public String getVersion() {
      return "42";
   }

   @Override
   public int getAvailableProcessors() {
      return Runtime.getRuntime().availableProcessors();
   }

   @Override
   public double getSystemLoadAverage() {
      return 0.0;
   }

   @Override
   public ObjectName getObjectName() {
      return new ObjectName("dvm-os-mx-bean");
   }
}
