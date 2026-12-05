package reactor.core.publisher;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoPeekFuseable<T> extends InternalMonoOperator<T, T> implements Fuseable, SignalPeek<T> {
    public final Consumer<? super Subscription> c;
    public final Consumer<? super T> d;
    public final LongConsumer e;
    public final Runnable f;

    public MonoPeekFuseable(Mono<? extends T> mono, @Nullable Consumer<? super Subscription> consumer, @Nullable Consumer<? super T> consumer2, @Nullable LongConsumer longConsumer, @Nullable Runnable runnable) {
        super(mono);
        this.c = consumer;
        this.d = consumer2;
        this.e = longConsumer;
        this.f = runnable;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable C() {
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable F() {
        return this.f;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable p() {
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super T> q() {
        return this.d;
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return coreSubscriber instanceof Fuseable.ConditionalSubscriber ? new FluxPeekFuseable.PeekFuseableConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, this) : new FluxPeekFuseable.PeekFuseableSubscriber(coreSubscriber, this);
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Subscription> w() {
        return this.c;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Throwable> x() {
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public LongConsumer y() {
        return this.e;
    }
}
