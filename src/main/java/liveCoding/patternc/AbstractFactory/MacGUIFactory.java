package liveCoding.patternc.AbstractFactory;

public class MacGUIFactory implements GUIFactory {
    @Override
    public Button createButton() {
        System.out.println("Create Button in Mac");
        return new MacButton();
    }

    @Override
    public Select createSelect() {
        System.out.println("Create Select in Mac");
        return new MacSelect();
    }
}
