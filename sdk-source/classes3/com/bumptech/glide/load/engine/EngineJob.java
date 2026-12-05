package com.bumptech.glide.load.engine;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.core.util.Pools;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.Executors;
import com.bumptech.glide.util.Preconditions;
import com.bumptech.glide.util.pool.FactoryPools;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class EngineJob<R> implements DecodeJob.Callback<R>, FactoryPools.Poolable {

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final EngineResourceFactory f102z = new EngineResourceFactory();
    public final ResourceCallbacksAndExecutors a;
    public final StateVerifier b;
    public final EngineResource.ResourceListener c;
    public final Pools.Pool<EngineJob<?>> d;
    public final EngineResourceFactory e;
    public final EngineJobListener f;
    public final GlideExecutor g;
    public final GlideExecutor h;
    public final GlideExecutor i;
    public final GlideExecutor j;
    public final AtomicInteger k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Key f103l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f104m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f105n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f106o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f107p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Resource<?> f108q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DataSource f109r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f110s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public GlideException f111t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f112u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public EngineResource<?> f113v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public DecodeJob<R> f114w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public volatile boolean f115x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f116y;

    public class CallLoadFailed implements Runnable {
        public final ResourceCallback a;

        public CallLoadFailed(ResourceCallback resourceCallback) {
            this.a = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (EngineJob.this) {
                    try {
                        if (EngineJob.this.a.b(this.a)) {
                            EngineJob.this.c(this.a);
                        }
                        EngineJob.this.f();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public class CallResourceReady implements Runnable {
        public final ResourceCallback a;

        public CallResourceReady(ResourceCallback resourceCallback) {
            this.a = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a.getLock()) {
                synchronized (EngineJob.this) {
                    try {
                        if (EngineJob.this.a.b(this.a)) {
                            EngineJob.this.f113v.a();
                            EngineJob.this.d(this.a);
                            EngineJob.this.o(this.a);
                        }
                        EngineJob.this.f();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    @VisibleForTesting
    public static class EngineResourceFactory {
        public <R> EngineResource<R> a(Resource<R> resource, boolean z2, Key key, EngineResource.ResourceListener resourceListener) {
            return new EngineResource<>(resource, z2, true, key, resourceListener);
        }
    }

    public static final class ResourceCallbackAndExecutor {
        public final ResourceCallback a;
        public final Executor b;

        public ResourceCallbackAndExecutor(ResourceCallback resourceCallback, Executor executor) {
            this.a = resourceCallback;
            this.b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ResourceCallbackAndExecutor) {
                return this.a.equals(((ResourceCallbackAndExecutor) obj).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public static final class ResourceCallbacksAndExecutors implements Iterable<ResourceCallbackAndExecutor> {
        public final List<ResourceCallbackAndExecutor> a;

        public ResourceCallbacksAndExecutors() {
            this(new ArrayList(2));
        }

        public static ResourceCallbackAndExecutor d(ResourceCallback resourceCallback) {
            return new ResourceCallbackAndExecutor(resourceCallback, Executors.directExecutor());
        }

        public void a(ResourceCallback resourceCallback, Executor executor) {
            this.a.add(new ResourceCallbackAndExecutor(resourceCallback, executor));
        }

        public boolean b(ResourceCallback resourceCallback) {
            return this.a.contains(d(resourceCallback));
        }

        public ResourceCallbacksAndExecutors c() {
            return new ResourceCallbacksAndExecutors(new ArrayList(this.a));
        }

        public void clear() {
            this.a.clear();
        }

        public void e(ResourceCallback resourceCallback) {
            this.a.remove(d(resourceCallback));
        }

        public boolean isEmpty() {
            return this.a.isEmpty();
        }

        @Override // java.lang.Iterable
        @NonNull
        public Iterator<ResourceCallbackAndExecutor> iterator() {
            return this.a.iterator();
        }

        public int size() {
            return this.a.size();
        }

        public ResourceCallbacksAndExecutors(List<ResourceCallbackAndExecutor> list) {
            this.a = list;
        }
    }

    public EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, engineJobListener, resourceListener, pool, f102z);
    }

    private synchronized void n() {
        if (this.f103l == null) {
            throw new IllegalArgumentException();
        }
        this.a.clear();
        this.f103l = null;
        this.f113v = null;
        this.f108q = null;
        this.f112u = false;
        this.f115x = false;
        this.f110s = false;
        this.f116y = false;
        this.f114w.s(false);
        this.f114w = null;
        this.f111t = null;
        this.f109r = null;
        this.d.release(this);
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void a(DecodeJob<?> decodeJob) {
        g().execute(decodeJob);
    }

    public synchronized void b(ResourceCallback resourceCallback, Executor executor) {
        try {
            this.b.throwIfRecycled();
            this.a.a(resourceCallback, executor);
            if (this.f110s) {
                h(1);
                executor.execute(new CallResourceReady(resourceCallback));
            } else if (this.f112u) {
                h(1);
                executor.execute(new CallLoadFailed(resourceCallback));
            } else {
                Preconditions.checkArgument(!this.f115x, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @GuardedBy("this")
    public void c(ResourceCallback resourceCallback) {
        try {
            resourceCallback.onLoadFailed(this.f111t);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    @GuardedBy("this")
    public void d(ResourceCallback resourceCallback) {
        try {
            resourceCallback.onResourceReady(this.f113v, this.f109r, this.f116y);
        } catch (Throwable th) {
            throw new CallbackException(th);
        }
    }

    public void e() {
        if (j()) {
            return;
        }
        this.f115x = true;
        this.f114w.a();
        this.f.onEngineJobCancelled(this, this.f103l);
    }

    public void f() {
        EngineResource<?> engineResource;
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                Preconditions.checkArgument(j(), "Not yet complete!");
                int iDecrementAndGet = this.k.decrementAndGet();
                Preconditions.checkArgument(iDecrementAndGet >= 0, "Can't decrement below 0");
                if (iDecrementAndGet == 0) {
                    engineResource = this.f113v;
                    n();
                } else {
                    engineResource = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (engineResource != null) {
            engineResource.d();
        }
    }

    public final GlideExecutor g() {
        if (this.f105n) {
            return this.i;
        }
        return this.f106o ? this.j : this.h;
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    @NonNull
    public StateVerifier getVerifier() {
        return this.b;
    }

    public synchronized void h(int i) {
        EngineResource<?> engineResource;
        Preconditions.checkArgument(j(), "Not yet complete!");
        if (this.k.getAndAdd(i) == 0 && (engineResource = this.f113v) != null) {
            engineResource.a();
        }
    }

    @VisibleForTesting
    public synchronized EngineJob<R> i(Key key, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.f103l = key;
        this.f104m = z2;
        this.f105n = z3;
        this.f106o = z4;
        this.f107p = z5;
        return this;
    }

    public final boolean j() {
        return this.f112u || this.f110s || this.f115x;
    }

    public void k() {
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                if (this.f115x) {
                    n();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (this.f112u) {
                    throw new IllegalStateException("Already failed once");
                }
                this.f112u = true;
                Key key = this.f103l;
                ResourceCallbacksAndExecutors resourceCallbacksAndExecutorsC = this.a.c();
                h(resourceCallbacksAndExecutorsC.size() + 1);
                this.f.onEngineJobComplete(this, key, null);
                for (ResourceCallbackAndExecutor resourceCallbackAndExecutor : resourceCallbacksAndExecutorsC) {
                    resourceCallbackAndExecutor.b.execute(new CallLoadFailed(resourceCallbackAndExecutor.a));
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void l() {
        synchronized (this) {
            try {
                this.b.throwIfRecycled();
                if (this.f115x) {
                    this.f108q.recycle();
                    n();
                    return;
                }
                if (this.a.isEmpty()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (this.f110s) {
                    throw new IllegalStateException("Already have resource");
                }
                this.f113v = this.e.a(this.f108q, this.f104m, this.f103l, this.c);
                this.f110s = true;
                ResourceCallbacksAndExecutors resourceCallbacksAndExecutorsC = this.a.c();
                h(resourceCallbacksAndExecutorsC.size() + 1);
                this.f.onEngineJobComplete(this, this.f103l, this.f113v);
                for (ResourceCallbackAndExecutor resourceCallbackAndExecutor : resourceCallbacksAndExecutorsC) {
                    resourceCallbackAndExecutor.b.execute(new CallResourceReady(resourceCallbackAndExecutor.a));
                }
                f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean m() {
        return this.f107p;
    }

    public synchronized void o(ResourceCallback resourceCallback) {
        try {
            this.b.throwIfRecycled();
            this.a.e(resourceCallback);
            if (this.a.isEmpty()) {
                e();
                if (this.f110s || this.f112u) {
                    if (this.k.get() == 0) {
                        n();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void onLoadFailed(GlideException glideException) {
        synchronized (this) {
            this.f111t = glideException;
        }
        k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void onResourceReady(Resource<R> resource, DataSource dataSource, boolean z2) {
        synchronized (this) {
            this.f108q = resource;
            this.f109r = dataSource;
            this.f116y = z2;
        }
        l();
    }

    public synchronized void p(DecodeJob<R> decodeJob) {
        try {
            this.f114w = decodeJob;
            (decodeJob.z() ? this.g : g()).execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    @VisibleForTesting
    public EngineJob(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools.Pool<EngineJob<?>> pool, EngineResourceFactory engineResourceFactory) {
        this.a = new ResourceCallbacksAndExecutors();
        this.b = StateVerifier.newInstance();
        this.k = new AtomicInteger();
        this.g = glideExecutor;
        this.h = glideExecutor2;
        this.i = glideExecutor3;
        this.j = glideExecutor4;
        this.f = engineJobListener;
        this.c = resourceListener;
        this.d = pool;
        this.e = engineResourceFactory;
    }
}
