package liveCoding.patternc.Observer;

import java.io.IOException;

public class Demo {
    static void main() {
        Editor editor = new Editor();
        editor.manager.subscribeEvent("open", new LogOpenListener("file.txt"));
        editor.manager.subscribeEvent("save", new EmailNotificationListener("reklowwolker@gmail.com"));

        try {
            editor.openFile("test.txt");
            editor.saveFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
