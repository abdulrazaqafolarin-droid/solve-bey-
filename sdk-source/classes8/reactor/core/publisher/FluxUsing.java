package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.function.Consumer;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxUsing<T, S> extends Flux<T> implements Fuseable, SourceProducer<T> {
    public final Callable<S> g;
    public final Function<? super S, ? extends Publisher<? extends T>> h;
    public final Consumer<? super S> i;
    public final boolean j;

    public static final class UsingFuseableSubscriber<T, S> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public static final AtomicIntegerFieldUpdater<UsingFuseableSubscriber> h = AtomicIntegerFieldUpdater.newUpdater(UsingFuseableSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Consumer<? super S> b;
        public final S c;
        public final boolean d;
        public Fuseable.QueueSubscription<T> e;
        public volatile int f;
        public int g;

        public UsingFuseableSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super S> consumer, S s, boolean z) {
            this.a = coreSubscriber;
            this.b = consumer;
            this.c = s;
            this.d = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            try {
                this.b.accept(this.c);
            } catch (Throwable th) {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (h.compareAndSet(this, 0, 1)) {
                this.e.cancel();
                b();
            }
        }

        @Override // java.util.Collection
        public void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.e.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d && h.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th) {
                    CoreSubscriber<? super T> coreSubscriber = this.a;
                    coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
                    return;
                }
            }
            this.a.onComplete();
            if (this.d || !h.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d && h.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    th = Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th);
                }
            }
            this.a.onError(th);
            if (this.d || !h.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            T tPoll = this.e.poll();
            if (tPoll == null && this.g == 1 && h.compareAndSet(this, 0, 1)) {
                this.b.accept(this.c);
            }
            return tPoll;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            int iRequestFusion = this.e.requestFusion(i);
            this.g = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == 1);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.e.size();
        }
    }

    public FluxUsing(Callable<S> callable, Function<? super S, ? extends Publisher<? extends T>> function, Consumer<? super S> consumer, boolean z) {
        Objects.requireNonNull(callable, "resourceSupplier");
        this.g = callable;
        Objects.requireNonNull(function, "sourceFactory");
        this.h = function;
        Objects.requireNonNull(consumer, "resourceCleanup");
        this.i = consumer;
        this.j = z;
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
            S sCall = this.g.call();
            try {
                Publisher<? extends T> publisherApply = this.h.apply(sCall);
                Objects.requireNonNull(publisherApply, "The sourceFactory returned a null value");
                Publisher<? extends T> publisher = publisherApply;
                if (publisher instanceof Fuseable) {
                    Flux.from(publisher).subscribe((CoreSubscriber) new UsingFuseableSubscriber(coreSubscriber, this.i, sCall, this.j));
                } else if (coreSubscriber instanceof Fuseable.ConditionalSubscriber) {
                    Flux.from(publisher).subscribe((CoreSubscriber) new UsingConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.i, sCall, this.j));
                } else {
                    Flux.from(publisher).subscribe((CoreSubscriber) new UsingSubscriber(coreSubscriber, this.i, sCall, this.j));
                }
            } catch (Throwable th) {
                Throwable thOnOperatorError = Operators.onOperatorError(th, coreSubscriber.currentContext());
                try {
                    this.i.accept(sCall);
                } catch (Throwable th2) {
                    thOnOperatorError = Exceptions.addSuppressed(th2, thOnOperatorError);
                }
                Operators.error(coreSubscriber, thOnOperatorError);
            }
        } catch (Throwable th3) {
            Operators.error(coreSubscriber, Operators.onOperatorError(th3, coreSubscriber.currentContext()));
        }
    }

    public static final class UsingConditionalSubscriber<T, S> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public static final AtomicIntegerFieldUpdater<UsingConditionalSubscriber> g = AtomicIntegerFieldUpdater.newUpdater(UsingConditionalSubscriber.class, "f");
        public final Fuseable.ConditionalSubscriber<? super T> a;
        public final Consumer<? super S> b;
        public final S c;
        public final boolean d;
        public Subscription e;
        public volatile int f;

        public UsingConditionalSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, Consumer<? super S> consumer, S s, boolean z) {
            this.a = conditionalSubscriber;
            this.b = consumer;
            this.c = s;
            this.d = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            try {
                this.b.accept(this.c);
            } catch (Throwable th) {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (g.compareAndSet(this, 0, 1)) {
                this.e.cancel();
                b();
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d && g.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th) {
                    Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber = this.a;
                    conditionalSubscriber.onError(Operators.onOperatorError(th, conditionalSubscriber.currentContext()));
                    return;
                }
            }
            this.a.onComplete();
            if (this.d || !g.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d && g.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    th = Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th);
                }
            }
            this.a.onError(th);
            if (this.d || !g.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return 0;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == 1);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            return this.a.tryOnNext(t);
        }

        @Override // java.util.Collection
        public void clear() {
        }
    }

    public static final class UsingSubscriber<T, S> implements InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public static final AtomicIntegerFieldUpdater<UsingSubscriber> g = AtomicIntegerFieldUpdater.newUpdater(UsingSubscriber.class, "f");
        public final CoreSubscriber<? super T> a;
        public final Consumer<? super S> b;
        public final S c;
        public final boolean d;
        public Subscription e;
        public volatile int f;

        public UsingSubscriber(CoreSubscriber<? super T> coreSubscriber, Consumer<? super S> consumer, S s, boolean z) {
            this.a = coreSubscriber;
            this.b = consumer;
            this.c = s;
            this.d = z;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        public void b() {
            try {
                this.b.accept(this.c);
            } catch (Throwable th) {
                Operators.onErrorDropped(th, this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (g.compareAndSet(this, 0, 1)) {
                this.e.cancel();
                b();
            }
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return true;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d && g.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th) {
                    CoreSubscriber<? super T> coreSubscriber = this.a;
                    coreSubscriber.onError(Operators.onOperatorError(th, coreSubscriber.currentContext()));
                    return;
                }
            }
            this.a.onComplete();
            if (this.d || !g.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d && g.compareAndSet(this, 0, 1)) {
                try {
                    this.b.accept(this.c);
                } catch (Throwable th2) {
                    th = Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th);
                }
            }
            this.a.onError(th);
            if (this.d || !g.compareAndSet(this, 0, 1)) {
                return;
            }
            b();
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.e, subscription)) {
                this.e = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            return null;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.e.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            return 0;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED || attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.f == 1);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return 0;
        }

        @Override // java.util.Collection
        public void clear() {
        }
    }
}
