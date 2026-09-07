package liveCoding.patternc.Observer;

import java.io.File;

public interface EventListener {
    void update(String evenType, File file);
}
