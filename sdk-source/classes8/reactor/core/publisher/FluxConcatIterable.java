package reactor.core.publisher;

import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxConcatIterable<T> extends Flux<T> implements SourceProducer<T> {
    public final Iterable<? extends Publisher<? extends T>> g;

    public static final class ConcatIterableSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public static final AtomicIntegerFieldUpdater<ConcatIterableSubscriber> q = AtomicIntegerFieldUpdater.newUpdater(ConcatIterableSubscriber.class, "o");
        public final Iterator<? extends Publisher<? extends T>> n;
        public volatile int o;
        public long p;

        public ConcatIterableSubscriber(CoreSubscriber<? super T> coreSubscriber, Iterator<? extends Publisher<? extends T>> it) {
            super(coreSubscriber);
            this.n = it;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (q.getAndIncrement(this) == 0) {
                Iterator<? extends Publisher<? extends T>> it = this.n;
                while (!isCancelled()) {
                    try {
                        boolean zHasNext = it.hasNext();
                        if (isCancelled()) {
                            return;
                        }
                        if (!zHasNext) {
                            this.a.onComplete();
                            return;
                        }
                        try {
                            Publisher<? extends T> next = this.n.next();
                            Objects.requireNonNull(next, "The Publisher returned by the iterator is null");
                            Publisher<? extends T> publisher = next;
                            if (isCancelled()) {
                                return;
                            }
                            long j = this.p;
                            if (j != 0) {
                                this.p = 0L;
                                s(j);
                            }
                            publisher.subscribe(this);
                            if (isCancelled() || q.decrementAndGet(this) == 0) {
                                return;
                            }
                        } catch (Throwable th) {
                            CoreSubscriber<? super O> coreSubscriber = this.a;
                            coreSubscriber.onError(Operators.onOperatorError(this, th, coreSubscriber.currentContext()));
                            return;
                        }
                    } catch (Throwable th2) {
                        onError(Operators.onOperatorError(this, th2, this.a.currentContext()));
                        return;
                    }
                }
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.p++;
            this.a.onNext((Object) t);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxConcatIterable(Iterable<? extends Publisher<? extends T>> iterable) {
        Objects.requireNonNull(iterable, "iterable");
        this.g = iterable;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        try {
            Iterator<? extends Publisher<? extends T>> it = this.g.iterator();
            Objects.requireNonNull(it, "The Iterator returned is null");
            ConcatIterableSubscriber concatIterableSubscriber = new ConcatIterableSubscriber(coreSubscriber, it);
            coreSubscriber.onSubscribe(concatIterableSubscriber);
            if (concatIterableSubscriber.isCancelled()) {
                return;
            }
            concatIterableSubscriber.onComplete();
        } catch (Throwable th) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }
}
