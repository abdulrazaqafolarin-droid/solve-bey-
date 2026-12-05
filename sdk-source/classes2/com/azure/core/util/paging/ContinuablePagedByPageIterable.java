package com.azure.core.util.paging;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.paging.ContinuablePage;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Predicate;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
final class ContinuablePagedByPageIterable<C, T, P extends ContinuablePage<C, T>> implements Iterable<P> {
    public final PageRetriever<C, P> a;
    public final PageRetrieverSync<C, P> b;
    public final C c;
    public final Predicate<C> d;
    public final Integer e;

    public ContinuablePagedByPageIterable(PageRetriever<C, P> pageRetriever, C c, Predicate<C> predicate, Integer num) {
        this.a = pageRetriever;
        this.c = c;
        this.d = predicate;
        this.e = num;
        this.b = null;
    }

    @Override // java.lang.Iterable
    public Iterator<P> iterator() {
        return this.a != null ? new ContinuablePagedByPageIterator(this.a, this.c, this.d, this.e) : new ContinuablePagedByPageIterator(this.b, this.c, this.d, this.e);
    }

    public static final class ContinuablePagedByPageIterator<C, T, P extends ContinuablePage<C, T>> extends ContinuablePagedByIteratorBase<C, T, P, P> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ClientLogger f1283h = new ClientLogger((Class<?>) ContinuablePagedByPageIterator.class);

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public volatile Queue<P> f1284g;

        public ContinuablePagedByPageIterator(PageRetriever<C, P> pageRetriever, C c, Predicate<C> predicate, Integer num) {
            super(pageRetriever, new ContinuationState(c, predicate), num, f1283h);
            this.f1284g = new ConcurrentLinkedQueue();
            h();
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public void b(P p) {
            this.f1284g.add(p);
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public boolean d() {
            return this.f1284g.peek() != null;
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        public boolean f() {
            return this.f1284g.peek() == null;
        }

        @Override // com.azure.core.util.paging.ContinuablePagedByIteratorBase
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public P c() {
            return this.f1284g.poll();
        }

        public ContinuablePagedByPageIterator(PageRetrieverSync<C, P> pageRetrieverSync, C c, Predicate<C> predicate, Integer num) {
            super(pageRetrieverSync, new ContinuationState(c, predicate), num, f1283h);
            this.f1284g = new ConcurrentLinkedQueue();
            h();
        }
    }

    public ContinuablePagedByPageIterable(PageRetrieverSync<C, P> pageRetrieverSync, C c, Predicate<C> predicate, Integer num) {
        this.b = pageRetrieverSync;
        this.c = c;
        this.d = predicate;
        this.e = num;
        this.a = null;
    }
}
