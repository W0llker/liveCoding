package liveCoding.patternc.Observer;

import java.io.File;

public class EmailNotificationListener implements EventListener {
    private String email;

    public EmailNotificationListener(String email) {
        this.email = email;
    }

    @Override
    public void update(String evenType, File file) {
        System.out.println("Email Notification Listener" + email + " EvenType " + evenType + " File " + file.getName());
    }
}
