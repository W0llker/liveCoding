package liveCoding.patternc.Facad;

public class CodecFactory {
    public static Codec extract(VideoFile videoFile) {
        String type = videoFile.getCodecType();
        if (type.equals("MPEG4"))
            return new MPEG4CompressionCodec();
        else
            return new OggCompressionCodec();
    }
}
