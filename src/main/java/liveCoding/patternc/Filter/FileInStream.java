package liveCoding.patternc.Filter;

import java.io.IOException;
import java.io.RandomAccessFile;

public class FileInStream implements InStreamIf {
    private RandomAccessFile raf;

    public FileInStream(String filename) throws IOException {
        raf = new RandomAccessFile(filename, "r");
    }

    @Override
    public int read(byte[] array) throws IOException {
        return raf.read(array);
    }
}
