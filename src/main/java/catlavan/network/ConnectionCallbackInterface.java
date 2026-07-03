package catlavan.network;

import sg.lЫ;

public interface ConnectionCallbackInterface extends lЫ {
   void onFailure(HttpRequestImpl var1, Exception var2);

   void onSuccess(HttpRequestImpl var1, HttpRequestDescriptor var2);
}
