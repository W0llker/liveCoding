package liveCoding.patternc.factoryMethod;

public class CoffeeShop {
    private final SimpleCoffeeFactory simpleCoffeeFactory;

    public CoffeeShop(SimpleCoffeeFactory simpleCoffeeFactory) {
        this.simpleCoffeeFactory = simpleCoffeeFactory;
    }

    public Coffee orderCoffee(CoffeeType coffeeType) {
        Coffee coffee = simpleCoffeeFactory.createCoffee(coffeeType);
        coffee.grindCoffee();
        coffee.makeCoffee();
        coffee.pourIntoCup();
        return coffee;

    }
}
