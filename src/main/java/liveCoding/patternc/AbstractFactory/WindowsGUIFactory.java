package liveCoding.patternc.AbstractFactory;

public class WindowsGUIFactory implements GUIFactory {
    @Override
    public Button createButton() {
        System.out.println("Create Button in Windows");
        return new WindowsButton();
    }

    @Override
    public Select createSelect() {
        System.out.println("Create Select in Windows");
        return new WindowsSelect();
    }
}
