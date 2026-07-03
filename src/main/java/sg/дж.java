package sg;

import java.util.function.Consumer;

public interface дж extends Consumer {
   boolean isBoundingBoxInFrustum(эл var1);

   void setCameraPosition(double var1, double var3, double var5);

   boolean isBoxInFrustumFully(double var1, double var3, double var5, double var7, double var9, double var11);
}
