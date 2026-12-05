package reactor.core.publisher;

import java.util.Iterator;
import java.util.Objects;
import java.util.function.BiFunction;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxZipIterable<T, U, R> extends InternalFluxOperator<T, R> {
    public final Iterable<? extends U> h;
    public final BiFunction<? super T, ? super U, ? extends R> i;

    public static final class ZipSubscriber<T, U, R> implements InnerOperator<T, R> {
        public final CoreSubscriber<? super R> a;
        public final Iterator<? extends U> b;
        public final BiFunction<? super T, ? super U, ? extends R> c;
        public Subscription d;
        public boolean e;

        public ZipSubscriber(CoreSubscriber<? super R> coreSubscriber, Iterator<? extends U> it, BiFunction<? super T, ? super U, ? extends R> biFunction) {
            this.a = coreSubscriber;
            this.b = it;
            this.c = biFunction;
        }

        @Override // reactor.core.publisher.InnerProducer
        public CoreSubscriber<? super R> actual() {
            return this.a;
        }

        @Override // org.reactivestreams.Subscription
        public void cancel() {
            this.d.cancel();
        }

        @Override // org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.e) {
                return;
            }
            this.e = true;
            this.a.onComplete();
        }

        @Override // org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.e) {
                Operators.onErrorDropped(th, this.a.currentContext());
            } else {
                this.e = true;
                this.a.onError(th);
            }
        }

        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.e) {
                Operators.onNextDropped(t, this.a.currentContext());
                return;
            }
            try {
                try {
                    R rApply = this.c.apply(t, this.b.next());
                    Objects.requireNonNull(rApply, "The zipper returned a null value");
                    this.a.onNext(rApply);
                    try {
                        if (this.b.hasNext()) {
                            return;
                        }
                        this.e = true;
                        this.d.cancel();
                        this.a.onComplete();
                    } catch (Throwable th) {
                        this.e = true;
                        CoreSubscriber<? super R> coreSubscriber = this.a;
                        coreSubscriber.onError(Operators.onOperatorError(this.d, th, t, coreSubscriber.currentContext()));
                    }
                } catch (Throwable th2) {
                    this.e = true;
                    CoreSubscriber<? super R> coreSubscriber2 = this.a;
                    coreSubscriber2.onError(Operators.onOperatorError(this.d, th2, t, coreSubscriber2.currentContext()));
                }
            } catch (Throwable th3) {
                this.e = true;
                CoreSubscriber<? super R> coreSubscriber3 = this.a;
                coreSubscriber3.onError(Operators.onOperatorError(this.d, th3, t, coreSubscriber3.currentContext()));
            }
        }

        @Override // reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.d, subscription)) {
                this.d = subscription;
                this.a.onSubscribe(this);
            }
        }

        @Override // org.reactivestreams.Subscription
        public void request(long j) {
            this.d.request(j);
        }

        @Override // reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.e);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.d;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxZipIterable(Flux<? extends T> flux, Iterable<? extends U> iterable, BiFunction<? super T, ? super U, ? extends R> biFunction) {
        super(flux);
        Objects.requireNonNull(iterable, "other");
        this.h = iterable;
        Objects.requireNonNull(biFunction, "zipper");
        this.i = biFunction;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super R> coreSubscriber) {
        Iterator<? extends U> it = this.h.iterator();
        Objects.requireNonNull(it, "The other iterable produced a null iterator");
        Iterator<? extends U> it2 = it;
        if (it2.hasNext()) {
            return new ZipSubscriber(coreSubscriber, it2, this.i);
        }
        Operators.complete(coreSubscriber);
        return null;
    }
}
