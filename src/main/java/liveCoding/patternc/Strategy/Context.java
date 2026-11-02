package liveCoding.patternc.Strategy;

public class Context {
    private  Strategy strategy;
    public Context(Strategy str){
        this.strategy = str;
    }

    public Strategy getStrategy() {
        return strategy;
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    public void execute(int a){
        strategy.execute(a);
    }
}
