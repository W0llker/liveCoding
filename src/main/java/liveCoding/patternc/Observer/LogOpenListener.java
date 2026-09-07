package liveCoding.patternc.Observer;

import java.io.File;

public class LogOpenListener implements EventListener {
    private File log;
    public LogOpenListener(String fileName) {
        this.log = new File(fileName);
    }
    @Override
    public void update(String evenType, File file) {
        System.out.println("LogOpenListener update" + log + " evenType " + evenType + " file " + file.getName());
    }
}
