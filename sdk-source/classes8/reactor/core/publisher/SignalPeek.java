package reactor.core.publisher;

import java.util.function.Consumer;
import java.util.function.LongConsumer;
import org.reactivestreams.Subscription;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
interface SignalPeek<T> extends Scannable {
    @Nullable
    Runnable C();

    @Nullable
    Runnable F();

    @Nullable
    default Consumer<? super Context> G() {
        return null;
    }

    @Nullable
    Runnable p();

    @Nullable
    Consumer<? super T> q();

    @Nullable
    Consumer<? super Subscription> w();

    @Nullable
    Consumer<? super Throwable> x();

    @Nullable
    LongConsumer y();
}
