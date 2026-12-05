package reactor.core.publisher;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.LongConsumer;
import java.util.logging.Level;
import org.reactivestreams.Subscription;
import reactor.core.CorePublisher;
import reactor.core.Fuseable;
import reactor.core.Scannable;
import reactor.util.Logger;
import reactor.util.Loggers;
import reactor.util.annotation.Nullable;
import reactor.util.context.Context;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
final class SignalLogger<IN> implements SignalPeek<IN> {
    public static final AtomicLong h = new AtomicLong(1);
    public final CorePublisher<IN> a;
    public final Logger b;
    public final boolean c;
    public final int d;
    public final Level e;
    public final String f;
    public final long g;

    public SignalLogger(CorePublisher<IN> corePublisher, @Nullable String str, Level level, boolean z, SignalType... signalTypeArr) {
        this(corePublisher, str, level, z, new Function() { // from class: reactor.core.publisher.s5
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Loggers.getLogger((String) obj);
            }
        }, signalTypeArr);
    }

    public static String b0(@Nullable Subscription subscription) {
        if (subscription == null) {
            return "null subscription";
        }
        StringBuilder sb = new StringBuilder();
        if (subscription instanceof Fuseable.SynchronousSubscription) {
            sb.append("[Synchronous Fuseable] ");
        } else if (subscription instanceof Fuseable.QueueSubscription) {
            sb.append("[Fuseable] ");
        }
        Class<?> cls = subscription.getClass();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = cls.getName();
        }
        sb.append(canonicalName.replaceFirst(cls.getPackage().getName() + ".", ""));
        return sb.toString();
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable C() {
        if ((this.d & 8) != 8) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new Runnable() { // from class: reactor.core.publisher.t5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.R();
                }
            };
        }
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable F() {
        if ((this.d & 2) != 2) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new Runnable() { // from class: reactor.core.publisher.p5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Q();
                }
            };
        }
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Context> G() {
        if ((this.d & 256) != 256) {
            return null;
        }
        if ((this.e == Level.FINE && this.b.isDebugEnabled()) || (this.e == Level.FINEST && this.b.isTraceEnabled())) {
            return new Consumer() { // from class: reactor.core.publisher.n5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.S((Context) obj);
                }
            };
        }
        return null;
    }

    public final /* synthetic */ void P() {
        Z(SignalType.AFTER_TERMINATE, "");
    }

    public final /* synthetic */ void Q() {
        Z(SignalType.CANCEL, "");
    }

    public final /* synthetic */ void R() {
        Z(SignalType.ON_COMPLETE, "");
    }

    public final /* synthetic */ void S(Context context) {
        Z(SignalType.CURRENT_CONTEXT, context);
    }

    public final /* synthetic */ void T(String str, Throwable th) {
        this.b.trace(str, SignalType.ON_ERROR, th, this.a);
        this.b.trace("", th);
    }

    public final /* synthetic */ void U(String str, Throwable th) {
        this.b.debug(str, SignalType.ON_ERROR, th, this.a);
        this.b.debug("", th);
    }

    public final /* synthetic */ void V(String str, Throwable th) {
        this.b.error(str, SignalType.ON_ERROR, th, this.a);
        this.b.error("", th);
    }

    public final /* synthetic */ void W(Object obj) {
        a0(SignalType.ON_NEXT, obj);
    }

    public final /* synthetic */ void X(long j) {
        Z(SignalType.REQUEST, Long.MAX_VALUE == j ? "unbounded" : Long.valueOf(j));
    }

    public final /* synthetic */ void Y(Subscription subscription) {
        Z(SignalType.ON_SUBSCRIBE, b0(subscription));
    }

    public void Z(SignalType signalType, Object obj) {
        String str = this.c ? "| {}({})" : "{}({})";
        if (this.f != null) {
            str = str + " " + this.f;
        }
        Level level = this.e;
        if (level == Level.FINEST) {
            this.b.trace(str, signalType, obj);
            return;
        }
        if (level == Level.FINE) {
            this.b.debug(str, signalType, obj);
            return;
        }
        if (level == Level.INFO) {
            this.b.info(str, signalType, obj);
        } else if (level == Level.WARNING) {
            this.b.warn(str, signalType, obj);
        } else if (level == Level.SEVERE) {
            this.b.error(str, signalType, obj);
        }
    }

    public void a0(SignalType signalType, Object obj) {
        if (obj instanceof Fuseable.QueueSubscription) {
            obj = String.valueOf(obj);
            if (this.b.isDebugEnabled()) {
                this.b.debug("A Fuseable Subscription has been passed to the logging framework, this is generally a sign of a misplaced log(), eg. 'window(2).log()' instead of 'window(2).flatMap(w -> w.log())'");
            }
        }
        try {
            Z(signalType, obj);
        } catch (UnsupportedOperationException e) {
            Z(signalType, String.valueOf(obj));
            if (this.b.isDebugEnabled()) {
                this.b.debug("UnsupportedOperationException has been raised by the logging framework, does your log() placement make sense? eg. 'window(2).log()' instead of 'window(2).flatMap(w -> w.log())'", e);
            }
        }
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Runnable p() {
        if ((this.d & 1) != 1) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new Runnable() { // from class: reactor.core.publisher.o5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.P();
                }
            };
        }
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super IN> q() {
        if ((this.d & 32) != 32) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new Consumer() { // from class: reactor.core.publisher.l5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.W(obj);
                }
            };
        }
        return null;
    }

    @Override // reactor.core.Scannable
    @Nullable
    public Object scanUnsafe(Scannable.Attr attr) {
        if (attr == Scannable.Attr.PARENT) {
            return this.a;
        }
        return null;
    }

    public String toString() {
        return "/loggers/" + this.b.getName() + "/" + this.g;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Subscription> w() {
        if ((this.d & 64) != 64) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new Consumer() { // from class: reactor.core.publisher.q5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.Y((Subscription) obj);
                }
            };
        }
        return null;
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public Consumer<? super Throwable> x() {
        Level level = this.e;
        Level level2 = Level.FINE;
        boolean z = false;
        boolean z2 = level == level2 && this.b.isDebugEnabled();
        Level level3 = this.e;
        Level level4 = Level.FINEST;
        boolean z3 = level3 == level4 && this.b.isTraceEnabled();
        Level level5 = this.e;
        if (level5 != level2 && level5 != level4 && this.b.isErrorEnabled()) {
            z = true;
        }
        if ((this.d & 16) != 16) {
            return null;
        }
        if (!z && !z2 && !z3) {
            return null;
        }
        final String str = this.c ? "| {}({})" : "{}({})";
        if (this.f != null) {
            str = str + " " + this.f;
        }
        if (z3) {
            return new Consumer() { // from class: reactor.core.publisher.u5
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.T(str, (Throwable) obj);
                }
            };
        }
        return z2 ? new Consumer() { // from class: reactor.core.publisher.v5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.U(str, (Throwable) obj);
            }
        } : new Consumer() { // from class: reactor.core.publisher.m5
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                this.a.V(str, (Throwable) obj);
            }
        };
    }

    @Override // reactor.core.publisher.SignalPeek
    @Nullable
    public LongConsumer y() {
        if ((this.d & 4) != 4) {
            return null;
        }
        if (this.e != Level.INFO || this.b.isInfoEnabled()) {
            return new LongConsumer() { // from class: reactor.core.publisher.r5
                @Override // java.util.function.LongConsumer
                public final void accept(long j) {
                    this.a.X(j);
                }
            };
        }
        return null;
    }

    public SignalLogger(CorePublisher<IN> corePublisher, @Nullable String str, Level level, boolean z, Function<String, Logger> function, @Nullable SignalType... signalTypeArr) {
        String str2;
        Objects.requireNonNull(corePublisher, "source");
        this.a = corePublisher;
        long andIncrement = h.getAndIncrement();
        this.g = andIncrement;
        this.c = corePublisher instanceof Fuseable;
        if (z) {
            this.f = Traces.d(Traces.b.get().get());
        } else {
            this.f = null;
        }
        boolean z2 = str == null || str.isEmpty() || str.endsWith(".");
        if (z2 && str == null) {
            str = "reactor.";
        }
        if (z2) {
            if (corePublisher instanceof Mono) {
                str2 = str + "Mono." + corePublisher.getClass().getSimpleName().replace("Mono", "");
            } else if (corePublisher instanceof ParallelFlux) {
                str2 = str + "Parallel." + corePublisher.getClass().getSimpleName().replace("Parallel", "");
            } else {
                str2 = str + "Flux." + corePublisher.getClass().getSimpleName().replace("Flux", "");
            }
            str = str2 + "." + andIncrement;
        }
        this.b = function.apply(str);
        this.e = level;
        if (signalTypeArr == null || signalTypeArr.length == 0) {
            this.d = 510;
            return;
        }
        int i = 0;
        for (SignalType signalType : signalTypeArr) {
            if (signalType == SignalType.CANCEL) {
                i |= 2;
            } else if (signalType == SignalType.CURRENT_CONTEXT) {
                i |= 256;
            } else if (signalType == SignalType.ON_SUBSCRIBE) {
                i |= 64;
            } else if (signalType == SignalType.REQUEST) {
                i |= 4;
            } else if (signalType == SignalType.ON_NEXT) {
                i |= 32;
            } else if (signalType == SignalType.ON_ERROR) {
                i |= 16;
            } else if (signalType == SignalType.ON_COMPLETE) {
                i |= 8;
            } else if (signalType == SignalType.SUBSCRIBE) {
                i |= 128;
            } else if (signalType == SignalType.AFTER_TERMINATE) {
                i |= 1;
            }
        }
        this.d = i;
    }
}
