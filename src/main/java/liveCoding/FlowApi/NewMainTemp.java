package liveCoding.FlowApi;

import java.util.concurrent.Flow;

public class NewMainTemp {
    static void main() {
        getTemp("New York").subscribe(new TempSubscriber());
    }
    private static Flow.Publisher<TempInfo> getTemp(String town) {
        return subscriber -> {
            TempProcessor tempProcessor = new TempProcessor();
            tempProcessor.subscribe(subscriber);
            tempProcessor.onSubscribe(new TempSubscription(subscriber, town));
        };
    }
}
