package sg;

import java.nio.ByteBuffer;
import java.util.function.Supplier;
import javax.sound.sampled.AudioFormat;

public interface Ч4 extends Supplier {
   ByteBuffer readOggSoundWithCapacity(int var1);

   AudioFormat getAudioFormat();
}
