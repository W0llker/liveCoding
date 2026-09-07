package liveCoding.patternc.Observer;

import java.io.File;

public class Editor {
    public EventManager manager;
    private File file;

    public Editor() {
        this.manager = new EventManager("open", "save");
    }

    public void openFile(String fileName) {
        this.file = new File(fileName);
        manager.notifyEvent("open", file);
    }

    public void saveFile() {
        if (this.file != null)
            manager.notifyEvent("save", file);
        else
            throw new NullPointerException("file is null");
    }
}
