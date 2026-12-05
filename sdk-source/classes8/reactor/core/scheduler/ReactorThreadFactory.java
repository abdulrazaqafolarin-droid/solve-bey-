package reactor.core.scheduler;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import reactor.util.annotation.NonNull;
import reactor.util.annotation.Nullable;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes8.dex */
class ReactorThreadFactory implements ThreadFactory, Supplier<String>, Thread.UncaughtExceptionHandler {
    public final String a;
    public final AtomicLong b;
    public final boolean c;
    public final boolean d;

    @Nullable
    public final BiConsumer<Thread, Throwable> e;

    public static final class NonBlockingThread extends Thread implements NonBlocking {
        public NonBlockingThread(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    public ReactorThreadFactory(String str, AtomicLong atomicLong, boolean z, boolean z2, @Nullable BiConsumer<Thread, Throwable> biConsumer) {
        this.a = str;
        this.b = atomicLong;
        this.c = z;
        this.d = z2;
        this.e = biConsumer;
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String get() {
        return this.a;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(@NonNull Runnable runnable) {
        String str = this.a + "-" + this.b.incrementAndGet();
        Thread nonBlockingThread = this.d ? new NonBlockingThread(runnable, str) : new Thread(runnable, str);
        if (this.c) {
            nonBlockingThread.setDaemon(true);
        }
        if (this.e != null) {
            nonBlockingThread.setUncaughtExceptionHandler(this);
        }
        return nonBlockingThread;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        BiConsumer<Thread, Throwable> biConsumer = this.e;
        if (biConsumer == null) {
            return;
        }
        biConsumer.accept(thread, th);
    }
}
