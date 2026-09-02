package liveCoding.patternc.AbstractFactory;

public class Application {
    private OrderCoffeeForm orderCoffeeForm;

    public void drawOrderCoffeeForm() {
        GUIFactory guiFactory = null;
        String osName = System.getProperty("os.name").toLowerCase();
        if (osName.startsWith("win"))
            guiFactory = new WindowsGUIFactory();
        else if (osName.startsWith("mac"))
            guiFactory = new MacGUIFactory();
        else System.out.println("Unsupported Operating System");
        orderCoffeeForm = new OrderCoffeeForm(guiFactory);
    }

    static void main() {
        Application app = new Application();
        app.drawOrderCoffeeForm();
    }
}
