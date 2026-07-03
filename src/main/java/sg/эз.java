package sg;

import com.google.gson.JsonObject;

public abstract class эз implements lЫ {
   до criterion;
   дН playerCondition;

   @Override
   public String toString() {
      return "AbstractCriterionInstance{criterion=" + this.criterion + "}";
   }

   @Override
   public JsonObject serialize(цЗ var1) {
      JsonObject var2 = new JsonObject();
      var2.add("player", this.playerCondition.serializeConditions(var1));
      return var2;
   }

   @Override
   public до getId() {
      return this.criterion;
   }

   public эз(до var1, дН var2) {
      this.criterion = var1;
      this.playerCondition = var2;
   }

   protected дН getPlayerCondition() {
      return this.playerCondition;
   }
}
