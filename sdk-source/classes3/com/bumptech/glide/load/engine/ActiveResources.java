package com.bumptech.glide.load.engine;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
final class ActiveResources {
    public final boolean a;
    public final Executor b;

    @VisibleForTesting
    public final Map<Key, ResourceWeakReference> c;
    public final ReferenceQueue<EngineResource<?>> d;
    public EngineResource.ResourceListener e;
    public volatile boolean f;

    @Nullable
    public volatile DequeuedResourceCallback g;

    @VisibleForTesting
    public interface DequeuedResourceCallback {
        void a();
    }

    @VisibleForTesting
    public static final class ResourceWeakReference extends WeakReference<EngineResource<?>> {
        public final Key a;
        public final boolean b;

        @Nullable
        public Resource<?> c;

        public ResourceWeakReference(@NonNull Key key, @NonNull EngineResource<?> engineResource, @NonNull ReferenceQueue<? super EngineResource<?>> referenceQueue, boolean z2) {
            super(engineResource, referenceQueue);
            this.a = (Key) Preconditions.checkNotNull(key);
            this.c = (engineResource.c() && z2) ? (Resource) Preconditions.checkNotNull(engineResource.b()) : null;
            this.b = engineResource.c();
        }

        public void a() {
            this.c = null;
            clear();
        }
    }

    public ActiveResources(boolean z2) {
        this(z2, Executors.newSingleThreadExecutor(new ThreadFactory() { // from class: com.bumptech.glide.load.engine.ActiveResources.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(@NonNull final Runnable runnable) {
                return new Thread(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Process.setThreadPriority(10);
                        runnable.run();
                    }
                }, "glide-active-resources");
            }
        }));
    }

    public synchronized void a(Key key, EngineResource<?> engineResource) {
        ResourceWeakReference resourceWeakReferencePut = this.c.put(key, new ResourceWeakReference(key, engineResource, this.d, this.a));
        if (resourceWeakReferencePut != null) {
            resourceWeakReferencePut.a();
        }
    }

    public void b() {
        while (!this.f) {
            try {
                c((ResourceWeakReference) this.d.remove());
                DequeuedResourceCallback dequeuedResourceCallback = this.g;
                if (dequeuedResourceCallback != null) {
                    dequeuedResourceCallback.a();
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public void c(@NonNull ResourceWeakReference resourceWeakReference) {
        Resource<?> resource;
        synchronized (this) {
            this.c.remove(resourceWeakReference.a);
            if (resourceWeakReference.b && (resource = resourceWeakReference.c) != null) {
                this.e.onResourceReleased(resourceWeakReference.a, new EngineResource<>(resource, true, false, resourceWeakReference.a, this.e));
            }
        }
    }

    public synchronized void d(Key key) {
        ResourceWeakReference resourceWeakReferenceRemove = this.c.remove(key);
        if (resourceWeakReferenceRemove != null) {
            resourceWeakReferenceRemove.a();
        }
    }

    @Nullable
    public synchronized EngineResource<?> e(Key key) {
        ResourceWeakReference resourceWeakReference = this.c.get(key);
        if (resourceWeakReference == null) {
            return null;
        }
        EngineResource<?> engineResource = resourceWeakReference.get();
        if (engineResource == null) {
            c(resourceWeakReference);
        }
        return engineResource;
    }

    public void f(EngineResource.ResourceListener resourceListener) {
        synchronized (resourceListener) {
            synchronized (this) {
                this.e = resourceListener;
            }
        }
    }

    @VisibleForTesting
    public void g() {
        this.f = true;
        Executor executor = this.b;
        if (executor instanceof ExecutorService) {
            com.bumptech.glide.util.Executors.shutdownAndAwaitTermination((ExecutorService) executor);
        }
    }

    @VisibleForTesting
    public ActiveResources(boolean z2, Executor executor) {
        this.c = new HashMap();
        this.d = new ReferenceQueue<>();
        this.a = z2;
        this.b = executor;
        executor.execute(new Runnable() { // from class: com.bumptech.glide.load.engine.ActiveResources.2
            @Override // java.lang.Runnable
            public void run() {
                ActiveResources.this.b();
            }
        });
    }
}
