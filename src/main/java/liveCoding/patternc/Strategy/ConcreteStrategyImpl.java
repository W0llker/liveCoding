package liveCoding.patternc.Strategy;

public class ConcreteStrategyImpl implements Strategy{
    @Override
    public void execute(int a) {
        System.out.println(a);
    }
}
