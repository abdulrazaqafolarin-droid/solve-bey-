package reactor.core.publisher;

import java.io.Serializable;
import java.util.Objects;
import org.reactivestreams.Subscription;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;
import reactor.util.context.ContextView;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class ImmutableSignal<T> implements Signal<T>, Serializable {
    public static final Signal<?> c = new ImmutableSignal(Context.empty(), SignalType.ON_COMPLETE, null, null, null);
    private static final long serialVersionUID = -2004454746525418508L;
    public final transient ContextView a;
    public final transient Subscription b;
    private final Throwable throwable;
    private final SignalType type;
    private final T value;

    /* JADX INFO: renamed from: reactor.core.publisher.ImmutableSignal$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SignalType.values().length];
            a = iArr;
            try {
                iArr[SignalType.ON_SUBSCRIBE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SignalType.ON_NEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SignalType.ON_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SignalType.ON_COMPLETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public ImmutableSignal(ContextView contextView, SignalType signalType, @Nullable T t, @Nullable Throwable th, @Nullable Subscription subscription) {
        this.a = contextView;
        this.value = t;
        this.b = subscription;
        this.throwable = th;
        this.type = signalType;
    }

    public static <U> Signal<U> d() {
        return (Signal<U>) c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Signal)) {
            Signal signal = (Signal) obj;
            if (getType() != signal.getType()) {
                return false;
            }
            if (isOnComplete()) {
                return true;
            }
            if (isOnSubscribe()) {
                return Objects.equals(getSubscription(), signal.getSubscription());
            }
            if (isOnError()) {
                return Objects.equals(getThrowable(), signal.getThrowable());
            }
            if (isOnNext()) {
                return Objects.equals(get(), signal.get());
            }
        }
        return false;
    }

    @Override // reactor.core.publisher.Signal, java.util.function.Supplier
    @Nullable
    public T get() {
        return this.value;
    }

    @Override // reactor.core.publisher.Signal
    public ContextView getContextView() {
        return this.a;
    }

    @Override // reactor.core.publisher.Signal
    @Nullable
    public Subscription getSubscription() {
        return this.b;
    }

    @Override // reactor.core.publisher.Signal
    @Nullable
    public Throwable getThrowable() {
        return this.throwable;
    }

    @Override // reactor.core.publisher.Signal
    public SignalType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = getType().hashCode();
        if (isOnError()) {
            return (iHashCode * 31) + (getThrowable() != null ? getThrowable().hashCode() : 0);
        }
        if (isOnNext()) {
            return (iHashCode * 31) + (get() != null ? get().hashCode() : 0);
        }
        if (isOnSubscribe()) {
            return (iHashCode * 31) + (getSubscription() != null ? getSubscription().hashCode() : 0);
        }
        return iHashCode;
    }

    public String toString() {
        int i = AnonymousClass1.a[getType().ordinal()];
        if (i == 1) {
            return String.format("onSubscribe(%s)", getSubscription());
        }
        if (i == 2) {
            return String.format("onNext(%s)", get());
        }
        if (i != 3) {
            return i != 4 ? String.format("Signal type=%s", getType()) : "onComplete()";
        }
        return String.format("onError(%s)", getThrowable());
    }
}
