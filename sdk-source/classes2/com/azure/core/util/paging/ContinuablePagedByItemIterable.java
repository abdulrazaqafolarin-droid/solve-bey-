package com.azure.core.util.paging;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.paging.ContinuablePage;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ContinuablePagedByItemIterable<C, T, P extends ContinuablePage<C, T>> implements Iterable<T> {
    public final PageRetriever<C, P> a;
    public final PageRetrieverSync<C, P> b;
    public final C c;
    public final Predicate<C> d;
    public final Integer e;

    public ContinuablePagedByItemIterable(PageRetriever<C, P> pageRetriever, C c, Predicate<C> predicate, Integer num) {
        this.a = pageRetriever;
        this.c = c;
        this.d = predicate;
        this.e = num;
        this.b = null;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        return this.a != null ? new ContinuablePagedByItemIterator(this.a, this.c, this.d, this.e) : new ContinuablePagedByItemIterator(this.b, this.c, this.d, this.e);
    }

    public static final class ContinuablePagedByItemIterator<C, T, P extends ContinuablePage<C, T>> extends ContinuablePagedByIteratorBase<C, T, P, T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final ClientLogger f1280i = new ClientLogger((Class<?>) ContinuablePagedByItemIterator.class);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile Queue<Iterator<T>> f1281g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public volatile Iterator<T> f1282h;

        public ContinuablePagedByItemIterator(PageRetriever<C, P> pageRetriever, C c, Predicate<C> predicate, Integer num) {
            super(pageRetriever, new ContinuationState(c, predicate), num, f1280i);
            this.f1281g = new ConcurrentLinkedQueue();
            h();
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public void b(P p) {
            Iterator<T> it = p.getElements().iterator();
            if (it.hasNext()) {
                this.f1281g.add(it);
            }
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public T c() {
            if ((this.f1282h == null || !this.f1282h.hasNext()) && this.f1281g.peek() != null) {
                this.f1282h = this.f1281g.poll();
            }
            return this.f1282h.next();
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public boolean d() {
            return (this.f1282h != null && this.f1282h.hasNext()) || this.f1281g.peek() != null;
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public boolean f() {
            return (this.f1282h == null || !this.f1282h.hasNext()) && this.f1281g.peek() == null;
        }

        public ContinuablePagedByItemIterator(PageRetrieverSync<C, P> pageRetrieverSync, C c, Predicate<C> predicate, Integer num) {
            super(pageRetrieverSync, new ContinuationState(c, predicate), num, f1280i);
            this.f1281g = new ConcurrentLinkedQueue();
            h();
        }
    }

    public ContinuablePagedByItemIterable(PageRetrieverSync<C, P> pageRetrieverSync, C c, Predicate<C> predicate, Integer num) {
        this.b = pageRetrieverSync;
        this.c = c;
        this.d = predicate;
        this.e = num;
        this.a = null;
    }
}
