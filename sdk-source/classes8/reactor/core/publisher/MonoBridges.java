package reactor.core.publisher;

import java.util.function.Function;
import org.reactivestreams.Publisher;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoBridges {
    public static Mono<Void> a(Publisher<?>[] publisherArr) {
        return Mono.when(publisherArr);
    }

    public static <R> Mono<R> b(Function<? super Object[], ? extends R> function, Mono<?>[] monoArr) {
        return Mono.zip(function, monoArr);
    }
}
