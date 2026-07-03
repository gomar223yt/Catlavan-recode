package dvm.jmx;

import java.lang.management.MemoryMXBean;
import java.lang.management.MemoryUsage;
import java.lang.management.PlatformManagedObject;
import javax.management.ObjectName;

public class InitializedMemoryMXBean implements PlatformManagedObject, MemoryMXBean {
   MemoryUsage STATIC_MEMORY_USAGE;

   @Override
   public int getObjectPendingFinalizationCount() {
      return 0;
   }

   @Override
   public MemoryUsage getHeapMemoryUsage() {
      return STATIC_MEMORY_USAGE;
   }

   @Override
   public MemoryUsage getNonHeapMemoryUsage() {
      return STATIC_MEMORY_USAGE;
   }

   @Override
   public boolean isVerbose() {
      return false;
   }

   @Override
   public void setVerbose(boolean var1) {
   }

   @Override
   public void gc() {
      System.out.println("кто вызвал этот гарбейдж коллектор??");
   }

   @Override
   public ObjectName getObjectName() {
      return new ObjectName("dvm-memory-mx-bean");
   }
}
