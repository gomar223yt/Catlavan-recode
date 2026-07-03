package dvm.jmx;

import com.sun.management.HotSpotDiagnosticMXBean;
import com.sun.management.VMOption;
import com.sun.management.VMOption.Origin;
import java.lang.management.PlatformManagedObject;
import java.util.List;
import javax.management.ObjectName;

public class InitializedHotSpotDiagnosticMXBean implements PlatformManagedObject, HotSpotDiagnosticMXBean {
   @Override
   public void dumpHeap(String var1, boolean var2) {
   }

   @Override
   public List getDiagnosticOptions() {
      return List.of();
   }

   @Override
   public VMOption getVMOption(String var1) {
      return var1.equals("UseFMA")
         ? new VMOption(null, String.valueOf(this.isFmaSupported()), false, Origin.DEFAULT)
         : new VMOption(null, "8", false, Origin.DEFAULT);
   }

   @Override
   public void setVMOption(String var1, String var2) {
   }

   @Override
   public ObjectName getObjectName() {
      return new ObjectName("dvm-hotspot-diagnostic-bean");
   }

   private native boolean isFmaSupported();
}
