package liveCoding.patternc.factoryMethod;

public class SimpleCoffeeFactory {
    public Coffee createCoffee(CoffeeType coffeeType) {
        Coffee coffee = null;
        switch (coffeeType) {
            case AMERICANO -> coffee = new Americano();
            case CAPPUCCINO -> coffee = new Cappuccino();
            default -> throw new IllegalArgumentException("Invalid coffeeType");
        }
        return coffee;
    }
}
