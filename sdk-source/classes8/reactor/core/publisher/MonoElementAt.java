package reactor.core.publisher;

import java.util.Objects;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoElementAt<T> extends MonoFromFluxOperator<T, T> implements Fuseable {
    public final long d;
    public final T e;

    public static final class ElementAtSubscriber<T> extends Operators.MonoSubscriber<T, T> {
        public final T c;
        public long d;
        public final long e;
        public Subscription f;
        public boolean g;

        public ElementAtSubscriber(CoreSubscriber<? super T> coreSubscriber, long j, T t) {
            super(coreSubscriber);
            this.d = j;
            this.e = j;
            this.c = t;
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void cancel() {
            super.cancel();
            this.f.cancel();
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onComplete() {
            if (this.g) {
                return;
            }
            this.g = true;
            T t = this.c;
            if (t != null) {
                complete(t);
                return;
            }
            long j = this.e - this.d;
            this.actual.onError(Operators.onOperatorError(new IndexOutOfBoundsException("source had " + j + " elements, expected at least " + (this.e + 1)), this.actual.currentContext()));
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.g) {
                Operators.onErrorDropped(th, this.actual.currentContext());
            } else {
                this.g = true;
                this.actual.onError(th);
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscriber
        public void onNext(T t) {
            if (this.g) {
                Operators.onNextDropped(t, this.actual.currentContext());
                return;
            }
            long j = this.d;
            if (j != 0) {
                this.d = j - 1;
                Operators.onDiscard(t, this.actual.currentContext());
            } else {
                this.g = true;
                this.f.cancel();
                this.actual.onNext((Object) t);
                this.actual.onComplete();
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (Operators.validate(this.f, subscription)) {
                this.f = subscription;
                this.actual.onSubscribe(this);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
        public void request(long j) {
            super.request(j);
            if (j > 0) {
                this.f.request(Long.MAX_VALUE);
            }
        }

        @Override // reactor.core.publisher.Operators.MonoSubscriber, reactor.core.Scannable
        @Nullable
        public Object scanUnsafe(Scannable.Attr attr) {
            if (attr == Scannable.Attr.TERMINATED) {
                return Boolean.valueOf(this.g);
            }
            if (attr == Scannable.Attr.PARENT) {
                return this.f;
            }
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public MonoElementAt(Flux<? extends T> flux, long j) {
        super(flux);
        if (j >= 0) {
            this.d = j;
            this.e = null;
        } else {
            throw new IndexOutOfBoundsException("index >= required but it was " + j);
        }
    }

    @Override // reactor.core.publisher.MonoFromFluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new ElementAtSubscriber(coreSubscriber, this.d, this.e);
    }

    public MonoElementAt(Flux<? extends T> flux, long j, T t) {
        super(flux);
        if (j >= 0) {
            this.d = j;
            Objects.requireNonNull(t, "defaultValue");
            this.e = t;
        } else {
            throw new IndexOutOfBoundsException("index >= required but it was " + j);
        }
    }
}
