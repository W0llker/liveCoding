package liveCoding.patternc.Facad;

import java.io.File;

public class VideoConversionFacade {
    public File convertVideo(String fileName, String format) {
        System.out.println("convert video");
        VideoFile videoFile = new VideoFile(fileName);
        Codec sourceCodec = CodecFactory.extract(videoFile);
        Codec destinationCodec;
        if (format.equals("mp4"))
            destinationCodec = new MPEG4CompressionCodec();
        else
            destinationCodec = new OggCompressionCodec();
        VideoFile buffer = BitrateReader.read(videoFile);
        VideoFile intermediateResult = BitrateReader.convert(buffer);

        File result = (new AudioMixer().fix(intermediateResult));
        return result;
    }
}
