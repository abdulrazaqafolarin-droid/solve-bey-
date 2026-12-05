package reactor.core.publisher;

import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCollect<T, R> extends MonoFromFluxOperator<T, R> implements Fuseable {
    public final Supplier<R> d;
    public final BiConsumer<? super R, ? super T> e;

    public static final class CollectSubscriber<T, R> extends Operators.MonoSubscriber<T, R> {
        public final BiConsumer<? super R, ? super T> c;
        public R d;
        public Subscription e;
        public boolean f;

        public CollectSubscriber(CoreSubscriber<? super R> coreSubscriber, BiConsumer<? super R, ? super T> biConsumer, R r) {
            super(coreSubscriber);
            this.c = biConsumer;
            this.d = r;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            R r;
            int andSet = Operators.MonoSubscriber.b.getAndSet(this, 4);
            if (andSet != 4) {
                this.e.cancel();
            }
            R r2 = null;
            if (andSet <= 2) {
                synchronized (this) {
                    r = this.d;
                    this.value = null;
                    this.d = null;
                }
                r2 = r;
            }
            if (r2 != null) {
                discard(r2);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber
        public void discard(R r) {
            if (r instanceof Collection) {
                Operators.onDiscardMultiple((Collection<?>) r, this.actual.currentContext());
            } else {
                super.discard(r);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            R r;
            if (this.f) {
                return;
            }
            this.f = true;
            synchronized (this) {
                r = this.d;
                this.d = null;
            }
            if (r != null) {
                complete(r);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            R r;
            if (this.f) {
                Operators.onErrorDropped(th, this.actual.currentContext());
                return;
            }
            this.f = true;
            synchronized (this) {
                r = this.d;
                this.d = null;
            }
            discard(r);
            this.actual.onError(th);
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.f) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            synchronized (this) {
                try {
                    R r = this.d;
                    if (r == null) {
                        Operators.onDiscard(t, this.actual.currentContext());
                        return;
                    }
                    try {
                        this.c.accept(r, t);
                    } catch (Throwable th) {
                        Context contextCurrentContext = this.actual.currentContext();
                        Operators.onDiscard(t, contextCurrentContext);
                        onError(Operators.onOperatorError(this, th, t, contextCurrentContext));
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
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
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.f);
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoCollect(Flux<? extends T> flux, Supplier<R> supplier, BiConsumer<? super R, ? super T> biConsumer) {
        super(flux);
        Objects.requireNonNull(supplier, "supplier");
        this.d = supplier;
        Objects.requireNonNull(biConsumer);
        this.e = biConsumer;
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        R r = this.d.get();
        Objects.requireNonNull(r, "The supplier returned a null container");
        return new CollectSubscriber(coreSubscriber, this.e, r);
    }
}
