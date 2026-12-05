package reactor.core.publisher;

import java.util.Objects;
import java.util.function.BiConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxHandle<T, R> extends InternalFluxOperator<T, R> {
    public final BiConsumer<? super T, SynchronousSink<R>> h;

    public static final class HandleConditionalSubscriber<T, R> implements Fuseable.ConditionalSubscriber<T>, InnerOperator<T, R>, SynchronousSink<R> {
        public final Fuseable.ConditionalSubscriber<? super R> a;
        public final BiConsumer<? super T, SynchronousSink<R>> b;
        public boolean c;
        public boolean d;
        public Throwable e;
        public R f;
        public Subscription g;

        public HandleConditionalSubscriber(Fuseable.ConditionalSubscriber<? super R> conditionalSubscriber, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
            this.a = conditionalSubscriber;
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
                this.c = true;
                Throwable th = this.e;
                if (th == null) {
                    this.g.cancel();
                    this.a.onComplete();
                    return;
                }
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                if (thOnNextError != null) {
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
                    this.e = null;
                    this.g.request(1L);
                }
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.g, subscription)) {
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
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

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return false;
            }
            try {
                this.b.accept(t, this);
                R r = this.f;
                this.f = null;
                boolean zTryOnNext = r != null ? this.a.tryOnNext(r) : false;
                if (!this.d) {
                    return zTryOnNext;
                }
                this.c = true;
                Throwable th = this.e;
                if (th != null) {
                    Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                    if (thOnNextError == null) {
                        b();
                        return false;
                    }
                    this.a.onError(thOnNextError);
                } else {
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

    public static final class HandleSubscriber<T, R> implements InnerOperator<T, R>, Fuseable.ConditionalSubscriber<T>, SynchronousSink<R> {
        public final CoreSubscriber<? super R> a;
        public final BiConsumer<? super T, SynchronousSink<R>> b;
        public boolean c;
        public boolean d;
        public Throwable e;
        public R f;
        public Subscription g;

        public HandleSubscriber(CoreSubscriber<? super R> coreSubscriber, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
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
                    this.g.cancel();
                    onComplete();
                    return;
                }
                Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.g);
                if (thOnNextError != null) {
                    onError(thOnNextError);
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
                this.g = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.g.request(j);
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

        @Override // reactor.core.Fuseable.ConditionalSubscriber
        public boolean tryOnNext(T t) {
            if (this.c) {
                Operators.onNextDropped(t, this.a.currentContext());
                return false;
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
                    onError(thOnNextError);
                } else {
                    this.g.cancel();
                    onComplete();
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

    public FluxHandle(Flux<? extends T> flux, BiConsumer<? super T, SynchronousSink<R>> biConsumer) {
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
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new HandleConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this.h) : new HandleSubscriber(coreSubscriber, this.h);
    }
}
