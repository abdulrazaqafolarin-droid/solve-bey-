package reactor.core.publisher;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxPeek<T> extends InternalFluxOperator<T, T> implements SignalPeek<T> {
    public final Consumer<? super Subscription> h;
    public final Consumer<? super T> i;
    public final Consumer<? super Throwable> j;
    public final Runnable k;
    public final Runnable l;
    public final LongConsumer m;
    public final Runnable n;

    public static final class PeekSubscriber<T> implements InnerOperator<T, T> {
        public final CoreSubscriber<? super T> a;
        public final SignalPeek<T> b;
        public Subscription c;
        public boolean d;

        public PeekSubscriber(CoreSubscriber<? super T> coreSubscriber, SignalPeek<T> signalPeek) {
            this.a = coreSubscriber;
            this.b = signalPeek;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super T> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            Runnable runnableF = this.b.F();
            if (runnableF != null) {
                try {
                    runnableF.run();
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.c, th, this.a.currentContext()));
                    return;
                }
            }
            this.c.cancel();
        }

        @Override // reactor.core.publisher.InnerOperator, reactor.core.CoreSubscriber
        public Context currentContext() {
            Context contextCurrentContext = this.a.currentContext();
            if (!contextCurrentContext.isEmpty() && this.b.G() != null) {
                this.b.G().accept(contextCurrentContext);
            }
            return contextCurrentContext;
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.d) {
                return;
            }
            Runnable runnableC = this.b.C();
            if (runnableC != null) {
                try {
                    runnableC.run();
                } catch (Throwable th) {
                    onError(Operators.onOperatorError(this.c, th, this.a.currentContext()));
                    return;
                }
            }
            this.d = true;
            this.a.onComplete();
            Runnable runnableP = this.b.p();
            if (runnableP != null) {
                try {
                    runnableP.run();
                } catch (Throwable th2) {
                    FluxPeek.O1(this.b, th2, this.a.currentContext());
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.d) {
                Operators.onErrorDropped(th, this.a.currentContext());
                return;
            }
            this.d = true;
            Consumer<? super Throwable> consumerX = this.b.x();
            if (consumerX != null) {
                try {
                    consumerX.accept(th);
                } catch (Throwable th2) {
                    th = Operators.onOperatorError(null, th2, th, this.a.currentContext());
                }
            }
            try {
                this.a.onError(th);
            } catch (UnsupportedOperationException e) {
                if (consumerX == null || (!Exceptions.isErrorCallbackNotImplemented(e) && e.getCause() != th)) {
                    throw e;
                }
            }
            Runnable runnableP = this.b.p();
            if (runnableP != null) {
                try {
                    runnableP.run();
                } catch (Throwable th3) {
                    FluxPeek.P1(this.b, th3, th, this.a.currentContext());
                }
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.d) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            Consumer<? super T> consumerQ = this.b.q();
            if (consumerQ != null) {
                try {
                    consumerQ.accept(t);
                } catch (Throwable th) {
                    Throwable thOnNextError = Operators.onNextError(t, th, this.a.currentContext(), this.c);
                    if (thOnNextError == null) {
                        request(1L);
                        return;
                    } else {
                        onError(thOnNextError);
                        return;
                    }
                }
            }
            this.a.onNext(t);
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.c, subscription)) {
                Consumer<? super Subscription> consumerW = this.b.w();
                if (consumerW != null) {
                    try {
                        consumerW.accept(subscription);
                    } catch (Throwable th) {
                        Operators.error(this.a, Operators.onOperatorError(subscription, th, this.a.currentContext()));
                        return;
                    }
                }
                this.c = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            LongConsumer longConsumerY = this.b.y();
            if (longConsumerY != null) {
                try {
                    longConsumerY.accept(j);
                } catch (Throwable th) {
                    Operators.onOperatorError(th, this.a.currentContext());
                }
            }
            this.c.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.PARENT) {
                return this.c;
            }
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.d);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxPeek(Flux<? extends T> flux, @Nullable Consumer<? super Subscription> consumer, @Nullable Consumer<? super T> consumer2, @Nullable Consumer<? super Throwable> consumer3, @Nullable Runnable runnable, @Nullable Runnable runnable2, @Nullable LongConsumer longConsumer, @Nullable Runnable runnable3) {
        super(flux);
        this.h = consumer;
        this.i = consumer2;
        this.j = consumer3;
        this.k = runnable;
        this.l = runnable2;
        this.m = longConsumer;
        this.n = runnable3;
    }

    public static <T> void O1(SignalPeek<T> signalPeek, Throwable th, Context context) {
        Exceptions.throwIfFatal(th);
        Operators.onErrorDropped(Operators.onOperatorError(th, context), context);
    }

    public static <T> void P1(SignalPeek<T> signalPeek, Throwable th, Throwable th2, Context context) {
        Exceptions.throwIfFatal(th);
        Operators.onErrorDropped(Operators.onOperatorError(null, th, th2, context), context);
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable C() {
        return this.k;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable F() {
        return this.n;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable p() {
        return this.l;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super T> q() {
        return this.i;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FluxPeekFuseable.PeekConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this) : new PeekSubscriber(coreSubscriber, this);
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Subscription> w() {
        return this.h;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Throwable> x() {
        return this.j;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public LongConsumer y() {
        return this.m;
    }
}
