package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.stream.Stream;
import org.reactivestreams.Subscription;
import reactor.core.CoreSubscriber;
import reactor.core.Scannable;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class UnicastManySinkNoBackpressure<T> extends Flux<T> implements InternalManySink<T>, Subscription, ContextHolder {
    public static final AtomicReferenceFieldUpdater<UnicastManySinkNoBackpressure, State> j = AtomicReferenceFieldUpdater.newUpdater(UnicastManySinkNoBackpressure.class, State.class, "g");
    public static final AtomicLongFieldUpdater<UnicastManySinkNoBackpressure> k = AtomicLongFieldUpdater.newUpdater(UnicastManySinkNoBackpressure.class, "i");
    public volatile State g;
    public volatile CoreSubscriber<? super T> h = null;
    public volatile long i;

    /* JADX INFO: renamed from: reactor.core.publisher.UnicastManySinkNoBackpressure$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[State.values().length];
            a = iArr;
            try {
                iArr[State.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[State.SUBSCRIBED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[State.TERMINATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[State.CANCELLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum State {
        INITIAL,
        SUBSCRIBED,
        TERMINATED,
        CANCELLED
    }

    public UnicastManySinkNoBackpressure() {
        j.lazySet(this, State.INITIAL);
    }

    public static <E> UnicastManySinkNoBackpressure<E> O1() {
        return new UnicastManySinkNoBackpressure<>();
    }

    @Override // org.reactivestreams.Subscription
    public void cancel() {
        if (j.getAndSet(this, State.CANCELLED) == State.SUBSCRIBED) {
            this.h = null;
        }
    }

    @Override // reactor.core.publisher.ContextHolder
    public Context currentContext() {
        CoreSubscriber<? super T> coreSubscriber = this.h;
        return coreSubscriber != null ? coreSubscriber.currentContext() : Context.empty();
    }

    @Override // reactor.core.publisher.Sinks.Many
    public int currentSubscriberCount() {
        return this.g == State.SUBSCRIBED ? 1 : 0;
    }

    @Override // reactor.core.Scannable
    public Stream<? extends Scannable> inners() {
        CoreSubscriber<? super T> coreSubscriber = this.h;
        return coreSubscriber == null ? Stream.empty() : Stream.of(Scannable.from(coreSubscriber));
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j2) {
        if (Operators.validate(j2)) {
            Operators.addCap(k, this, j2);
        }
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.ACTUAL) {
            return this.h;
        }
        if (attr == Scannable.Attr.TERMINATED) {
            return Boolean.valueOf(this.g == State.TERMINATED);
        }
        if (attr == Scannable.Attr.CANCELLED) {
            return Boolean.valueOf(this.g == State.CANCELLED);
        }
        return null;
    }

    @Override // reactor.core.publisher.Flux, reactor.core.CorePublisher
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        Objects.requireNonNull(coreSubscriber, "subscribe");
        if (!androidx.concurrent.futures.a.a(j, this, State.INITIAL, State.SUBSCRIBED)) {
            Operators.reportThrowInSubscribe(coreSubscriber, new IllegalStateException("Unicast Sinks.Many allows only a single Subscriber"));
        } else {
            this.h = coreSubscriber;
            coreSubscriber.onSubscribe(this);
        }
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitComplete() {
        State state;
        do {
            state = this.g;
            int i = AnonymousClass1.a[state.ordinal()];
            if (i == 1) {
                return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
            }
            if (i != 2) {
                if (i == 3) {
                    return Sinks.EmitResult.FAIL_TERMINATED;
                }
                if (i == 4) {
                    return Sinks.EmitResult.FAIL_CANCELLED;
                }
                throw new IllegalStateException();
            }
        } while (!androidx.concurrent.futures.a.a(j, this, state, State.TERMINATED));
        this.h.onComplete();
        this.h = null;
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitError(Throwable th) {
        State state;
        Objects.requireNonNull(th, "t");
        do {
            state = this.g;
            int i = AnonymousClass1.a[state.ordinal()];
            if (i == 1) {
                return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
            }
            if (i != 2) {
                if (i == 3) {
                    return Sinks.EmitResult.FAIL_TERMINATED;
                }
                if (i == 4) {
                    return Sinks.EmitResult.FAIL_CANCELLED;
                }
                throw new IllegalStateException();
            }
        } while (!androidx.concurrent.futures.a.a(j, this, state, State.TERMINATED));
        this.h.onError(th);
        this.h = null;
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Sinks.EmitResult tryEmitNext(T t) {
        Objects.requireNonNull(t, "t");
        int i = AnonymousClass1.a[this.g.ordinal()];
        if (i == 1) {
            return Sinks.EmitResult.FAIL_ZERO_SUBSCRIBER;
        }
        if (i != 2) {
            if (i == 3) {
                return Sinks.EmitResult.FAIL_TERMINATED;
            }
            if (i == 4) {
                return Sinks.EmitResult.FAIL_CANCELLED;
            }
            throw new IllegalStateException();
        }
        if (this.i == 0) {
            return Sinks.EmitResult.FAIL_OVERFLOW;
        }
        this.h.onNext(t);
        Operators.produced(k, this, 1L);
        return Sinks.EmitResult.OK;
    }

    @Override // reactor.core.publisher.Sinks.Many
    public Flux<T> asFlux() {
        return this;
    }
}
