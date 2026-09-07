package liveCoding.patternc.ChainOfResponsibility;

public abstract class Middleware {
    private Middleware nextMiddleware;

    public static Middleware link(Middleware nextMiddleware, Middleware... middleware) {
        Middleware head = nextMiddleware;
        for (Middleware m : middleware) {
            head.nextMiddleware = m;
            head = head.nextMiddleware;
        }
        return nextMiddleware;
    }

    public abstract boolean check(String email, String password);

    protected boolean checkNext(String email, String password) {
        if(nextMiddleware == null)
            return true;
        return nextMiddleware.check(email, password);
    }
}
