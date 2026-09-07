package liveCoding.patternc.Facad;

public class VideoFile {
    private String fileName;
    private String codecType;

    public VideoFile(String fileName) {
        this.codecType = fileName.substring(fileName.indexOf(".")+ 1);
        this.fileName = fileName;
    }

    public String getFileName() {
        return fileName;
    }
    public String getCodecType() {
        return codecType;
    }
}
