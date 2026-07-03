package sg;

import com.google.common.collect.Lists;
import java.util.List;
import java.util.Spliterator;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class l implements Spliterator {
   List cachedValues = Lists.newArrayList();
   Spliterator spliterator;

   public Stream createStream() {
      return StreamSupport.stream(new 弟а(this, Long.MAX_VALUE, 0), false);
   }

   public l(Stream var1) {
      this.spliterator = var1.spliterator();
   }
}
