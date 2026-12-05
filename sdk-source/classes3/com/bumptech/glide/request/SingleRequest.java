package com.bumptech.glide.request;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import androidx.annotation.DrawableRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.GlideContext;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.Engine;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.resource.drawable.DrawableDecoderCompat;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import com.bumptech.glide.util.LogTime;
import com.bumptech.glide.util.Util;
import com.bumptech.glide.util.pool.GlideTrace;
import com.bumptech.glide.util.pool.StateVerifier;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public final class SingleRequest<R> implements Request, SizeReadyCallback, ResourceCallback {
    public static final boolean E = Log.isLoggable("GlideRequest", 2);

    @GuardedBy("requestLock")
    public int A;

    @GuardedBy("requestLock")
    public int B;

    @GuardedBy("requestLock")
    public boolean C;

    @Nullable
    public RuntimeException D;
    public int a;

    @Nullable
    public final String b;
    public final StateVerifier c;
    public final Object d;

    @Nullable
    public final RequestListener<R> e;
    public final RequestCoordinator f;
    public final Context g;
    public final GlideContext h;

    @Nullable
    public final Object i;
    public final Class<R> j;
    public final BaseRequestOptions<?> k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Priority f142n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Target<R> f143o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public final List<RequestListener<R>> f144p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final TransitionFactory<? super R> f145q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Executor f146r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @GuardedBy("requestLock")
    public Resource<R> f147s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @GuardedBy("requestLock")
    public Engine.LoadStatus f148t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @GuardedBy("requestLock")
    public long f149u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public volatile Engine f150v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @GuardedBy("requestLock")
    public Status f151w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f152x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f153y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    @GuardedBy("requestLock")
    public Drawable f154z;

    public enum Status {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    public SingleRequest(Context context, GlideContext glideContext, @NonNull Object obj, @Nullable Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, @Nullable RequestListener<R> requestListener, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        this.b = E ? String.valueOf(super.hashCode()) : null;
        this.c = StateVerifier.newInstance();
        this.d = obj;
        this.g = context;
        this.h = glideContext;
        this.i = obj2;
        this.j = cls;
        this.k = baseRequestOptions;
        this.f140l = i;
        this.f141m = i2;
        this.f142n = priority;
        this.f143o = target;
        this.e = requestListener;
        this.f144p = list;
        this.f = requestCoordinator;
        this.f150v = engine;
        this.f145q = transitionFactory;
        this.f146r = executor;
        this.f151w = Status.PENDING;
        if (this.D == null && glideContext.getExperiments().isEnabled(GlideBuilder.LogRequestOrigins.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    public static int m(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    public static <R> SingleRequest<R> obtain(Context context, GlideContext glideContext, Object obj, Object obj2, Class<R> cls, BaseRequestOptions<?> baseRequestOptions, int i, int i2, Priority priority, Target<R> target, RequestListener<R> requestListener, @Nullable List<RequestListener<R>> list, RequestCoordinator requestCoordinator, Engine engine, TransitionFactory<? super R> transitionFactory, Executor executor) {
        return new SingleRequest<>(context, glideContext, obj, obj2, cls, baseRequestOptions, i, i2, priority, target, requestListener, list, requestCoordinator, engine, transitionFactory, executor);
    }

    @GuardedBy("requestLock")
    public final void a() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    @GuardedBy("requestLock")
    public final boolean b() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.canNotifyCleared(this);
    }

    @Override // com.bumptech.glide.request.Request
    public void begin() {
        synchronized (this.d) {
            try {
                a();
                this.c.throwIfRecycled();
                this.f149u = LogTime.getLogTime();
                Object obj = this.i;
                if (obj == null) {
                    if (Util.isValidDimensions(this.f140l, this.f141m)) {
                        this.A = this.f140l;
                        this.B = this.f141m;
                    }
                    p(new GlideException("Received null model"), h() == null ? 5 : 3);
                    return;
                }
                Status status = this.f151w;
                Status status2 = Status.RUNNING;
                if (status == status2) {
                    throw new IllegalArgumentException("Cannot restart a running request");
                }
                if (status == Status.COMPLETE) {
                    onResourceReady(this.f147s, DataSource.MEMORY_CACHE, false);
                    return;
                }
                f(obj);
                this.a = GlideTrace.beginSectionAsync("GlideRequest");
                Status status3 = Status.WAITING_FOR_SIZE;
                this.f151w = status3;
                if (Util.isValidDimensions(this.f140l, this.f141m)) {
                    onSizeReady(this.f140l, this.f141m);
                } else {
                    this.f143o.getSize(this);
                }
                Status status4 = this.f151w;
                if ((status4 == status2 || status4 == status3) && c()) {
                    this.f143o.onLoadStarted(i());
                }
                if (E) {
                    l("finished run method in " + LogTime.getElapsedMillis(this.f149u));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("requestLock")
    public final boolean c() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.canNotifyStatusChanged(this);
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.d) {
            try {
                a();
                this.c.throwIfRecycled();
                Status status = this.f151w;
                Status status2 = Status.CLEARED;
                if (status == status2) {
                    return;
                }
                e();
                Resource<R> resource = this.f147s;
                if (resource != null) {
                    this.f147s = null;
                } else {
                    resource = null;
                }
                if (b()) {
                    this.f143o.onLoadCleared(i());
                }
                GlideTrace.endSectionAsync("GlideRequest", this.a);
                this.f151w = status2;
                if (resource != null) {
                    this.f150v.release(resource);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("requestLock")
    public final boolean d() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || requestCoordinator.canSetImage(this);
    }

    @GuardedBy("requestLock")
    public final void e() {
        a();
        this.c.throwIfRecycled();
        this.f143o.removeCallback(this);
        Engine.LoadStatus loadStatus = this.f148t;
        if (loadStatus != null) {
            loadStatus.cancel();
            this.f148t = null;
        }
    }

    public final void f(Object obj) {
        List<RequestListener<R>> list = this.f144p;
        if (list == null) {
            return;
        }
        for (RequestListener<R> requestListener : list) {
            if (requestListener instanceof ExperimentalRequestListener) {
                ((ExperimentalRequestListener) requestListener).onRequestStarted(obj);
            }
        }
    }

    @GuardedBy("requestLock")
    public final Drawable g() {
        if (this.f152x == null) {
            Drawable errorPlaceholder = this.k.getErrorPlaceholder();
            this.f152x = errorPlaceholder;
            if (errorPlaceholder == null && this.k.getErrorId() > 0) {
                this.f152x = k(this.k.getErrorId());
            }
        }
        return this.f152x;
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public Object getLock() {
        this.c.throwIfRecycled();
        return this.d;
    }

    @GuardedBy("requestLock")
    public final Drawable h() {
        if (this.f154z == null) {
            Drawable fallbackDrawable = this.k.getFallbackDrawable();
            this.f154z = fallbackDrawable;
            if (fallbackDrawable == null && this.k.getFallbackId() > 0) {
                this.f154z = k(this.k.getFallbackId());
            }
        }
        return this.f154z;
    }

    @GuardedBy("requestLock")
    public final Drawable i() {
        if (this.f153y == null) {
            Drawable placeholderDrawable = this.k.getPlaceholderDrawable();
            this.f153y = placeholderDrawable;
            if (placeholderDrawable == null && this.k.getPlaceholderId() > 0) {
                this.f153y = k(this.k.getPlaceholderId());
            }
        }
        return this.f153y;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isAnyResourceSet() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.f151w == Status.COMPLETE;
        }
        return z2;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isCleared() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.f151w == Status.CLEARED;
        }
        return z2;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isComplete() {
        boolean z2;
        synchronized (this.d) {
            z2 = this.f151w == Status.COMPLETE;
        }
        return z2;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isEquivalentTo(Request request) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        BaseRequestOptions<?> baseRequestOptions;
        Priority priority;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        BaseRequestOptions<?> baseRequestOptions2;
        Priority priority2;
        int size2;
        if (!(request instanceof SingleRequest)) {
            return false;
        }
        synchronized (this.d) {
            try {
                i = this.f140l;
                i2 = this.f141m;
                obj = this.i;
                cls = this.j;
                baseRequestOptions = this.k;
                priority = this.f142n;
                List<RequestListener<R>> list = this.f144p;
                size = list != null ? list.size() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        SingleRequest singleRequest = (SingleRequest) request;
        synchronized (singleRequest.d) {
            try {
                i3 = singleRequest.f140l;
                i4 = singleRequest.f141m;
                obj2 = singleRequest.i;
                cls2 = singleRequest.j;
                baseRequestOptions2 = singleRequest.k;
                priority2 = singleRequest.f142n;
                List<RequestListener<R>> list2 = singleRequest.f144p;
                size2 = list2 != null ? list2.size() : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i == i3 && i2 == i4 && Util.bothModelsNullEquivalentOrEquals(obj, obj2) && cls.equals(cls2) && Util.bothBaseRequestOptionsNullEquivalentOrEquals(baseRequestOptions, baseRequestOptions2) && priority == priority2 && size == size2;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z2;
        synchronized (this.d) {
            try {
                Status status = this.f151w;
                z2 = status == Status.RUNNING || status == Status.WAITING_FOR_SIZE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @GuardedBy("requestLock")
    public final boolean j() {
        RequestCoordinator requestCoordinator = this.f;
        return requestCoordinator == null || !requestCoordinator.getRoot().isAnyResourceSet();
    }

    @GuardedBy("requestLock")
    public final Drawable k(@DrawableRes int i) {
        return DrawableDecoderCompat.getDrawable(this.g, i, this.k.getTheme() != null ? this.k.getTheme() : this.g.getTheme());
    }

    public final void l(String str) {
        Log.v("GlideRequest", str + " this: " + this.b);
    }

    @GuardedBy("requestLock")
    public final void n() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.onRequestFailed(this);
        }
    }

    @GuardedBy("requestLock")
    public final void o() {
        RequestCoordinator requestCoordinator = this.f;
        if (requestCoordinator != null) {
            requestCoordinator.onRequestSuccess(this);
        }
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public void onLoadFailed(GlideException glideException) {
        p(glideException, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.ResourceCallback
    public void onResourceReady(Resource<?> resource, DataSource dataSource, boolean z2) {
        this.c.throwIfRecycled();
        Resource<?> resource2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.f148t = null;
                    if (resource == null) {
                        onLoadFailed(new GlideException("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = resource.get();
                    try {
                        if (obj != null && this.j.isAssignableFrom(obj.getClass())) {
                            if (d()) {
                                q(resource, obj, dataSource, z2);
                                return;
                            }
                            this.f147s = null;
                            this.f151w = Status.COMPLETE;
                            GlideTrace.endSectionAsync("GlideRequest", this.a);
                            this.f150v.release(resource);
                            return;
                        }
                        this.f147s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(resource);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        onLoadFailed(new GlideException(sb.toString()));
                        this.f150v.release(resource);
                    } catch (Throwable th) {
                        resource2 = resource;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (resource2 != null) {
                this.f150v.release(resource2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public void onSizeReady(int i, int i2) throws Throwable {
        Object obj;
        this.c.throwIfRecycled();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z2 = E;
                    if (z2) {
                        l("Got onSizeReady in " + LogTime.getElapsedMillis(this.f149u));
                    }
                    if (this.f151w == Status.WAITING_FOR_SIZE) {
                        Status status = Status.RUNNING;
                        this.f151w = status;
                        float sizeMultiplier = this.k.getSizeMultiplier();
                        this.A = m(i, sizeMultiplier);
                        this.B = m(i2, sizeMultiplier);
                        if (z2) {
                            l("finished setup for calling load in " + LogTime.getElapsedMillis(this.f149u));
                        }
                        obj = obj2;
                        try {
                            this.f148t = this.f150v.load(this.h, this.i, this.k.getSignature(), this.A, this.B, this.k.getResourceClass(), this.j, this.f142n, this.k.getDiskCacheStrategy(), this.k.getTransformations(), this.k.isTransformationRequired(), this.k.a(), this.k.getOptions(), this.k.isMemoryCacheable(), this.k.getUseUnlimitedSourceGeneratorsPool(), this.k.getUseAnimationPool(), this.k.getOnlyRetrieveFromCache(), this, this.f146r);
                            if (this.f151w != status) {
                                this.f148t = null;
                            }
                            if (z2) {
                                l("finished onSizeReady in " + LogTime.getElapsedMillis(this.f149u));
                            }
                        } catch (Throwable th) {
                            th = th;
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }

    public final void p(GlideException glideException, int i) {
        boolean zOnLoadFailed;
        this.c.throwIfRecycled();
        synchronized (this.d) {
            try {
                glideException.setOrigin(this.D);
                int logLevel = this.h.getLogLevel();
                if (logLevel <= i) {
                    Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", glideException);
                    if (logLevel <= 4) {
                        glideException.logRootCauses("Glide");
                    }
                }
                this.f148t = null;
                this.f151w = Status.FAILED;
                n();
                boolean z2 = true;
                this.C = true;
                try {
                    List<RequestListener<R>> list = this.f144p;
                    if (list != null) {
                        Iterator<RequestListener<R>> it = list.iterator();
                        zOnLoadFailed = false;
                        while (it.hasNext()) {
                            zOnLoadFailed |= it.next().onLoadFailed(glideException, this.i, this.f143o, j());
                        }
                    } else {
                        zOnLoadFailed = false;
                    }
                    RequestListener<R> requestListener = this.e;
                    if (requestListener == null || !requestListener.onLoadFailed(glideException, this.i, this.f143o, j())) {
                        z2 = false;
                    }
                    if (!(zOnLoadFailed | z2)) {
                        r();
                    }
                    this.C = false;
                    GlideTrace.endSectionAsync("GlideRequest", this.a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void pause() {
        synchronized (this.d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @GuardedBy("requestLock")
    public final void q(Resource<R> resource, R r2, DataSource dataSource, boolean z2) {
        boolean zOnResourceReady;
        boolean zJ = j();
        this.f151w = Status.COMPLETE;
        this.f147s = resource;
        if (this.h.getLogLevel() <= 3) {
            Log.d("Glide", "Finished loading " + r2.getClass().getSimpleName() + " from " + dataSource + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + LogTime.getElapsedMillis(this.f149u) + " ms");
        }
        o();
        boolean z3 = true;
        this.C = true;
        try {
            List<RequestListener<R>> list = this.f144p;
            if (list != null) {
                zOnResourceReady = false;
                for (RequestListener<R> requestListener : list) {
                    boolean zOnResourceReady2 = zOnResourceReady | requestListener.onResourceReady(r2, this.i, this.f143o, dataSource, zJ);
                    zOnResourceReady = requestListener instanceof ExperimentalRequestListener ? ((ExperimentalRequestListener) requestListener).onResourceReady(r2, this.i, this.f143o, dataSource, zJ, z2) | zOnResourceReady2 : zOnResourceReady2;
                }
            } else {
                zOnResourceReady = false;
            }
            RequestListener<R> requestListener2 = this.e;
            if (requestListener2 == null || !requestListener2.onResourceReady(r2, this.i, this.f143o, dataSource, zJ)) {
                z3 = false;
            }
            if (!(zOnResourceReady | z3)) {
                this.f143o.onResourceReady(r2, this.f145q.build(dataSource, zJ));
            }
            this.C = false;
            GlideTrace.endSectionAsync("GlideRequest", this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    @GuardedBy("requestLock")
    public final void r() {
        if (c()) {
            Drawable drawableH = this.i == null ? h() : null;
            if (drawableH == null) {
                drawableH = g();
            }
            if (drawableH == null) {
                drawableH = i();
            }
            this.f143o.onLoadFailed(drawableH);
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }
}
