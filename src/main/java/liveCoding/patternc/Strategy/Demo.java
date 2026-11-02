package liveCoding.patternc.Strategy;

public class Demo {
    static void main() {
        Context context = new Context(new ConcreteStrategyImpl());
        context.execute(3);

        context.setStrategy(new ConcreteStrategy());
        context.execute(2);
    }
}
