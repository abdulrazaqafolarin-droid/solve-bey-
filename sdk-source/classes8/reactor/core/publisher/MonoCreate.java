package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import reactor.core.CoreSubscriber;
import reactor.core.Disposable;
import reactor.core.Disposables;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCreate<T> extends Mono<T> implements SourceProducer<T> {
    public static final Disposable c = OperatorDisposables.a;
    public static final Disposable d = Disposables.disposed();
    public final Consumer<MonoSink<T>> b;

    public MonoCreate(Consumer<MonoSink<T>> consumer) {
        this.b = consumer;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        DefaultMonoSink defaultMonoSink = new DefaultMonoSink(coreSubscriber);
        coreSubscriber.onSubscribe(defaultMonoSink);
        try {
            this.b.accept(defaultMonoSink);
        } catch (Throwable th) {
            defaultMonoSink.error(Operators.onOperatorError(th, coreSubscriber.currentContext()));
        }
    }

    public static final class DefaultMonoSink<T> extends AtomicBoolean implements MonoSink<T>, InnerProducer<T> {
        public static final AtomicReferenceFieldUpdater<DefaultMonoSink, Disposable> a = AtomicReferenceFieldUpdater.newUpdater(DefaultMonoSink.class, Disposable.class, "disposable");
        public static final AtomicIntegerFieldUpdater<DefaultMonoSink> b = AtomicIntegerFieldUpdater.newUpdater(DefaultMonoSink.class, "state");
        public static final AtomicReferenceFieldUpdater<DefaultMonoSink, LongConsumer> c = AtomicReferenceFieldUpdater.newUpdater(DefaultMonoSink.class, LongConsumer.class, "requestConsumer");
        final CoreSubscriber<? super T> actual;
        volatile Disposable disposable;
        volatile LongConsumer requestConsumer;
        volatile int state;
        T value;

        public DefaultMonoSink(CoreSubscriber<? super T> coreSubscriber) {
            this.actual = coreSubscriber;
        }

        public void H(boolean z) {
            Disposable disposable;
            Disposable andSet;
            Disposable disposable2 = z ? MonoCreate.d : MonoCreate.c;
            Disposable disposable3 = this.disposable;
            Disposable disposable4 = MonoCreate.c;
            if (disposable3 == disposable4 || disposable3 == (disposable = MonoCreate.d) || (andSet = a.getAndSet(this, disposable2)) == null || andSet == disposable4 || andSet == disposable) {
                return;
            }
            if (z && (andSet instanceof FluxCreate.SinkDisposable)) {
                ((FluxCreate.SinkDisposable) andSet).a();
            }
            andSet.dispose();
        }

        public boolean I() {
            Disposable disposable = this.disposable;
            return disposable == MonoCreate.d || disposable == MonoCreate.c;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.actual;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            if (b.getAndSet(this, 3) != 3) {
                T t = this.value;
                this.value = null;
                Operators.onDiscard(t, this.actual.currentContext());
                H(true);
            }
        }

        @Override // reactor.core.publisher.MonoSink
        public ContextView contextView() {
            return this.actual.currentContext();
        }

        @Override // reactor.core.publisher.MonoSink
        @Deprecated
        public Context currentContext() {
            return this.actual.currentContext();
        }

        @Override // reactor.core.publisher.MonoSink
        public void error(Throwable th) {
            if (I()) {
                Operators.onOperatorError(th, this.actual.currentContext());
            } else {
                if (b.getAndSet(this, 3) == 3) {
                    Operators.onOperatorError(th, this.actual.currentContext());
                    return;
                }
                try {
                    this.actual.onError(th);
                } finally {
                    H(false);
                }
            }
        }

        @Override // reactor.core.publisher.MonoSink
        public MonoSink<T> onCancel(Disposable disposable) {
            Objects.requireNonNull(disposable, "onCancel");
            if (!androidx.concurrent.futures.a.a(a, this, (Object) null, new FluxCreate.SinkDisposable(null, disposable))) {
                Disposable disposable2 = this.disposable;
                if (disposable2 == MonoCreate.d) {
                    disposable.dispose();
                } else if (disposable2 instanceof FluxCreate.SinkDisposable) {
                    FluxCreate.SinkDisposable sinkDisposable = (FluxCreate.SinkDisposable) disposable2;
                    if (sinkDisposable.a == null) {
                        sinkDisposable.a = disposable;
                    } else {
                        disposable.dispose();
                    }
                }
            }
            return this;
        }

        @Override // reactor.core.publisher.MonoSink
        public MonoSink<T> onDispose(Disposable disposable) {
            Objects.requireNonNull(disposable, "onDispose");
            if (!androidx.concurrent.futures.a.a(a, this, (Object) null, new FluxCreate.SinkDisposable(disposable, null))) {
                Disposable disposable2 = this.disposable;
                if (I()) {
                    disposable.dispose();
                } else if (disposable2 instanceof FluxCreate.SinkDisposable) {
                    FluxCreate.SinkDisposable sinkDisposable = (FluxCreate.SinkDisposable) disposable2;
                    if (sinkDisposable.b == null) {
                        sinkDisposable.b = disposable;
                    } else {
                        disposable.dispose();
                    }
                }
            }
            return this;
        }

        @Override // reactor.core.publisher.MonoSink
        public MonoSink<T> onRequest(LongConsumer longConsumer) {
            Objects.requireNonNull(longConsumer, "onRequest");
            if (!androidx.concurrent.futures.a.a(c, this, (Object) null, longConsumer)) {
                throw new IllegalStateException("A consumer has already been assigned to consume requests");
            }
            int i = this.state;
            if (i == 2 || i == 3) {
                longConsumer.accept(Long.MAX_VALUE);
            }
            return this;
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            int i;
            if (Operators.validate(j)) {
                LongConsumer longConsumer = this.requestConsumer;
                if (longConsumer != null) {
                    longConsumer.accept(j);
                }
                do {
                    i = this.state;
                    if (i == 2 || i == 3) {
                        return;
                    }
                    if (i == 1) {
                        if (b.compareAndSet(this, i, 3)) {
                            try {
                                this.actual.onNext(this.value);
                                this.actual.onComplete();
                                return;
                            } finally {
                                H(false);
                            }
                        }
                        return;
                    }
                } while (!b.compareAndSet(this, i, 2));
            }
        }

        @Override // reactor.core.publisher.InnerProducer, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.state == 3 || this.state == 1 || this.disposable == MonoCreate.c);
            }
            if (attr == Scannable.Attr.CANCELLED) {
                return Boolean.valueOf(this.disposable == MonoCreate.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.ASYNC : super.scanUnsafe(attr);
        }

        @Override // reactor.core.publisher.MonoSink
        public void success() {
            if (I() || b.getAndSet(this, 3) == 3) {
                return;
            }
            try {
                this.actual.onComplete();
            } finally {
                H(false);
            }
        }

        @Override // java.util.concurrent.atomic.AtomicBoolean
        public String toString() {
            return "MonoSink";
        }

        @Override // reactor.core.publisher.MonoSink
        public void success(@Nullable T t) {
            int i;
            if (t == null) {
                success();
                return;
            }
            Disposable disposable = this.disposable;
            if (disposable == MonoCreate.d) {
                Operators.onDiscard(t, this.actual.currentContext());
                return;
            }
            if (disposable == MonoCreate.c) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            do {
                i = this.state;
                if (i == 3 || i == 1) {
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                if (i == 2) {
                    if (b.compareAndSet(this, i, 3)) {
                        try {
                            this.actual.onNext(t);
                            this.actual.onComplete();
                        } catch (Throwable th) {
                            try {
                                this.actual.onError(th);
                            } finally {
                                H(false);
                            }
                        }
                        return;
                    }
                    Operators.onNextDropped(t, this.actual.currentContext());
                    return;
                }
                this.value = t;
            } while (!b.compareAndSet(this, i, 1));
        }
    }
}
