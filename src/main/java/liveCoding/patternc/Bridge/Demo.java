package liveCoding.patternc.Bridge;

public class Demo {
    static void main() {
        Radio radio = new Radio();
        BasicRemote basicRemote = new BasicRemote(radio);
        radio.printStatus();
        basicRemote.channelUp();
        basicRemote.volumeUp();
        basicRemote.power();
        radio.printStatus();
    }
}
