package com.azure.core.http.rest;

import com.azure.core.util.paging.PageRetriever;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PagedFlux<T> extends PagedFluxBase<T, PagedResponse<T>> {
    public PagedFlux(Supplier<Mono<PagedResponse<T>>> supplier) {
        this(supplier, new Function() { // from class: com.azure.core.http.rest.c
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PagedFlux.f2((String) obj);
            }
        });
    }

    public static <T> PagedFlux<T> create(Supplier<PageRetriever<String, PagedResponse<T>>> supplier) {
        return new PagedFlux<>((Supplier) supplier, true);
    }

    public static /* synthetic */ Mono f2(String str) {
        return Mono.empty();
    }

    public static /* synthetic */ PagedResponse u2(Function function, PagedResponse pagedResponse) {
        return new PagedResponseBase(pagedResponse.getRequest(), pagedResponse.getStatusCode(), pagedResponse.getHeaders(), (List) pagedResponse.getValue().stream().map(function).collect(Collectors.toList()), pagedResponse.getContinuationToken(), null);
    }

    public static /* synthetic */ Mono v2(String str, Integer num) {
        return Mono.empty();
    }

    public static /* synthetic */ Flux w2(Supplier supplier, Function function, String str, Integer num) {
        return str == null ? ((Mono) supplier.get()).flux() : ((Mono) function.apply(str)).flux();
    }

    public static /* synthetic */ PageRetriever x2(final Supplier supplier, final Function function) {
        return new PageRetriever() { // from class: com.azure.core.http.rest.h
            @Override // com.azure.core.util.paging.PageRetriever
            public final Flux get(Object obj, Integer num) {
                return PagedFlux.w2(supplier, function, (String) obj, num);
            }
        };
    }

    public static /* synthetic */ Flux y2(Function function, BiFunction biFunction, String str, Integer num) {
        return str == null ? ((Mono) function.apply(num)).flux() : ((Mono) biFunction.apply(str, num)).flux();
    }

    public static /* synthetic */ PageRetriever z2(final Function function, final BiFunction biFunction) {
        return new PageRetriever() { // from class: com.azure.core.http.rest.f
            @Override // com.azure.core.util.paging.PageRetriever
            public final Flux get(Object obj, Integer num) {
                return PagedFlux.y2(function, biFunction, (String) obj, num);
            }
        };
    }

    public final <S> Function<PagedResponse<T>, PagedResponse<S>> A2(final Function<T, S> function) {
        return new Function() { // from class: com.azure.core.http.rest.i
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PagedFlux.u2(function, (PagedResponse) obj);
            }
        };
    }

    @Deprecated
    public <S> PagedFlux<S> mapPage(final Function<T, S> function) {
        return create(new Supplier() { // from class: com.azure.core.http.rest.b
            @Override // java.util.function.Supplier
            public final Object get() {
                return this.a.t2(function);
            }
        });
    }

    public final /* synthetic */ Flux s2(Function function, String str, Integer num) {
        return (str == null ? byPage() : byPage(str)).map(A2(function));
    }

    public final /* synthetic */ PageRetriever t2(final Function function) {
        return new PageRetriever() { // from class: com.azure.core.http.rest.g
            @Override // com.azure.core.util.paging.PageRetriever
            public final Flux get(Object obj, Integer num) {
                return this.a.s2(function, (String) obj, num);
            }
        };
    }

    public PagedFlux(Function<Integer, Mono<PagedResponse<T>>> function) {
        this(function, new BiFunction() { // from class: com.azure.core.http.rest.e
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return PagedFlux.v2((String) obj, (Integer) obj2);
            }
        });
    }

    public PagedFlux(final Supplier<Mono<PagedResponse<T>>> supplier, final Function<String, Mono<PagedResponse<T>>> function) {
        this(new Supplier() { // from class: com.azure.core.http.rest.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedFlux.x2(supplier, function);
            }
        }, true);
    }

    public PagedFlux(final Function<Integer, Mono<PagedResponse<T>>> function, final BiFunction<String, Integer, Mono<PagedResponse<T>>> biFunction) {
        this(new Supplier() { // from class: com.azure.core.http.rest.d
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedFlux.z2(function, biFunction);
            }
        }, true);
    }

    public PagedFlux(Supplier<PageRetriever<String, PagedResponse<T>>> supplier, boolean z) {
        super(supplier, z);
    }
}
