package com.azure.core.http.rest;

import com.azure.core.http.rest.PagedResponse;
import com.azure.core.util.CoreUtils;
import com.azure.core.util.paging.ContinuablePagedFluxCore;
import com.azure.core.util.paging.PageRetriever;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import reactor.core.CoreSubscriber;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@Deprecated
public class PagedFluxBase<T, P extends PagedResponse<T>> extends ContinuablePagedFluxCore<String, T, P> {
    public PagedFluxBase(Supplier<Mono<P>> supplier) {
        this(supplier, new Function() { // from class: com.azure.core.http.rest.k
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PagedFluxBase.f2((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Mono f2(String str) {
        return Mono.empty();
    }

    public static /* synthetic */ Flux g2(Supplier supplier, Function function, String str, Integer num) {
        return str == null ? ((Mono) supplier.get()).flux() : ((Mono) function.apply(str)).flux();
    }

    public static /* synthetic */ PageRetriever h2(final Supplier supplier, final Function function) {
        return new PageRetriever() { // from class: com.azure.core.http.rest.m
            @Override // com.azure.core.util.paging.PageRetriever
            public final Flux get(Object obj, Integer num) {
                return PagedFluxBase.g2(supplier, function, (String) obj, num);
            }
        };
    }

    public static /* synthetic */ boolean i2(String str) {
        return !CoreUtils.isNullOrEmpty(str);
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFluxCore
    public void subscribe(CoreSubscriber<? super T> coreSubscriber) {
        super.subscribe(coreSubscriber);
    }

    public PagedFluxBase(final Supplier<Mono<P>> supplier, final Function<String, Mono<P>> function) {
        this(new Supplier() { // from class: com.azure.core.http.rest.l
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedFluxBase.h2(supplier, function);
            }
        }, true);
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFluxCore, com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage() {
        return super.byPage();
    }

    public PagedFluxBase(Supplier<PageRetriever<String, P>> supplier, boolean z) {
        super(supplier, null, new Predicate() { // from class: com.azure.core.http.rest.j
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return PagedFluxBase.i2((String) obj);
            }
        });
    }

    @Override // com.azure.core.util.paging.ContinuablePagedFluxCore, com.azure.core.util.paging.ContinuablePagedFlux
    public Flux<P> byPage(String str) {
        return super.byPage(str);
    }
}
