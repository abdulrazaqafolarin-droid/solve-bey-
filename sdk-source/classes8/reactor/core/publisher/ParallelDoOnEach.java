package reactor.core.publisher;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ParallelDoOnEach<T> extends ParallelFlux<T> implements Scannable {
    public final ParallelFlux<T> a;
    public final BiConsumer<Context, ? super T> b;
    public final BiConsumer<Context, ? super Throwable> c;
    public final Consumer<Context> d;

    public class DoOnEachSignalPeek implements SignalPeek<T> {
        public Consumer<? super T> a;
        public Consumer<? super Throwable> b;
        public Runnable c;

        public DoOnEachSignalPeek(final Context context) {
            this.a = ParallelDoOnEach.this.b != null ? new Consumer() { // from class: reactor.core.publisher.v4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.I(context, obj);
                }
            } : null;
            this.b = ParallelDoOnEach.this.c != null ? new Consumer() { // from class: reactor.core.publisher.w4
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.J(context, (Throwable) obj);
                }
            } : null;
            this.c = ParallelDoOnEach.this.d != null ? new Runnable() { // from class: reactor.core.publisher.x4
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.K(context);
                }
            } : null;
        }

        @Override // reactor.core.publisher.SignalPeek
        public Runnable C() {
            return this.c;
        }

        @Override // reactor.core.publisher.SignalPeek
        public Runnable F() {
            return null;
        }

        public final /* synthetic */ void I(Context context, Object obj) {
            ParallelDoOnEach.this.b.accept(context, obj);
        }

        public final /* synthetic */ void J(Context context, Throwable th) {
            ParallelDoOnEach.this.c.accept(context, th);
        }

        public final /* synthetic */ void K(Context context) {
            ParallelDoOnEach.this.d.accept(context);
        }

        @Override // reactor.core.publisher.SignalPeek
        public Runnable p() {
            return null;
        }

        @Override // reactor.core.publisher.SignalPeek
        public Consumer<? super T> q() {
            return this.a;
        }

        @Override // reactor.core.Scannable
        public Object scanUnsafe(Scannable.Attr attr) {
            return null;
        }

        @Override // reactor.core.publisher.SignalPeek
        public Consumer<? super Subscription> w() {
            return null;
        }

        @Override // reactor.core.publisher.SignalPeek
        public Consumer<? super Throwable> x() {
            return this.b;
        }

        @Override // reactor.core.publisher.SignalPeek
        public LongConsumer y() {
            return null;
        }
    }

    public ParallelDoOnEach(ParallelFlux<T> parallelFlux, @Nullable BiConsumer<Context, ? super T> biConsumer, @Nullable BiConsumer<Context, ? super Throwable> biConsumer2, @Nullable Consumer<Context> consumer) {
        this.a = parallelFlux;
        this.b = biConsumer;
        this.c = biConsumer2;
        this.d = consumer;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int getPrefetch() {
        return this.a.getPrefetch();
    }

    @Override // reactor.core.publisher.ParallelFlux
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        if (attr == Scannable.Attr.PREFETCH) {
            return Integer.valueOf(getPrefetch());
        }
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.ParallelFlux
    public void subscribe(CoreSubscriber<? super T>[] coreSubscriberArr) {
        if (validate(coreSubscriberArr)) {
            int length = coreSubscriberArr.length;
            CoreSubscriber<? super T>[] coreSubscriberArr2 = new CoreSubscriber[length];
            boolean z = coreSubscriberArr[0] instanceof Fuseable.ConditionalSubscriber;
            for (int i = 0; i < length; i++) {
                CoreSubscriber<? super T> coreSubscriber = coreSubscriberArr[i];
                DoOnEachSignalPeek doOnEachSignalPeek = new DoOnEachSignalPeek(coreSubscriber.currentContext());
                if (z) {
                    coreSubscriberArr2[i] = new FluxPeekFuseable.PeekConditionalSubscriber((Fuseable.ConditionalSubscriber) coreSubscriber, doOnEachSignalPeek);
                } else {
                    coreSubscriberArr2[i] = new FluxPeek.PeekSubscriber(coreSubscriber, doOnEachSignalPeek);
                }
            }
            this.a.subscribe(coreSubscriberArr2);
        }
    }
}
