package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFlatMapMany<T, R> extends FluxFromMonoOperator<T, R> {
    public final Function<? super T, ? extends Publisher<? extends R>> i;

    public static final class FlatMapManyInner<R> implements InnerConsumer<R> {
        public final FlatMapManyMain<?, R> a;
        public final CoreSubscriber<? super R> b;

        public FlatMapManyInner(FlatMapManyMain<?, R> flatMapManyMain, CoreSubscriber<? super R> coreSubscriber) {
            this.a = flatMapManyMain;
            this.b = coreSubscriber;
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.b.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            this.b.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            this.b.onError(th);
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            this.b.onNext(r);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.a.b(subscription);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.a.d;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.a.e);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class FlatMapManyMain<T, R> implements InnerOperator<T, R> {
        public static final AtomicReferenceFieldUpdater<FlatMapManyMain, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(FlatMapManyMain.class, Subscription.class, "d");
        public static final AtomicLongFieldUpdater<FlatMapManyMain> h = AtomicLongFieldUpdater.newUpdater(FlatMapManyMain.class, "e");
        public final CoreSubscriber<? super R> a;
        public final Function<? super T, ? extends Publisher<? extends R>> b;
        public Subscription c;
        public volatile Subscription d;
        public volatile long e;
        public boolean f;

        public FlatMapManyMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Publisher<? extends R>> function) {
            this.a = coreSubscriber;
            this.b = function;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public void b(Subscription subscription) {
            if (Operators.setOnce(g, this, subscription)) {
                long andSet = h.getAndSet(this, 0L);
                if (andSet != 0) {
                    subscription.request(andSet);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.c.cancel();
            Operators.terminate(g, this);
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(Scannable.from(this.d));
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.f) {
                return;
            }
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.f) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.f = true;
            try {
                Publisher<? extends R> publisherApply = this.b.apply(t);
                Objects.requireNonNull(publisherApply, "The mapper returned a null Publisher.");
                Publisher<? extends R> publisher = publisherApply;
                if (!(publisher instanceof Callable)) {
                    publisher.subscribe(new FlatMapManyInner(this, this.a));
                    return;
                }
                try {
                    Object objCall = ((Callable) publisher).call();
                    if (objCall == null) {
                        this.a.onComplete();
                    } else {
                        b(Operators.scalarSubscription(this.a, objCall));
                    }
                } catch (Throwable th) {
                    CoreSubscriber<? super R> coreSubscriber = this.a;
                    coreSubscriber.onError(Operators.onOperatorError(this, th, t, coreSubscriber.currentContext()));
                }
            } catch (Throwable th2) {
                CoreSubscriber<? super R> coreSubscriber2 = this.a;
                coreSubscriber2.onError(Operators.onOperatorError(this, th2, t, coreSubscriber2.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                this.c = subscription;
                this.a.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            Subscription subscription = this.d;
            if (subscription != null) {
                subscription.request(j);
                return;
            }
            if (Operators.validate(j)) {
                AtomicLongFieldUpdater<FlatMapManyMain> atomicLongFieldUpdater = h;
                Operators.addCap(atomicLongFieldUpdater, this, j);
                Subscription subscription2 = this.d;
                if (subscription2 != null) {
                    long andSet = atomicLongFieldUpdater.getAndSet(this, 0L);
                    if (andSet != 0) {
                        subscription2.request(andSet);
                    }
                }
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoFlatMapMany(Mono<? extends T> mono, Function<? super T, ? extends Publisher<? extends R>> function) {
        super(mono);
        this.i = function;
    }

    @Override // reactor.core.publisher.FluxFromMonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.g, coreSubscriber, this.i, false, false)) {
            return null;
        }
        return new FlatMapManyMain(coreSubscriber, this.i);
    }
}
