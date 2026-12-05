package reactor.core.publisher;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class BlockingFirstSubscriber<T> extends BlockingSingleSubscriber<T> {
    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        if (this.a == null) {
            this.b = th;
        }
        countDown();
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(T t) {
        if (this.a == null) {
            this.a = t;
            dispose();
            countDown();
        }
    }

    @Override // reactor.core.Scannable
    public String stepName() {
        return "blockFirst";
    }
}
