package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class FluxOnErrorResume<T> extends InternalFluxOperator<T, T> {
    public final Function<? super Throwable, ? extends Publisher<? extends T>> h;

    public static final class ResumeSubscriber<T> extends Operators.MultiSubscriptionSubscriber<T, T> {
        public final Function<? super Throwable, ? extends Publisher<? extends T>> n;
        public boolean o;

        public ResumeSubscriber(CoreSubscriber<? super T> coreSubscriber, Function<? super Throwable, ? extends Publisher<? extends T>> function) {
            super(coreSubscriber);
            this.n = function;
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, org.reactivestreams.Subscriber
        public void onError(Throwable th) {
            if (this.o) {
                this.a.onError(th);
                return;
            }
            this.o = true;
            try {
                Publisher<? extends T> publisherApply = this.n.apply(th);
                Objects.requireNonNull(publisherApply, "The nextFactory returned a null Publisher");
                publisherApply.subscribe(this);
            } catch (Throwable th2) {
                this.a.onError(Exceptions.addSuppressed(Operators.onOperatorError(th2, this.a.currentContext()), th));
            }
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // org.reactivestreams.Subscriber
        public void onNext(T t) {
            this.a.onNext((Object) t);
            if (this.o) {
                return;
            }
            I();
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.CoreSubscriber, org.reactivestreams.Subscriber
        public void onSubscribe(Subscription subscription) {
            if (!this.o) {
                this.a.onSubscribe(this);
            }
            J(subscription);
        }

        @Override // reactor.core.publisher.Operators.MultiSubscriptionSubscriber, reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
        }
    }

    public FluxOnErrorResume(Flux<? extends T> flux, Function<? super Throwable, ? extends Publisher<? extends T>> function) {
        super(flux);
        Objects.requireNonNull(function, "nextFactory");
        this.h = function;
    }

    @Override // reactor.core.publisher.InternalFluxOperator, reactor.core.publisher.FluxOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new ResumeSubscriber(coreSubscriber, this.h);
    }
}
