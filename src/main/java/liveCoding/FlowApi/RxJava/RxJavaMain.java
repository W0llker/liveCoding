package liveCoding.FlowApi.RxJava;


import liveCoding.FlowApi.TempInfo;
import rx.Observable;

import java.util.concurrent.TimeUnit;

public class RxJavaMain {
    static void main() {
        Observable<String> observable = Observable.just("Hello", "World");
        Observable<Long> observable2 = Observable.interval(0, TimeUnit.SECONDS);

        Observable<TempInfo> tempInfoObservable = getTemp("NewYork");
        tempInfoObservable.toBlocking().subscribe(new TempObserver());
    }

    public static Observable<TempInfo> getTemp(String town) {
        return Observable.create(emitter ->
                Observable.interval(1, TimeUnit.SECONDS)
                        .subscribe(i -> {
                            if (!emitter.isUnsubscribed()) {
                                if (i >= 5)
                                    emitter.onCompleted();
                                else {
                                    try {
                                        emitter.onNext(TempInfo.fetch(town));
                                    } catch (Exception e) {
                                        emitter.onError(e);
                                    }
                                }
                            }
                        }));
    }
}
