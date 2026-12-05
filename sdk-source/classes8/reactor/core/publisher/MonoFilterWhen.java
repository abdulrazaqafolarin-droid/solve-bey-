package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Function;
import java.util.stream.Stream;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class MonoFilterWhen<T> extends InternalMonoOperator<T, T> {
    public final Function<? super T, ? extends Publisher<Boolean>> c;

    public static final class FilterWhenInner implements InnerConsumer<Boolean> {
        public static final AtomicReferenceFieldUpdater<FilterWhenInner, Subscription> e = AtomicReferenceFieldUpdater.newUpdater(FilterWhenInner.class, Subscription.class, "d");
        public final MonoFilterWhenMain<?> a;
        public final boolean b;
        public boolean c;
        public volatile Subscription d;

        public FilterWhenInner(MonoFilterWhenMain<?> monoFilterWhenMain, boolean z) {
            this.a = monoFilterWhenMain;
            this.b = z;
        }

        public void b() {
            Operators.terminate(e, this);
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
            this.a.u(null);
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.a(th);
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.setOnce(e, this, subscription)) {
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            if (attr == Scannable.Attr.ACTUAL) {
                return this.a;
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.d == Operators.cancelledSubscription());
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.PREFETCH) {
                return Integer.MAX_VALUE;
            }
            if (attr == Scannable.Attr.REQUESTED_FROM_DOWNSTREAM) {
                return Long.valueOf(this.c ? 0L : 1L);
            }
            if (attr == Scannable.Attr.RUN_STYLE) {
                return Scannable.Attr.RunStyle.SYNC;
            }
            return null;
        }

        @Override // org.reactivestreams.Subscriber
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public void onNext(Boolean bool) {
            if (this.c) {
                return;
            }
            if (this.b) {
                this.d.cancel();
            }
            this.c = true;
            this.a.u(bool);
        }
    }

    public static final class MonoFilterWhenMain<T> extends Operators.MonoSubscriber<T, T> {
        public static final AtomicReferenceFieldUpdater<MonoFilterWhenMain, FilterWhenInner> g = AtomicReferenceFieldUpdater.newUpdater(MonoFilterWhenMain.class, FilterWhenInner.class, "f");
        public static final FilterWhenInner h = new FilterWhenInner(null, false);
        public final Function<? super T, ? extends Publisher<Boolean>> c;
        public boolean d;
        public Subscription e;
        public volatile FilterWhenInner f;

        public MonoFilterWhenMain(CoreSubscriber<? super T> coreSubscriber, Function<? super T, ? extends Publisher<Boolean>> function) {
            super(coreSubscriber);
            this.c = function;
        }

        public void a(Throwable th) {
            super.onError(th);
            discard(this.value);
        }

        public void b() {
            FilterWhenInner andSet;
            FilterWhenInner filterWhenInner = this.f;
            FilterWhenInner filterWhenInner2 = h;
            if (filterWhenInner == filterWhenInner2 || (andSet = g.getAndSet(this, filterWhenInner2)) == null || andSet == filterWhenInner2) {
                return;
            }
            andSet.b();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            if (this.a != 4) {
                super.cancel();
                this.e.cancel();
                b();
            }
        }

        @Override // reactor.core.Scannable
        public Stream<? extends Scannable> inners() {
            FilterWhenInner filterWhenInner = this.f;
            return filterWhenInner == null ? Stream.empty() : Stream.of(filterWhenInner);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            super.onComplete();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.d = true;
            setValue(t);
            try {
                Publisher<Boolean> publisherApply = this.c.apply(t);
                Objects.requireNonNull(publisherApply, "The asyncPredicate returned a null value");
                Publisher<Boolean> publisher = publisherApply;
                if (!(publisher instanceof Callable)) {
                    FilterWhenInner filterWhenInner = new FilterWhenInner(this, true ^ (publisher instanceof Mono));
                    if (androidx.concurrent.futures.a.a(g, this, (Object) null, filterWhenInner)) {
                        publisher.subscribe(filterWhenInner);
                        return;
                    }
                    return;
                }
                try {
                    Boolean bool = (Boolean) ((Callable) publisher).call();
                    if (bool != null && bool.booleanValue()) {
                        complete(t);
                    } else {
                        this.actual.onComplete();
                        Operators.onDiscard(t, this.actual.currentContext());
                    }
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    super.onError(th);
                    Operators.onDiscard(t, this.actual.currentContext());
                }
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                super.onError(th2);
                Operators.onDiscard(t, this.actual.currentContext());
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.actual.onSubscribe(this);
                subscription.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            Scannable.Attr<Boolean> attr2 = Scannable.Attr.TERMINATED;
            if (attr == attr2) {
                return this.f != null ? this.f.scanUnsafe(attr2) : super.scanUnsafe(attr2);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        public void u(@Nullable Boolean bool) {
            if (bool != null && bool.booleanValue()) {
                complete(this.value);
            } else {
                super.onComplete();
                discard(this.value);
            }
        }
    }

    public MonoFilterWhen(Mono<T> mono, Function<? super T, ? extends Publisher<Boolean>> function) {
        super(mono);
        this.c = function;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new MonoFilterWhenMain(coreSubscriber, this.c);
    }
}
