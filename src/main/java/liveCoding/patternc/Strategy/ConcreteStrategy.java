package liveCoding.patternc.Strategy;

public class ConcreteStrategy implements Strategy{
    @Override
    public void execute(int a) {
        System.out.println("Такой вывод ConcreteStrategy execute " + a);
    }
}
