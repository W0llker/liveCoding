package liveCoding.patternc.ChainOfResponsibility;

public class ThrottlingMiddleware extends Middleware {
    private int requestPerMinute;
    private int request;
    private long currentTime;

    @Override
    public boolean check(String email, String password) {
        if (System.currentTimeMillis() > currentTime + 60 * 1000) {
            request=0;
            currentTime = System.currentTimeMillis();
        }
        request++;

        if(request>requestPerMinute) {
            System.out.println("Request limit");
            System.exit(1);
        }
        return checkNext(email,password);
    }

    public ThrottlingMiddleware(int requestPerMinute) {
        this.requestPerMinute = requestPerMinute;
        this.currentTime = System.currentTimeMillis();


    }
}
