package com.azure.core.util.paging;

import com.azure.core.util.paging.ContinuablePage;
import java.util.function.Predicate;
import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class ContinuablePagedFlux<C, T, P extends ContinuablePage<C, T>> extends Flux<T> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Predicate<C> f1285g;

    public ContinuablePagedFlux() {
        this(new b());
    }

    public abstract Flux<P> byPage();

    public abstract Flux<P> byPage(int i2);

    public abstract Flux<P> byPage(C c);

    public abstract Flux<P> byPage(C c, int i2);

    public final Predicate<C> getContinuationPredicate() {
        return this.f1285g;
    }

    public ContinuablePagedFlux(Predicate<C> predicate) {
        this.f1285g = predicate == null ? new b() : predicate;
    }
}
