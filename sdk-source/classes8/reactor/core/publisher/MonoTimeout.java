package reactor.core.publisher;

import java.util.Objects;
import java.util.function.Function;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoTimeout<T, U, V> extends InternalMonoOperator<T, T> {
    public static final Function f = new Function() { // from class: reactor.core.publisher.l4
        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return MonoTimeout.x1(obj);
        }
    };
    public final Publisher<U> c;
    public final Publisher<? extends T> d;
    public final String e;

    public MonoTimeout(Mono<? extends T> mono, Publisher<U> publisher, String str) {
        super(mono);
        Objects.requireNonNull(publisher, "firstTimeout");
        this.c = publisher;
        this.d = null;
        this.e = str;
    }

    public static /* synthetic */ Object x1(Object obj) {
        return Flux.never();
    }

    @Override // reactor.core.publisher.MonoOperator, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        return attr == Scannable.Attr.RUN_STYLE ? Scannable.Attr.RunStyle.SYNC : super.scanUnsafe(attr);
    }

    @Override // reactor.core.publisher.OptimizableOperator
    public CoreSubscriber<? super T> u(CoreSubscriber<? super T> coreSubscriber) {
        return new FluxTimeout.TimeoutMainSubscriber(coreSubscriber, this.c, f, this.d, FluxTimeout.O1(this.source, this.e));
    }

    public MonoTimeout(Mono<? extends T> mono, Publisher<U> publisher, Publisher<? extends T> publisher2) {
        super(mono);
        Objects.requireNonNull(publisher, "firstTimeout");
        this.c = publisher;
        Objects.requireNonNull(publisher2, "other");
        this.d = publisher2;
        this.e = null;
    }
}
