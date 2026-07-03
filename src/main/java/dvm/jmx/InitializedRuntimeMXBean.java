package dvm.jmx;

import java.lang.management.PlatformManagedObject;
import java.lang.management.RuntimeMXBean;
import java.util.List;
import java.util.Map;
import javax.management.ObjectName;

public class InitializedRuntimeMXBean implements PlatformManagedObject, RuntimeMXBean {
   static long startTime = System.currentTimeMillis();

   @Override
   public String getName() {
      return this.getPid() + "@sk3dguard-production-vm";
   }

   @Override
   public String getVmName() {
      return "sk3dguard-production-vm";
   }

   @Override
   public String getVmVendor() {
      return "sk3dguard-production-vm";
   }

   @Override
   public String getVmVersion() {
      return "23";
   }

   @Override
   public String getSpecName() {
      return "sk3dguard-production-vm";
   }

   @Override
   public String getSpecVendor() {
      return "sk3dguard-production-vm";
   }

   @Override
   public String getSpecVersion() {
      return "0";
   }

   @Override
   public String getManagementSpecVersion() {
      return "0";
   }

   @Override
   public String getClassPath() {
      return "nety";
   }

   @Override
   public String getLibraryPath() {
      return "nety";
   }

   @Override
   public boolean isBootClassPathSupported() {
      return true;
   }

   @Override
   public String getBootClassPath() {
      return "nety";
   }

   @Override
   public List getInputArguments() {
      return List.of();
   }

   @Override
   public long getUptime() {
      return System.currentTimeMillis() - startTime;
   }

   @Override
   public long getStartTime() {
      return startTime;
   }

   @Override
   public Map getSystemProperties() {
      return Map.of();
   }

   @Override
   public ObjectName getObjectName() {
      return null;
   }
}
