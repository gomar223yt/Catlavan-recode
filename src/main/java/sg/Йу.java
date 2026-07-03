package sg;

import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;

public interface Йу extends Ц2 {
   Ьо getResource(до var1);

   Set getResourceNamespaces();

   List getAllResources(до var1);

   Collection getAllResourceLocations(String var1, Predicate var2);

   boolean hasResource(до var1);

   Stream getResourcePackStream();
}
