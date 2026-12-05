package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxHandleFuseable<T, R> extends InternalFluxOperator<T, R> implements Fuseable {
    public final BiConsumer<? super T, SynchronousSink<R>> h;

    public static final class HandleFuseableConditionalSubscriber<T, R> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, R>, Fuseable.QueueSubscription<R>, SynchronousSink<R> {
        public final Fuseable.ConditionalSubscriber<? super R> a;
        public final BiConsumer<? super T, SynchronousSink<R>> b;
        public boolean c;
        public boolean d;
        public Throwable e;
        public R f;
        public Fuseable.QueueSubscription<T> g;
        public int h;

        public HandleFuseableConditionalSubscriber(Fuseable.ConditionalSubscriber<? super R> conditionalSubscriber, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
            this.a = conditionalSubscriber;
            this.b = biConsumer;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        public final void b() {
            this.c = false;
            this.d = false;
            this.e = null;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.g.clear();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void complete() {
            if (this.d) {
                throw new IllegalStateException("Cannot complete after a complete or error");
            }
            this.d = true;
        }

        @Override // reactor.core.publisher.SynchronousSink
        public ContextView contextView() {
            return this.a.currentContext();
        }

        @Override // reactor.core.CoreSubscriber
        @Deprecated
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void error(Throwable th) {
            if (this.d) {
                throw new IllegalStateException("Cannot error after a complete or error");
            }
            Objects.requireNonNull(th, "error");
            this.e = th;
            this.d = true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.g.isEmpty();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void next(R r) {
            if (this.f != null) {
                throw new IllegalStateException("Cannot emit more than one data");
            }
            if (this.d) {
                throw new IllegalStateException("Cannot emit after a complete or error");
            }
            Objects.requireNonNull(r, "data");
            this.f = r;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.h == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                this.b.accept(t, this);
                R r = this.f;
                this.f = null;
                if (r != null) {
                    this.a.onNext(r);
                }
                if (!this.d) {
                    if (r == null) {
                        this.g.request(1L);
                        return;
                    }
                    return;
                }
                Throwable th = this.e;
                if (th == null) {
                    this.c = true;
                    this.g.cancel();
                    this.a.onComplete();
                    return;
                }
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                if (thOnNextError != null) {
                    this.c = true;
                    this.a.onError(thOnNextError);
                } else {
                    b();
                    this.g.request(1L);
                }
            } catch (Throwable th2) {
                Throwable thOnNextError2 = Operators.onNextError(t, th2, this.a.currentContext(), this.g);
                if (thOnNextError2 != null) {
                    onError(thOnNextError2);
                } else {
                    b();
                    this.g.request(1L);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            if (this.h != 2) {
                while (true) {
                    T tPoll = this.g.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    try {
                        this.b.accept(tPoll, this);
                        R r = this.f;
                        this.f = null;
                        if (this.d) {
                            this.c = true;
                            Throwable th = this.e;
                            if (th == null) {
                                return r;
                            }
                            RuntimeException runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, this.a.currentContext());
                            if (runtimeExceptionOnNextPollError != null) {
                                throw runtimeExceptionOnNextPollError;
                            }
                            b();
                        } else if (r != null) {
                            return r;
                        }
                    } catch (Throwable th2) {
                        RuntimeException runtimeExceptionOnNextPollError2 = Operators.onNextPollError(tPoll, th2, this.a.currentContext());
                        if (runtimeExceptionOnNextPollError2 != null) {
                            throw runtimeExceptionOnNextPollError2;
                        }
                        b();
                    }
                }
            } else {
                if (this.c) {
                    return null;
                }
                while (true) {
                    long j = 0;
                    while (true) {
                        T tPoll2 = this.g.poll();
                        if (tPoll2 != null) {
                            try {
                                this.b.accept(tPoll2, this);
                                R r2 = this.f;
                                this.f = null;
                                if (this.d) {
                                    Throwable th3 = this.e;
                                    if (th3 == null) {
                                        this.c = true;
                                        this.g.cancel();
                                        this.a.onComplete();
                                        return r2;
                                    }
                                    Throwable thOnNextError = Operators.onNextError(tPoll2, th3, this.a.currentContext(), this.g);
                                    if (thOnNextError != null) {
                                        this.c = true;
                                        throw Exceptions.propagate(thOnNextError);
                                    }
                                    b();
                                } else {
                                    if (r2 != null) {
                                        return r2;
                                    }
                                    j++;
                                }
                            } catch (Throwable th4) {
                                RuntimeException runtimeExceptionOnNextPollError3 = Operators.onNextPollError(tPoll2, th4, this.a.currentContext());
                                if (runtimeExceptionOnNextPollError3 != null) {
                                    throw runtimeExceptionOnNextPollError3;
                                }
                                b();
                            }
                        }
                    }
                    if (j == 0) {
                        return null;
                    }
                    request(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.g.requestFusion(i);
            this.h = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            try {
                this.b.accept(t, this);
                R r = this.f;
                this.f = null;
                boolean zTryOnNext = r != null ? this.a.tryOnNext(r) : false;
                if (!this.d) {
                    return zTryOnNext;
                }
                Throwable th = this.e;
                if (th != null) {
                    Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                    if (thOnNextError == null) {
                        b();
                        return false;
                    }
                    this.c = true;
                    this.a.onError(thOnNextError);
                } else {
                    this.c = true;
                    this.g.cancel();
                    this.a.onComplete();
                }
                return true;
            } catch (Throwable unused) {
                Throwable thOnNextError2 = Operators.onNextError(t, this.e, this.a.currentContext(), this.g);
                if (thOnNextError2 != null) {
                    onError(thOnNextError2);
                    return true;
                }
                b();
                return false;
            }
        }
    }

    public static final class HandleFuseableSubscriber<T, R> implements InnerOperator<T, R>, Fuseable.ConditionalSubscriber<T>, Fuseable.QueueSubscription<R>, SynchronousSink<R> {
        public final CoreSubscriber<? super R> a;
        public final BiConsumer<? super T, SynchronousSink<R>> b;
        public boolean c;
        public boolean d;
        public Throwable e;
        public R f;
        public Fuseable.QueueSubscription<T> g;
        public int h;

        public HandleFuseableSubscriber(CoreSubscriber<? super R> coreSubscriber, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
            this.a = coreSubscriber;
            this.b = biConsumer;
        }

        private void b() {
            this.c = false;
            this.d = false;
            this.e = null;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.g.cancel();
        }

        @Override // java.util.Collection
        public void clear() {
            this.g.clear();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void complete() {
            if (this.d) {
                throw new IllegalStateException("Cannot complete after a complete or error");
            }
            this.d = true;
        }

        @Override // reactor.core.publisher.SynchronousSink
        public ContextView contextView() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        @Deprecated
        public Context currentContext() {
            return this.a.currentContext();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void error(Throwable th) {
            if (this.d) {
                throw new IllegalStateException("Cannot error after a complete or error");
            }
            Objects.requireNonNull(th, "error");
            this.e = th;
            this.d = true;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.g.isEmpty();
        }

        @Override // reactor.core.publisher.SynchronousSink
        public void next(R r) {
            if (this.f != null) {
                throw new IllegalStateException("Cannot emit more than one data");
            }
            if (this.d) {
                throw new IllegalStateException("Cannot emit after a complete or error");
            }
            Objects.requireNonNull(r, "data");
            this.f = r;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.c) {
                return;
            }
            this.c = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.c) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.c = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.h == 2) {
                this.a.onNext(null);
                return;
            }
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                this.b.accept(t, this);
                R r = this.f;
                this.f = null;
                if (r != null) {
                    this.a.onNext(r);
                }
                if (!this.d) {
                    if (r == null) {
                        this.g.request(1L);
                        return;
                    }
                    return;
                }
                Throwable th = this.e;
                if (th == null) {
                    this.c = true;
                    this.g.cancel();
                    this.a.onComplete();
                    return;
                }
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                if (thOnNextError != null) {
                    this.c = true;
                    this.a.onError(thOnNextError);
                } else {
                    b();
                    this.g.request(1L);
                }
            } catch (Throwable th2) {
                Throwable thOnNextError2 = Operators.onNextError(t, th2, this.a.currentContext(), this.g);
                if (thOnNextError2 != null) {
                    onError(thOnNextError2);
                } else {
                    this.g.request(1L);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = (Fuseable.QueueSubscription) subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // java.util.Queue
        @Nullable
        public R poll() {
            if (this.h != 2) {
                while (true) {
                    T tPoll = this.g.poll();
                    if (tPoll == null) {
                        return null;
                    }
                    try {
                        this.b.accept(tPoll, this);
                        R r = this.f;
                        this.f = null;
                        if (this.d) {
                            Throwable th = this.e;
                            if (th == null) {
                                this.c = true;
                                return r;
                            }
                            RuntimeException runtimeExceptionOnNextPollError = Operators.onNextPollError(tPoll, th, this.a.currentContext());
                            if (runtimeExceptionOnNextPollError != null) {
                                this.c = true;
                                throw runtimeExceptionOnNextPollError;
                            }
                            b();
                        } else if (r != null) {
                            return r;
                        }
                    } catch (Throwable th2) {
                        RuntimeException runtimeExceptionOnNextPollError2 = Operators.onNextPollError(tPoll, th2, this.a.currentContext());
                        if (runtimeExceptionOnNextPollError2 != null) {
                            throw runtimeExceptionOnNextPollError2;
                        }
                        b();
                    }
                }
            } else {
                if (this.c) {
                    return null;
                }
                while (true) {
                    long j = 0;
                    while (true) {
                        T tPoll2 = this.g.poll();
                        if (tPoll2 != null) {
                            try {
                                this.b.accept(tPoll2, this);
                                R r2 = this.f;
                                this.f = null;
                                if (this.d) {
                                    Throwable th3 = this.e;
                                    if (th3 != null) {
                                        RuntimeException runtimeExceptionOnNextPollError3 = Operators.onNextPollError(tPoll2, th3, this.a.currentContext());
                                        if (runtimeExceptionOnNextPollError3 != null) {
                                            this.c = true;
                                            throw runtimeExceptionOnNextPollError3;
                                        }
                                    } else {
                                        this.c = true;
                                        this.g.cancel();
                                        this.a.onComplete();
                                    }
                                    return r2;
                                }
                                if (r2 != null) {
                                    return r2;
                                }
                                j++;
                            } catch (Throwable th4) {
                                RuntimeException runtimeExceptionOnNextPollError4 = Operators.onNextPollError(tPoll2, th4, this.a.currentContext());
                                if (runtimeExceptionOnNextPollError4 != null) {
                                    throw runtimeExceptionOnNextPollError4;
                                }
                                b();
                            }
                        }
                    }
                    if (j == 0) {
                        return null;
                    }
                    request(j);
                }
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
        }

        @Override // reactor.core.Fuseable.QueueSubscription
        public int requestFusion(int i) {
            if ((i & 4) != 0) {
                return 0;
            }
            int iRequestFusion = this.g.requestFusion(i);
            this.h = iRequestFusion;
            return iRequestFusion;
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.g;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.c);
            }
            if (attr == Scannable.Attr.ERROR) {
                return this.e;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }

        @Override // java.util.Collection
        public int size() {
            return this.g.size();
        }

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return true;
            }
            try {
                this.b.accept(t, this);
                R r = this.f;
                this.f = null;
                if (r != null) {
                    this.a.onNext(r);
                }
                if (!this.d) {
                    return r != null;
                }
                Throwable th = this.e;
                if (th != null) {
                    Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                    if (thOnNextError == null) {
                        b();
                        return false;
                    }
                    this.c = true;
                    this.a.onError(thOnNextError);
                } else {
                    this.c = true;
                    this.g.cancel();
                    this.a.onComplete();
                }
                return true;
            } catch (Throwable th2) {
                Throwable thOnNextError2 = Operators.onNextError(t, th2, this.a.currentContext(), this.g);
                if (thOnNextError2 != null) {
                    onError(thOnNextError2);
                    return true;
                }
                b();
                return false;
            }
        }
    }

    public FluxHandleFuseable(Flux<? extends T> flux, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
        super(flux);
        Objects.requireNonNull(biConsumer, "handler");
        this.h = biConsumer;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new HandleFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new HandleFuseableSubscriber(coreSubscriber, this.h);
    }
}
