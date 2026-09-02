package liveCoding.FlowApi.RxJava;

import liveCoding.FlowApi.TempInfo;
import rx.Observer;

public class TempObserver implements Observer<TempInfo> {
    @Override
    public void onCompleted() {
        System.out.println("onCompleted");
    }

    @Override
    public void onError(Throwable e) {
        System.out.println("onError");
    }

    @Override
    public void onNext(TempInfo tempInfo) {
        System.out.println(tempInfo);
    }
}
