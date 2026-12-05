package reactor.core.publisher;

import java.util.Iterator;
import java.util.Objects;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoFirstWithValue<T> extends Mono<T> implements SourceProducer<T> {
    public final Mono<? extends T>[] b;
    public final Iterable<? extends Mono<? extends T>> c;

    public MonoFirstWithValue(Mono<? extends T>[] monoArr) {
        Objects.requireNonNull(monoArr, "array");
        this.b = monoArr;
        this.c = null;
    }

    @Override // reactor.core.publisher.SourceProducer, reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.SYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        int length;
        Publisher<? extends T>[] publisherArr = this.b;
        if (publisherArr == null) {
            publisherArr = new Publisher[8];
            try {
                Iterator<? extends Mono<? extends T>> it = this.c.iterator();
                Objects.requireNonNull(it, "The iterator returned is null");
                Iterator<? extends Mono<? extends T>> it2 = it;
                length = 0;
                while (it2.hasNext()) {
                    try {
                        try {
                            Mono<? extends T> next = it2.next();
                            Objects.requireNonNull(next, "The Publisher returned by the iterator is null");
                            Mono<? extends T> mono = next;
                            if (length == publisherArr.length) {
                                Publisher<? extends T>[] publisherArr2 = new Publisher[(length >> 2) + length];
                                System.arraycopy(publisherArr, 0, publisherArr2, 0, length);
                                publisherArr = publisherArr2;
                            }
                            publisherArr[length] = mono;
                            length++;
                        } catch (Throwable th) {
                            Operators.error(coreSubscriber, Operators.onOperatorError(th, coreSubscriber.currentContext()));
                            return;
                        }
                    } catch (Throwable th2) {
                        Operators.error(coreSubscriber, Operators.onOperatorError(th2, coreSubscriber.currentContext()));
                        return;
                    }
                }
            } catch (Throwable th3) {
                Operators.error(coreSubscriber, Operators.onOperatorError(th3, coreSubscriber.currentContext()));
                return;
            }
        } else {
            length = publisherArr.length;
        }
        if (length == 0) {
            Operators.complete(coreSubscriber);
            return;
        }
        if (length != 1) {
            new FluxFirstWithValue.RaceValuesCoordinator(length).b(publisherArr, length, coreSubscriber);
            return;
        }
        Publisher<? extends T> publisher = publisherArr[0];
        if (publisher == null) {
            Operators.error(coreSubscriber, Operators.onOperatorError(new NullPointerException("The single source Publisher is null"), coreSubscriber.currentContext()));
        } else {
            publisher.subscribe(coreSubscriber);
        }
    }

    @SafeVarargs
    @Nullable
    public final MonoFirstWithValue<T> w1(Mono<? extends T>... monoArr) {
        Objects.requireNonNull(monoArr, "others");
        if (monoArr.length == 0) {
            return this;
        }
        Mono<? extends T>[] monoArr2 = this.b;
        if (monoArr2 == null) {
            return null;
        }
        int length = monoArr2.length;
        int length2 = monoArr.length;
        Mono[] monoArr3 = new Mono[length + length2];
        System.arraycopy(monoArr2, 0, monoArr3, 0, length);
        System.arraycopy(monoArr, 0, monoArr3, length, length2);
        return new MonoFirstWithValue<>(monoArr3);
    }

    @SafeVarargs
    public MonoFirstWithValue(Mono<? extends T> mono, Mono<? extends T>... monoArr) {
        Objects.requireNonNull(mono, "first");
        Objects.requireNonNull(monoArr, "others");
        Mono<? extends T>[] monoArr2 = new Mono[monoArr.length + 1];
        monoArr2[0] = mono;
        System.arraycopy(monoArr, 0, monoArr2, 1, monoArr.length);
        this.b = monoArr2;
        this.c = null;
    }

    public MonoFirstWithValue(Iterable<? extends Mono<? extends T>> iterable) {
        this.b = null;
        Objects.requireNonNull(iterable);
        this.c = iterable;
    }
}
