package com.azure.core.util.paging;

import com.azure.core.util.logging.ClientLogger;
import com.azure.core.util.paging.ContinuablePage;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import org.reactivestreams.Publisher;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class ContinuablePagedFluxCore<C, T, P extends ContinuablePage<C, T>> extends ContinuablePagedFlux<C, T, P> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ClientLogger f1286j = new ClientLogger((Class<?>) ContinuablePagedFluxCore.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Supplier<PageRetriever<C, P>> f1287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Integer f1288i;

    public ContinuablePagedFluxCore(Supplier<PageRetriever<C, P>> supplier) {
        this(supplier, null, null);
    }

    public static /* synthetic */ Publisher Y1(ContinuablePage continuablePage) {
        return continuablePage.getElements() == null ? Flux.empty() : Flux.fromIterable(continuablePage.getElements());
    }

    public final Flux<P> T1(final Supplier<PageRetriever<C, P>> supplier, final C c, final Integer num) {
        return Flux.defer(new Supplier() { // from class: com.azure.core.util.paging.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.U1(supplier, c, num);
            }
        });
    }

    public final /* synthetic */ Publisher U1(Supplier supplier, Object obj, Integer num) {
        return a2(new ContinuationState<>(obj, getContinuationPredicate()), (PageRetriever) supplier.get(), num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Publisher X1(final ContinuationState continuationState, final PageRetriever pageRetriever, final Integer num, ContinuablePage continuablePage) {
        continuationState.c(continuablePage.getContinuationToken());
        return Flux.defer(new Supplier() { // from class: com.azure.core.util.paging.g
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.W1(continuationState, pageRetriever, num);
            }
        });
    }

    /* JADX INFO: renamed from: Z1, reason: merged with bridge method [inline-methods] */
    public final Flux<P> W1(final ContinuationState<C> continuationState, PageRetriever<C, P> pageRetriever, Integer num) {
        return continuationState.b() ? Flux.empty() : pageRetriever.get(continuationState.a(), num).switchIfEmpty(Mono.fromRunnable(new Runnable() { // from class: com.azure.core.util.paging.f
            @Override // java.lang.Runnable
            public final void run() {
                continuationState.c(null);
            }
        }));
    }

    public final Flux<P> a2(final ContinuationState<C> continuationState, final PageRetriever<C, P> pageRetriever, final Integer num) {
        return W1(continuationState, pageRetriever, num).expand(new Function() { // from class: com.azure.core.util.paging.e
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.X1(continuationState, pageRetriever, num, (ContinuablePage) obj);
            }
        }, 4);
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage() {
        return T1(this.f1287h, null, this.f1288i);
    }

    public Integer getPageSize() {
        return this.f1288i;
    }

    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        T1(this.f1287h, null, this.f1288i).flatMap(new Function() { // from class: com.azure.core.util.paging.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ContinuablePagedFluxCore.Y1((ContinuablePage) obj);
            }
        }).subscribe(coreSubscriber);
    }

    public ContinuablePagedFluxCore(Supplier<PageRetriever<C, P>> supplier, int i2) {
        this(supplier, Integer.valueOf(i2), null);
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage(C c) {
        return c == null ? Flux.empty() : T1(this.f1287h, c, this.f1288i);
    }

    public ContinuablePagedFluxCore(Supplier<PageRetriever<C, P>> supplier, Integer num, Predicate<C> predicate) {
        super(predicate);
        Objects.requireNonNull(supplier, "'pageRetrieverProvider' function cannot be null.");
        this.f1287h = supplier;
        if (num != null && num.intValue() <= 0) {
            throw f1286j.logExceptionAsError(new IllegalArgumentException("'pageSize' must be greater than 0 required but provided: " + num));
        }
        this.f1288i = num;
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage(int i2) {
        if (i2 <= 0) {
            return Flux.error(new IllegalArgumentException("preferredPageSize > 0 required but provided: " + i2));
        }
        return T1(this.f1287h, null, Integer.valueOf(i2));
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage(C c, int i2) {
        if (i2 > 0) {
            if (c == null) {
                return Flux.empty();
            }
            return T1(this.f1287h, c, Integer.valueOf(i2));
        }
        return Flux.error(new IllegalArgumentException("preferredPageSize > 0 required but provided: " + i2));
    }
}
