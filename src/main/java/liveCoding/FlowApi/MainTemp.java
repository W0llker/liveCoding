package liveCoding.FlowApi;

import java.util.concurrent.Flow;

public class MainTemp {
    static void main() {
        getTemp("New York").subscribe(new TempSubscriber());
    }
    private static Flow.Publisher<TempInfo> getTemp(String town) {
        return subscriber -> subscriber.onSubscribe(new TempSubscription(subscriber,town));
    }
}
