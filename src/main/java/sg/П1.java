package sg;

public interface П1 extends AutoCloseable {
   void markDirty();

   Хп getVertexShaderLoader();

   int getProgram();

   Хп getFragmentShaderLoader();
}
