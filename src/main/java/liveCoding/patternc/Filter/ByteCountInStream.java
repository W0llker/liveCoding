package liveCoding.patternc.Filter;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public class ByteCountInStream extends FilterInStream {
    private long byteCount = 0;

    public ByteCountInStream(InStreamIf in) {
        super(in);
    }
    @Override
    public int read(byte[] array) throws IOException {
        int count;
        count = super.read(array);
        if (count > 0) {
            byteCount += count;
        }
        return count;
    }

    public long getByteCount() {
        return byteCount;
    }
}
