package liveCoding.patternc.AbstractFactory;

public class OrderCoffeeForm {
    public final Button orderButton;
    public final Select orderSelect;

    public OrderCoffeeForm(GUIFactory guiFactory) {
        System.out.println("Create Order Coffee Form");
        orderButton = guiFactory.createButton();
        orderSelect = guiFactory.createSelect();
    }
}
