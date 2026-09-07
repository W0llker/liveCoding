package liveCoding.patternc.Facad;

import java.io.File;

public class Demo {
    VideoConversionFacade conversionFacade = new VideoConversionFacade();
    File mp4 = conversionFacade.convertVideo("youtube.ogg","mp4");
}
