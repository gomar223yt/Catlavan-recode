package sg;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.function.Function;

public final class жэ implements Function {
   4ч stateContainer;
   Gson gson = new GsonBuilder()
      .registerTypeAdapter(3Ц.class, new Хс())
      .registerTypeAdapter(УИ.class, new Ог())
      .registerTypeAdapter(т必.class, new СЦ())
      .registerTypeAdapter(Йш.class, new Б必(this))
      .registerTypeAdapter(IЬ.class, new а弟())
      .create();

   public 4ч getStateContainer() {
      return this.stateContainer;
   }

   public void setStateContainer(4ч var1) {
      this.stateContainer = var1;
   }
}
