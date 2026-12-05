package com.azure.core.util.paging;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.paging.ContinuablePage;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
abstract class ContinuablePagedByIteratorBase<C, T, P extends ContinuablePage<C, T>, E> implements Iterator<E> {
    public final PageRetriever<C, P> a;
    public final PageRetrieverSync<C, P> b;
    public final ContinuationState<C> c;
    public final Integer d;
    public final ClientLogger e;
    public volatile boolean f;

    public ContinuablePagedByIteratorBase(PageRetriever<C, P> pageRetriever, ContinuationState<C> continuationState, Integer num, ClientLogger clientLogger) {
        this.c = continuationState;
        this.a = pageRetriever;
        this.d = num;
        this.e = clientLogger;
        this.b = null;
    }

    public abstract void b(P p);

    public abstract E c();

    public abstract boolean d();

    public final /* synthetic */ ContinuablePage e(AtomicBoolean atomicBoolean, ContinuablePage continuablePage) {
        g(atomicBoolean, continuablePage);
        return continuablePage;
    }

    public abstract boolean f();

    public final void g(AtomicBoolean atomicBoolean, P p) {
        atomicBoolean.set(true);
        b(p);
        this.c.c((C) p.getContinuationToken());
        this.f = this.c.b();
    }

    public synchronized void h() {
        ContinuablePage continuablePage;
        boolean z = false;
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        if (this.a != null) {
            if (!d() && !this.f) {
                this.a.get(this.c.a(), this.d).map(new Function() { // from class: com.azure.core.util.paging.a
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return this.a.e(atomicBoolean, (ContinuablePage) obj);
                    }
                }).blockLast();
            }
            return;
        } else {
            PageRetrieverSync<C, P> pageRetrieverSync = this.b;
            if (pageRetrieverSync != null && (continuablePage = (ContinuablePage) pageRetrieverSync.getPage(this.c.a(), this.d)) != null) {
                g(atomicBoolean, continuablePage);
            }
        }
        if (this.f || (!atomicBoolean.get() && !d())) {
            z = true;
        }
        this.f = z;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        while (!this.f && f()) {
            h();
        }
        return d();
    }

    @Override // java.util.Iterator
    public E next() {
        if (hasNext()) {
            return c();
        }
        throw this.e.logExceptionAsError(new NoSuchElementException("Iterator contains no more elements."));
    }

    public ContinuablePagedByIteratorBase(PageRetrieverSync<C, P> pageRetrieverSync, ContinuationState<C> continuationState, Integer num, ClientLogger clientLogger) {
        this.c = continuationState;
        this.b = pageRetrieverSync;
        this.d = num;
        this.e = clientLogger;
        this.a = null;
    }
}
