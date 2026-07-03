package catlavan.network;

import java.util.Map;

class SyncResponseHandler implements ConnectionCallbackInterface {
   Map resultMap;

   SyncResponseHandler(Map var1) {
      this.resultMap = var1;
      super();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onFailure(HttpRequestImpl var1, Exception var2) {
      Map var3 = this.resultMap;
      synchronized (this.resultMap){} // $VF: monitorenter 
      this.resultMap.put("Exception", var2);
      this.resultMap.notifyAll();
      // $VF: monitorexit
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onSuccess(HttpRequestImpl var1, HttpRequestDescriptor var2) {
      Map var3 = this.resultMap;
      synchronized (this.resultMap){} // $VF: monitorenter 
      this.resultMap.put("Response", var2);
      this.resultMap.notifyAll();
      // $VF: monitorexit
   }
}
