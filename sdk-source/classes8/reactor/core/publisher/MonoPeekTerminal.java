package reactor.core.publisher;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoPeekTerminal<T> extends InternalMonoOperator<T, T> implements Fuseable {
    public final BiConsumer<? super T, Throwable> c;
    public final Consumer<? super T> d;
    public final Consumer<? super Throwable> e;

    public MonoPeekTerminal(Mono<? extends T> mono, @Nullable Consumer<? super T> consumer, @Nullable Consumer<? super Throwable> consumer2, @Nullable BiConsumer<? super T, Throwable> biConsumer) {
        super(mono);
        this.c = biConsumer;
        this.d = consumer;
        this.e = consumer2;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new MonoTerminalPeekSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, (MonoPeekTerminal) this) : new MonoTerminalPeekSubscriber(coreSubscriber, this);
    }

    public static final class MonoTerminalPeekSubscriber<T> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, T>, Fuseable.QueueSubscription<T> {
        public final CoreSubscriber<? super T> a;
        public final Fuseable.ConditionalSubscriber<? super T> b;
        public final MonoPeekTerminal<T> c;
        public Subscription d;

        @Nullable
        public Fuseable.QueueSubscription<T> e;
        public int f;
        public volatile boolean g;
        public boolean h;

        public MonoTerminalPeekSubscriber(Fuseable.ConditionalSubscriber<? super T> conditionalSubscriber, MonoPeekTerminal<T> monoPeekTerminal) {
            this.b = conditionalSubscriber;
            this.a = conditionalSubscriber;
            this.c = monoPeekTerminal;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.e.clear();
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            Fuseable.QueueSubscription<T> queueSubscription = this.e;
            return queueSubscription == null || queueSubscription.isEmpty();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            BiConsumer<? super T, Throwable> biConsumer;
            Consumer<? super T> consumer;
            if (this.g) {
                return;
            }
            if (this.f == 0 && !this.h && (consumer = this.c.d) != null) {
                try {
                    consumer.accept(null);
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.d, th, this.a.currentContext()));
                    return;
                }
            }
            this.g = true;
            this.a.onComplete();
            if (this.f != 0 || this.h || (biConsumer = this.c.c) == null) {
                return;
            }
            try {
                biConsumer.accept(null, null);
            } catch (Throwable th2) {
                Operators.onErrorDropped(Operators.onOperatorError(th2, this.a.currentContext()), this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            BiConsumer<? super T, Throwable> biConsumer;
            if (this.g) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.g = true;
            Consumer<? super Throwable> consumer = this.c.e;
            if (!this.h && consumer != null) {
                try {
                    consumer.accept(th);
                } catch (Throwable th2) {
                    th = Operators.onOperatorError(null, th2, th, this.a.currentContext());
                }
            }
            try {
                this.a.onError(th);
            } catch (UnsupportedOperationException e) {
                if (consumer == null || (!Exceptions.isErrorCallbackNotImplemented(e) && e.getCause() != th)) {
                    throw e;
                }
            }
            if (this.h || (biConsumer = this.c.c) == null) {
                return;
            }
            try {
                biConsumer.accept(null, th);
            } catch (Throwable th3) {
                Operators.onErrorDropped(Operators.onOperatorError(th3, this.a.currentContext()), this.a.currentContext());
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.f == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.g) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            this.h = true;
            Consumer<? super T> consumer = this.c.d;
            if (consumer != null) {
                try {
                    consumer.accept(t);
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.d, th, t, this.a.currentContext()));
                    return;
                }
            }
            this.a.onNext(t);
            BiConsumer<? super T, Throwable> biConsumer = this.c.c;
            if (biConsumer != null) {
                try {
                    biConsumer.accept(t, null);
                } catch (Throwable th2) {
                    Operators.onErrorDropped(Operators.onOperatorError(this.d, th2, t, this.a.currentContext()), this.a.currentContext());
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            this.d = subscription;
            this.e = Operators.as(subscription);
            this.a.onSubscribe(this);
        }

        @Override // java.util.Queue
        @Nullable
        public T poll() {
            boolean z = this.g;
            try {
                T tPoll = this.e.poll();
                if (!this.h && (tPoll != null || z || this.f == 1)) {
                    this.h = true;
                    Consumer<? super T> consumer = this.c.d;
                    if (consumer != null) {
                        try {
                            consumer.accept(tPoll);
                        } catch (Throwable th) {
                            throw Exceptions.propagate(Operators.onOperatorError(this.d, th, tPoll, this.a.currentContext()));
                        }
                    }
                }
                return tPoll;
            } catch (Throwable th2) {
                Consumer<? super Throwable> consumer2 = this.c.e;
                if (consumer2 != null) {
                    try {
                        consumer2.accept(th2);
                    } catch (Throwable th3) {
                        throw Exceptions.propagate(Operators.onOperatorError(null, th2, th3, this.a.currentContext()));
                    }
                }
                throw th2;
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            Fuseable.QueueSubscription<T> queueSubscription = this.e;
            int iRequestFusion = 0;
            if (queueSubscription != null && this.c.c == null && (i & 4) == 0) {
                iRequestFusion = queueSubscription.requestFusion(i);
            }
            this.f = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            Fuseable.QueueSubscription<T> queueSubscription = this.e;
            if (queueSubscription == null) {
                return 0;
            }
            return queueSubscription.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.g) {
                Operators.onNextDropped(t, this.a.currentContext());
                return false;
            }
            if (this.b == null) {
                onNext(t);
                return false;
            }
            this.h = true;
            Consumer<? super T> consumer = this.c.d;
            if (consumer != null) {
                try {
                    consumer.accept(t);
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.d, th, t, this.a.currentContext()));
                    return false;
                }
            }
            boolean zTryOnNext = this.b.tryOnNext(t);
            BiConsumer<? super T, Throwable> biConsumer = this.c.c;
            if (biConsumer != null) {
                try {
                    biConsumer.accept(t, null);
                } catch (Throwable th2) {
                    Operators.onErrorDropped(Operators.onOperatorError(this.d, th2, t, this.a.currentContext()), this.a.currentContext());
                }
            }
            return zTryOnNext;
        }

        public MonoTerminalPeekSubscriber(CoreSubscriber<? super T> coreSubscriber, MonoPeekTerminal<T> monoPeekTerminal) {
            this.a = coreSubscriber;
            this.b = null;
            this.c = monoPeekTerminal;
        }
    }
}
