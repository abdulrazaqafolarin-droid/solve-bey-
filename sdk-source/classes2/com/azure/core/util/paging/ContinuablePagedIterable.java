package com.azure.core.util.paging;

import com.azure.core.util.IterableStream;
import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.paging.ContinuablePage;
import java.util.Iterator;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class ContinuablePagedIterable<C, T, P extends ContinuablePage<C, T>> extends IterableStream<T> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ClientLogger f1289i = new ClientLogger((Class<?>) ContinuablePagedIterable.class);
    public final ContinuablePagedFlux<C, T, P> d;
    public final int e;
    public final Supplier<PageRetrieverSync<C, P>> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Integer f1290g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Predicate<C> f1291h;

    public ContinuablePagedIterable(ContinuablePagedFlux<C, T, P> continuablePagedFlux) {
        this(continuablePagedFlux, 1);
    }

    public final Iterable<T> i() {
        ContinuablePagedFlux<C, T, P> continuablePagedFlux = this.d;
        if (continuablePagedFlux == null) {
            return new ContinuablePagedByItemIterable(this.f.get(), (Object) null, this.f1291h, (Integer) null);
        }
        if (!(continuablePagedFlux instanceof ContinuablePagedFluxCore)) {
            return continuablePagedFlux.toIterable(this.e);
        }
        ContinuablePagedFluxCore continuablePagedFluxCore = (ContinuablePagedFluxCore) continuablePagedFlux;
        return new ContinuablePagedByItemIterable(continuablePagedFluxCore.f1287h.get(), (Object) null, continuablePagedFluxCore.getContinuationPredicate(), (Integer) null);
    }

    public Iterable<P> iterableByPage() {
        return j(null, null, new Supplier() { // from class: com.azure.core.util.paging.h
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.k();
            }
        });
    }

    @Override // com.azure.core.util.IterableStream, java.lang.Iterable
    public Iterator<T> iterator() {
        return i().iterator();
    }

    public final Iterable<P> j(C c, Integer num, Supplier<Iterable<P>> supplier) {
        ContinuablePagedFlux<C, T, P> continuablePagedFlux = this.d;
        if (continuablePagedFlux == null) {
            return new ContinuablePagedByPageIterable(this.f.get(), c, this.f1291h, num);
        }
        if (!(continuablePagedFlux instanceof ContinuablePagedFluxCore)) {
            return supplier.get();
        }
        ContinuablePagedFluxCore continuablePagedFluxCore = (ContinuablePagedFluxCore) continuablePagedFlux;
        return new ContinuablePagedByPageIterable(continuablePagedFluxCore.f1287h.get(), c, continuablePagedFluxCore.getContinuationPredicate(), num);
    }

    public final /* synthetic */ Iterable k() {
        return this.d.byPage().toIterable(this.e);
    }

    public final /* synthetic */ Iterable m(Object obj) {
        return this.d.byPage(obj).toIterable(this.e);
    }

    public final /* synthetic */ Iterable p(int i2) {
        return this.d.byPage(i2).toIterable(this.e);
    }

    public final /* synthetic */ Iterable q(Object obj, int i2) {
        return this.d.byPage(obj, i2).toIterable(this.e);
    }

    public final /* synthetic */ Stream r() {
        return this.d.byPage().toStream(this.e);
    }

    @Override // com.azure.core.util.IterableStream
    public Stream<T> stream() {
        return StreamSupport.stream(i().spliterator(), false);
    }

    public Stream<P> streamByPage() {
        return y(null, null, new Supplier() { // from class: com.azure.core.util.paging.n
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.r();
            }
        });
    }

    public final /* synthetic */ Stream u(Object obj) {
        return this.d.byPage(obj).toStream(this.e);
    }

    public final /* synthetic */ Stream w(int i2) {
        return this.d.byPage(i2).toStream(this.e);
    }

    public final /* synthetic */ Stream x(Object obj, int i2) {
        return this.d.byPage(obj, i2).toStream(this.e);
    }

    public final Stream<P> y(C c, Integer num, Supplier<Stream<P>> supplier) {
        ContinuablePagedFlux<C, T, P> continuablePagedFlux = this.d;
        if (continuablePagedFlux == null) {
            return StreamSupport.stream(j(c, num, null).spliterator(), false);
        }
        return continuablePagedFlux instanceof ContinuablePagedFluxCore ? StreamSupport.stream(j(c, num, null).spliterator(), false) : supplier.get();
    }

    public ContinuablePagedIterable(ContinuablePagedFlux<C, T, P> continuablePagedFlux, int i2) {
        super(continuablePagedFlux);
        this.d = continuablePagedFlux;
        this.e = i2;
        this.f1290g = null;
        this.f1291h = null;
        this.f = null;
    }

    public Iterable<P> iterableByPage(final C c) {
        return j(c, null, new Supplier() { // from class: com.azure.core.util.paging.m
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.m(c);
            }
        });
    }

    public Stream<P> streamByPage(final C c) {
        return y(c, null, new Supplier() { // from class: com.azure.core.util.paging.j
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.u(c);
            }
        });
    }

    public Iterable<P> iterableByPage(final int i2) {
        return j(null, Integer.valueOf(i2), new Supplier() { // from class: com.azure.core.util.paging.o
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.p(i2);
            }
        });
    }

    public Stream<P> streamByPage(final int i2) {
        return y(null, Integer.valueOf(i2), new Supplier() { // from class: com.azure.core.util.paging.k
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.w(i2);
            }
        });
    }

    public Iterable<P> iterableByPage(final C c, final int i2) {
        return j(c, Integer.valueOf(i2), new Supplier() { // from class: com.azure.core.util.paging.i
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.q(c, i2);
            }
        });
    }

    public Stream<P> streamByPage(final C c, final int i2) {
        return y(c, Integer.valueOf(i2), new Supplier() { // from class: com.azure.core.util.paging.l
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.x(c, i2);
            }
        });
    }

    public ContinuablePagedIterable(Supplier<PageRetrieverSync<C, P>> supplier, Integer num, Predicate<C> predicate) {
        super(new ContinuablePagedByItemIterable(supplier.get(), (Object) null, predicate, num));
        this.f = supplier;
        if (num != null && num.intValue() <= 0) {
            throw f1289i.logExceptionAsError(new IllegalArgumentException("'pageSize' must be greater than 0 required but provided: " + num));
        }
        this.f1291h = predicate == null ? new b() : predicate;
        this.f1290g = num;
        this.e = 1;
        this.d = null;
    }
}
