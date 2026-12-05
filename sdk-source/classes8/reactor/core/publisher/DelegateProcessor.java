package reactor.core.publisher;

import java.util.Objects;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
@Deprecated
final class DelegateProcessor<IN, OUT> extends FluxProcessor<IN, OUT> {
    public final Publisher<OUT> g;
    public final Subscriber<IN> h;

    public DelegateProcessor(Publisher<OUT> publisher, Subscriber<IN> subscriber) {
        Objects.requireNonNull(publisher, "Downstream must not be null");
        this.g = publisher;
        Objects.requireNonNull(subscriber, "Upstream must not be null");
        this.h = subscriber;
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.CoreSubscriber
    public Context currentContext() {
        Subscriber<IN> subscriber = this.h;
        return subscriber instanceof CoreSubscriber ? ((CoreSubscriber) subscriber).currentContext() : Context.empty();
    }

    @Override // reactor.core.publisher.FluxProcessor
    public int getBufferSize() {
        return ((Integer) Scannable.from(this.h).scanOrDefault(Scannable.Attr.CAPACITY, Integer.valueOf(super.getBufferSize()))).intValue();
    }

    @Override // reactor.core.publisher.FluxProcessor
    @Nullable
    public Throwable getError() {
        return (Throwable) Scannable.from(this.h).scanOrDefault(Scannable.Attr.ERROR, super.getError());
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        return Scannable.from(this.h).inners();
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isSerialized() {
        Subscriber<IN> subscriber = this.h;
        return (subscriber instanceof SerializedSubscriber) || ((subscriber instanceof FluxProcessor) && ((FluxProcessor) subscriber).isSerialized());
    }

    @Override // reactor.core.publisher.FluxProcessor
    public boolean isTerminated() {
        return ((Boolean) Scannable.from(this.h).scanOrDefault(Scannable.Attr.TERMINATED, Boolean.valueOf(super.isTerminated()))).booleanValue();
    }

    @Override // org.reactivestreams.Subscriber
    public void onComplete() {
        this.h.onComplete();
    }

    @Override // org.reactivestreams.Subscriber
    public void onError(Throwable th) {
        this.h.onError(th);
    }

    @Override // org.reactivestreams.Subscriber
    public void onNext(IN in) {
        this.h.onNext(in);
    }

    @Override // org.reactivestreams.Subscriber
    public void onSubscribe(Subscription subscription) {
        this.h.onSubscribe(subscription);
    }

    @Override // reactor.core.publisher.FluxProcessor, reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.PARENT ? this.g : Scannable.from(this.h).scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super OUT> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        this.g.subscribe(coreSubscriber);
    }
}
