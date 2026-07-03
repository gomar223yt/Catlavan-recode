package sg;

import com.viaversion.viaversion.api.platform.PlatformTask;
import com.viaversion.viaversion.api.scheduler.Task;
import com.viaversion.viaversion.api.scheduler.TaskStatus;

public class хЙ implements PlatformTask {
   Task й;

   public Task getObject() {
      return this.й;
   }

   public void cancel() {
      this.й.cancel();
   }

   public хЙ(Task var1) {
      this.й = var1;
   }

   public TaskStatus getStatus() {
      return this.getObject().status();
   }
}
