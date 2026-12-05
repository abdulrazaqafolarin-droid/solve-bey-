package reactor.core.publisher;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class BlockingLastSubscriber<T> extends BlockingSingleSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.a = null;
        this.b = th;
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        this.a = t;
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return "blockLast";
    }
}
