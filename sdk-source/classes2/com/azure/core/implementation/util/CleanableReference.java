package com.azure.core.implementation.util;

import java.lang.ref.PhantomReference;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class CleanableReference<T> extends PhantomReference<T> {
    public final Runnable a;
    public final CleanableReference<?> b;
    public CleanableReference<?> c;
    public CleanableReference<?> d;

    /* JADX WARN: Multi-variable type inference failed */
    public CleanableReference() {
        super(null, null);
        this.c = this;
        this.d = this;
        this.a = null;
        this.b = this;
    }

    public void a() {
        if (d()) {
            super.clear();
            this.a.run();
        }
    }

    public boolean b() {
        boolean z;
        synchronized (this.b) {
            CleanableReference<?> cleanableReference = this.b;
            z = cleanableReference != cleanableReference.d;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c() {
        synchronized (this.b) {
            CleanableReference<?> cleanableReference = this.b;
            this.c = cleanableReference;
            CleanableReference<?> cleanableReference2 = cleanableReference.d;
            this.d = cleanableReference2;
            cleanableReference2.c = this;
            cleanableReference.d = this;
        }
    }

    @Override // java.lang.ref.Reference
    public void clear() {
        if (d()) {
            super.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d() {
        synchronized (this.b) {
            try {
                CleanableReference<?> cleanableReference = this.d;
                if (cleanableReference == this) {
                    return false;
                }
                cleanableReference.c = this.c;
                this.c.d = cleanableReference;
                this.c = this;
                this.d = this;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CleanableReference(T t, Runnable runnable, ReferenceManagerImpl referenceManagerImpl) {
        super(t, referenceManagerImpl.i());
        this.c = this;
        this.d = this;
        this.a = runnable;
        this.b = referenceManagerImpl.h();
        c();
    }
}
