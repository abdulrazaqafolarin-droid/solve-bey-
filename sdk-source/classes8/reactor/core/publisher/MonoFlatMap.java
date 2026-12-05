package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFlatMap<T, R> extends InternalMonoOperator<T, R> implements Fuseable {
    public final Function<? super T, ? extends Mono<? extends R>> c;

    public static final class FlatMapInner<R> implements InnerConsumer<R> {
        public static final AtomicReferenceFieldUpdater<FlatMapInner, Subscription> d = AtomicReferenceFieldUpdater.newUpdater(FlatMapInner.class, Subscription.class, "b");
        public final FlatMapMain<?, R> a;
        public volatile Subscription b;
        public boolean c;

        public FlatMapInner(FlatMapMain<?, R> flatMapMain) {
            this.a = flatMapMain;
        }

        public void b() {
            Operators.terminate(d, this);
        }

        @Override // reactor.core.CoreSubscriber
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.u(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(R r) {
            if (this.c) {
                Operators.onNextDropped(r, this.a.currentContext());
            } else {
                this.c = true;
                this.a.complete(r);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(d, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.b;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.b == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }
    }

    public static final class FlatMapMain<T, R> extends Operators.MonoSubscriber<T, R> {
        public static final AtomicReferenceFieldUpdater<FlatMapMain, Subscription> g = AtomicReferenceFieldUpdater.newUpdater(FlatMapMain.class, Subscription.class, "f");
        public final Function<? super T, ? extends Mono<? extends R>> c;
        public final FlatMapInner<R> d;
        public boolean e;
        public volatile Subscription f;

        public FlatMapMain(CoreSubscriber<? super R> coreSubscriber, Function<? super T, ? extends Mono<? extends R>> function) {
            super(coreSubscriber);
            this.c = function;
            this.d = new FlatMapInner<>(this);
        }

        public void b() {
            this.actual.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            Operators.terminate(g, this);
            this.d.b();
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            return Stream.of(this.d);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.actual.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            } else {
                this.e = true;
                this.actual.onError(th);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            this.e = true;
            try {
                CorePublisher corePublisher = (Mono<? extends R>) this.c.apply(t);
                Objects.requireNonNull(corePublisher, "The mapper returned a null Mono");
                CorePublisher corePublisher2 = (Mono) corePublisher;
                if (!(corePublisher2 instanceof Callable)) {
                    try {
                        corePublisher2.subscribe((CoreSubscriber) this.d);
                        return;
                    } catch (Throwable th) {
                        CoreSubscriber<? super O> coreSubscriber = this.actual;
                        coreSubscriber.onError(Operators.onOperatorError(this, th, t, coreSubscriber.currentContext()));
                        return;
                    }
                }
                try {
                    Object objCall = ((Callable) corePublisher2).call();
                    if (objCall == null) {
                        this.actual.onComplete();
                    } else {
                        complete(objCall);
                    }
                } catch (Throwable th2) {
                    this.actual.onError(Operators.onOperatorError(this.f, th2, t, this.actual.currentContext()));
                }
            } catch (Throwable th3) {
                this.actual.onError(Operators.onOperatorError(this.f, th3, t, this.actual.currentContext()));
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(g, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(Throwable th) {
            this.actual.onError(th);
        }
    }

    public MonoFlatMap(Mono<? extends T> mono, Function<? super T, ? extends Mono<? extends R>> function) {
        super(mono);
        Objects.requireNonNull(function, "mapper");
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        if (FluxFlatMap.O1(this.source, coreSubscriber, this.c, true, false)) {
            return null;
        }
        FlatMapMain flatMapMain = new FlatMapMain(coreSubscriber, this.c);
        coreSubscriber.onSubscribe(flatMapMain);
        return flatMapMain;
    }
}
