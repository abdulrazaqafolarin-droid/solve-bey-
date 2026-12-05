package com.azure.core.util;

import com.azure.core.implementation.ReflectionUtils;
import com.azure.core.implementation.ReflectiveInvoker;
import com.azure.core.util.logging.ClientLogger;
import java.time.Duration;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public final class SharedExecutorService implements ExecutorService {
    public static final ClientLogger b;
    public static final AtomicLong c;
    public static final int d;
    public static final int e;
    public static final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final SharedExecutorService f1270g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final boolean f1271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ReflectiveInvoker f1272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ReflectiveInvoker f1273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ReflectiveInvoker f1274k;
    public final ExecutorService a = h();

    static {
        boolean z;
        ReflectiveInvoker methodInvoker;
        ReflectiveInvoker methodInvoker2;
        ClientLogger clientLogger = new ClientLogger((Class<?>) SharedExecutorService.class);
        b = clientLogger;
        c = new AtomicLong();
        d = ((Integer) m("azure.sdk.shared.threadpool.maxpoolsize", "AZURE_SDK_SHARED_THREADPOOL_MAXPOOLSIZE", new Function() { // from class: com.azure.core.util.b1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(Integer.parseInt((String) obj));
            }
        }, Integer.valueOf(Runtime.getRuntime().availableProcessors() * 10))).intValue();
        e = ((Integer) m("azure.sdk.shared.threadpool.keepalivemillis", "AZURE_SDK_SHARED_THREADPOOL_KEEPALIVEMILLIS", new Function() { // from class: com.azure.core.util.b1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Integer.valueOf(Integer.parseInt((String) obj));
            }
        }, 60000)).intValue();
        f = ((Boolean) m("azure.sdk.shared.threadpool.usevirtualthreads", "AZURE_SDK_SHARED_THREADPOOL_USEVIRTUALTHREADS", new Function() { // from class: com.azure.core.util.c1
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return Boolean.valueOf(Boolean.parseBoolean((String) obj));
            }
        }, Boolean.TRUE)).booleanValue();
        f1270g = new SharedExecutorService();
        ReflectiveInvoker reflectiveInvoker = null;
        try {
            ReflectiveInvoker methodInvoker3 = ReflectionUtils.getMethodInvoker(null, Class.forName("java.lang.Thread").getDeclaredMethod("ofVirtual", null));
            methodInvoker2 = ReflectionUtils.getMethodInvoker(null, Class.forName("java.lang.Thread$Builder").getDeclaredMethod("name", String.class));
            methodInvoker = ReflectionUtils.getMethodInvoker(null, Class.forName("java.lang.Thread$Builder").getDeclaredMethod("factory", null));
            clientLogger.verbose("Virtual threads are supported in the current runtime.");
            z = true;
            reflectiveInvoker = methodInvoker3;
        } catch (Exception | LinkageError e2) {
            b.atVerbose().addKeyValue("runtime", System.getProperty("java.version")).log("Virtual threads are not supported in the current runtime.", e2);
            z = false;
            methodInvoker = null;
            methodInvoker2 = null;
        }
        f1271h = z;
        f1272i = reflectiveInvoker;
        f1273j = methodInvoker2;
        f1274k = methodInvoker;
    }

    public static ThreadFactory d() {
        return new ThreadFactory() { // from class: com.azure.core.util.a1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return SharedExecutorService.n(runnable);
            }
        };
    }

    public static SharedExecutorService getInstance() {
        return f1270g;
    }

    public static ExecutorService h() {
        ThreadFactory threadFactoryD;
        if (f1271h && f) {
            try {
                ClientLogger clientLogger = b;
                clientLogger.verbose("Attempting to create a virtual thread factory.");
                threadFactoryD = k();
                clientLogger.verbose("Successfully created a virtual thread factory.");
            } catch (Exception e2) {
                b.info("Failed to create a virtual thread factory, falling back to non-virtual threads.", e2);
                threadFactoryD = d();
            }
        } else {
            threadFactoryD = d();
        }
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, d, e, TimeUnit.MILLISECONDS, new SynchronousQueue(), threadFactoryD);
        CoreUtils.addShutdownHookSafely(CoreUtils.e(threadPoolExecutor, Duration.ofSeconds(5L)));
        return threadPoolExecutor;
    }

    public static ThreadFactory k() throws Exception {
        Object objInvokeStatic = f1272i.invokeStatic(new Object[0]);
        f1273j.invokeWithArguments(objInvokeStatic, "azure-sdk-global-thread-");
        return (ThreadFactory) f1274k.invokeWithArguments(objInvokeStatic, new Object[0]);
    }

    public static <T> T m(String str, String str2, Function<String, T> function, T t) {
        String strF = Configuration.getGlobalConfiguration().f(str, str2, ConfigurationProperty.f1246j);
        if (strF == null) {
            b.atVerbose().addKeyValue("systemProperty", str).addKeyValue("envVar", str2).addKeyValue("defaultValue", t).log("Configuration value not found, using default.");
            return t;
        }
        try {
            T tApply = function.apply(strF);
            b.atVerbose().addKeyValue("systemProperty", str).addKeyValue("envVar", str2).addKeyValue("value", strF).log("Found configuration value.");
            return tApply;
        } catch (RuntimeException unused) {
            b.atVerbose().addKeyValue("systemProperty", str).addKeyValue("envVar", str2).addKeyValue("value", strF).addKeyValue("defaultValue", t).log("Failed to convert found configuration value, using default.");
            return t;
        }
    }

    public static /* synthetic */ Thread n(Runnable runnable) {
        Thread thread = new Thread(runnable, "azure-sdk-global-thread-" + c.getAndIncrement());
        thread.setDaemon(true);
        return thread;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j2, TimeUnit timeUnit) {
        throw ((UnsupportedOperationException) b.logThrowableAsError(new UnsupportedOperationException("This executor service is shared and cannot be terminated.")));
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        l().execute(runnable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        return l().invokeAll(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) throws ExecutionException, InterruptedException {
        return (T) l().invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    public final ExecutorService l() {
        return this.a;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw ((UnsupportedOperationException) b.logThrowableAsError(new UnsupportedOperationException("This executor service is shared and cannot be shut down.")));
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        throw ((UnsupportedOperationException) b.logThrowableAsError(new UnsupportedOperationException("This executor service is shared and cannot be shut down.")));
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        return l().submit(callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j2, TimeUnit timeUnit) throws InterruptedException {
        return l().invokeAll(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        return (T) l().invokeAny(collection, j2, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        return l().submit(runnable, t);
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        return l().submit(runnable);
    }
}
