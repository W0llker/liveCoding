package liveCoding.patternc.Filter;

import java.io.IOException;
import java.io.InputStream;

public abstract class FilterInStream implements InStreamIf {
    private InStreamIf in;

    public FilterInStream(InStreamIf in) {
        this.in = in;
    }

    @Override
    public int read(byte[] array) throws IOException {
        return in.read(array);
    }
}
