package com.azure.core.implementation.util;

import androidx.work.WorkRequest;
import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.ReferenceManager;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.logging.LogLevel;
import java.lang.ref.ReferenceQueue;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.function.Supplier;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class ReferenceManagerImpl implements ReferenceManager {
    public static final ClientLogger c = new ClientLogger((Class<?>) ReferenceManagerImpl.class);
    public static final Object d;
    public static final ReflectiveInvoker e;
    public final CleanableReference<?> a;
    public final ReferenceQueue<Object> b;

    static {
        Object objInvoke;
        ReflectiveInvoker methodInvoker = null;
        try {
            Class<?> cls = Class.forName("java.lang.ref.Cleaner");
            objInvoke = cls.getDeclaredMethod("create", ThreadFactory.class).invoke(null, new ThreadFactory() { // from class: com.azure.core.implementation.util.y
                @Override // java.util.concurrent.ThreadFactory
                public final Thread newThread(Runnable runnable) {
                    return ReferenceManagerImpl.n(runnable);
                }
            });
            try {
                methodInvoker = ReflectionUtils.getMethodInvoker(cls, cls.getDeclaredMethod("register", Object.class, Runnable.class), false);
            } catch (Exception e2) {
                e = e2;
                c.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.util.z
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return ReferenceManagerImpl.o();
                    }
                }, e);
            }
        } catch (Exception e3) {
            e = e3;
            objInvoke = null;
        }
        d = objInvoke;
        e = methodInvoker;
    }

    public ReferenceManagerImpl() {
        if (d != null) {
            this.b = null;
            this.a = null;
            return;
        }
        this.b = new ReferenceQueue<>();
        this.a = new CleanableReference<>();
        final Thread thread = new Thread(new Runnable() { // from class: com.azure.core.implementation.util.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.g();
            }
        }, "azure-sdk-referencemanager");
        new CleanableReference(this, new Runnable() { // from class: com.azure.core.implementation.util.b0
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceManagerImpl.m(thread);
            }
        }, this);
        thread.setDaemon(true);
        thread.start();
    }

    public static /* synthetic */ String j() {
        return "ReferenceManager Thread interrupted while waiting for a reference to clean.";
    }

    public static /* synthetic */ String k() {
        return "Cleaning a reference threw an exception.";
    }

    public static /* synthetic */ String l() {
        return "Failed to shutdown ReferenceManager thread.";
    }

    public static /* synthetic */ void m(Thread thread) {
        try {
            thread.join();
        } catch (InterruptedException e2) {
            c.log(LogLevel.WARNING, new Supplier() { // from class: com.azure.core.implementation.util.c0
                @Override // java.util.function.Supplier
                public final Object get() {
                    return ReferenceManagerImpl.l();
                }
            }, e2);
        }
    }

    public static /* synthetic */ Thread n(Runnable runnable) {
        return new Thread(runnable, "azure-sdk-referencemanager");
    }

    public static /* synthetic */ String o() {
        return "Unable to use java.lang.ref.Cleaner to manage references.";
    }

    public void g() {
        CleanableReference cleanableReference;
        while (this.a.b()) {
            try {
                cleanableReference = (CleanableReference) this.b.remove(WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS);
            } catch (InterruptedException e2) {
                c.log(LogLevel.VERBOSE, new Supplier() { // from class: com.azure.core.implementation.util.d0
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return ReferenceManagerImpl.j();
                    }
                }, e2);
                cleanableReference = null;
            }
            if (cleanableReference != null) {
                try {
                    cleanableReference.a();
                } catch (Exception e3) {
                    c.log(LogLevel.INFORMATIONAL, new Supplier() { // from class: com.azure.core.implementation.util.e0
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            return ReferenceManagerImpl.k();
                        }
                    }, e3);
                }
            }
        }
    }

    public CleanableReference<?> h() {
        return this.a;
    }

    public ReferenceQueue<Object> i() {
        return this.b;
    }

    @Override // com.azure.core.util.ReferenceManager
    public void register(Object obj, Runnable runnable) {
        Objects.requireNonNull(obj, "'object' cannot be null.");
        Objects.requireNonNull(runnable, "'cleanupAction' cannot be null.");
        Object obj2 = d;
        if (obj2 == null) {
            new CleanableReference(obj, runnable, this);
            return;
        }
        try {
            e.invokeWithArguments(obj2, obj, runnable);
        } catch (Exception e2) {
            if (!(e2 instanceof RuntimeException)) {
                throw c.logExceptionAsError(new RuntimeException(e2));
            }
            throw c.logExceptionAsError((RuntimeException) e2);
        }
    }
}
