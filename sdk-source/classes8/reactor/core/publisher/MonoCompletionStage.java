package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.function.BiFunction;
import reactor.core.CoreSubscriber;
import reactor.core.Exceptions;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class MonoCompletionStage<T> extends Mono<T> implements Fuseable, Scannable {
    public final CompletionStage<? extends T> b;
    public final boolean c;

    public MonoCompletionStage(CompletionStage<? extends T> completionStage, boolean z) {
        Objects.requireNonNull(completionStage, "future");
        this.b = completionStage;
        this.c = z;
    }

    public static /* synthetic */ Object x1(Operators.MonoSubscriber monoSubscriber, CoreSubscriber coreSubscriber, Object obj, Throwable th) {
        if (monoSubscriber.isCancelled()) {
            Context contextCurrentContext = monoSubscriber.currentContext();
            if (th == null || (th instanceof CancellationException)) {
                Operators.onDiscard(obj, contextCurrentContext);
            } else {
                Operators.onErrorDropped(th, contextCurrentContext);
                Operators.onDiscard(obj, contextCurrentContext);
            }
            return null;
        }
        try {
            if (th instanceof CompletionException) {
                coreSubscriber.onError(th.getCause());
            } else if (th != null) {
                coreSubscriber.onError(th);
            } else if (obj != null) {
                monoSubscriber.complete(obj);
            } else {
                coreSubscriber.onComplete();
            }
            return null;
        } catch (Throwable th2) {
            Operators.onErrorDropped(th2, coreSubscriber.currentContext());
            throw Exceptions.bubble(th2);
        }
    }

    @Override // reactor.core.Scannable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.RUN_STYLE) {
            return Scannable.Attr.RunStyle.ASYNC;
        }
        return null;
    }

    @Override // reactor.core.publisher.Mono, reactor.core.CorePublisher
    public void subscribe(final CoreSubscriber<? super T> coreSubscriber) {
        final Operators.MonoSubscriber<T, T> monoSubscriber = this.c ? new Operators.MonoSubscriber<>(coreSubscriber) : new Operators.MonoSubscriber<T, T>(coreSubscriber) { // from class: reactor.core.publisher.MonoCompletionStage.1
            @Override // reactor.core.publisher.Operators.MonoSubscriber, org.reactivestreams.Subscription
            public void cancel() {
                super.cancel();
                CompletionStage<? extends T> completionStage = MonoCompletionStage.this.b;
                if (completionStage instanceof Future) {
                    try {
                        ((Future) completionStage).cancel(true);
                    } catch (Throwable th) {
                        Operators.onErrorDropped(th, currentContext());
                    }
                }
            }
        };
        coreSubscriber.onSubscribe(monoSubscriber);
        if (monoSubscriber.isCancelled()) {
            return;
        }
        this.b.handle(new BiFunction() { // from class: reactor.core.publisher.f4
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return MonoCompletionStage.x1(monoSubscriber, coreSubscriber, obj, (Throwable) obj2);
            }
        });
    }
}
