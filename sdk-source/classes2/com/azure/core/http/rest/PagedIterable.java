package com.azure.core.http.rest;

import com.azure.core.util.paging.PageRetrieverSync;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class PagedIterable<T> extends PagedIterableBase<T, PagedResponse<T>> {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final PagedFlux<T> f1199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Function<Integer, PagedResponse<T>> f1200k;
    public final BiFunction<String, Integer, PagedResponse<T>> l;

    public PagedIterable(PagedFlux<T> pagedFlux) {
        super(pagedFlux);
        this.f1199j = pagedFlux;
        this.f1200k = null;
        this.l = null;
    }

    public static /* synthetic */ ArrayList S(PagedResponse pagedResponse) {
        return new ArrayList(pagedResponse.getValue().size());
    }

    public static /* synthetic */ PagedResponse T(String str, Integer num) {
        return null;
    }

    public static /* synthetic */ PagedResponse U(Supplier supplier, Function function, String str, Integer num) {
        return str == null ? (PagedResponse) supplier.get() : (PagedResponse) function.apply(str);
    }

    public static /* synthetic */ PageRetrieverSync V(final Supplier supplier, final Function function) {
        return new PageRetrieverSync() { // from class: com.azure.core.http.rest.u
            @Override // com.azure.core.util.paging.PageRetrieverSync
            public final Object getPage(Object obj, Integer num) {
                return PagedIterable.U(supplier, function, (String) obj, num);
            }
        };
    }

    public static /* synthetic */ PagedResponse W(Supplier supplier, Integer num) {
        return (PagedResponse) supplier.get();
    }

    public static /* synthetic */ PagedResponse X(Function function, String str, Integer num) {
        return (PagedResponse) function.apply(str);
    }

    public static /* synthetic */ PagedResponse Y(Function function, BiFunction biFunction, String str, Integer num) {
        return str == null ? (PagedResponse) function.apply(num) : (PagedResponse) biFunction.apply(str, num);
    }

    public static /* synthetic */ PageRetrieverSync Z(final Function function, final BiFunction biFunction) {
        return new PageRetrieverSync() { // from class: com.azure.core.http.rest.v
            @Override // com.azure.core.util.paging.PageRetrieverSync
            public final Object getPage(Object obj, Integer num) {
                return PagedIterable.Y(function, biFunction, (String) obj, num);
            }
        };
    }

    public final /* synthetic */ PagedResponse Q(Function function, Integer num) {
        return a0(this.f1200k.apply(num), function);
    }

    public final /* synthetic */ PagedResponse R(Function function, String str, Integer num) {
        return a0(this.l.apply(str, num), function);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <S> PagedResponse<S> a0(final PagedResponse<T> pagedResponse, Function<T, S> function) {
        if (pagedResponse == null) {
            return null;
        }
        return new PagedResponseBase(pagedResponse.getRequest(), pagedResponse.getStatusCode(), pagedResponse.getHeaders(), (List) pagedResponse.getValue().stream().map(function).collect(Collectors.toCollection(new Supplier() { // from class: com.azure.core.http.rest.w
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedIterable.S(pagedResponse);
            }
        })), pagedResponse.getContinuationToken(), null);
    }

    public <S> PagedIterable<S> mapPage(final Function<T, S> function) {
        PagedFlux<T> pagedFlux = this.f1199j;
        return pagedFlux != null ? new PagedIterable<>(pagedFlux.mapPage(function)) : new PagedIterable<>(new Function() { // from class: com.azure.core.http.rest.s
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.a.Q(function, (Integer) obj);
            }
        }, new BiFunction() { // from class: com.azure.core.http.rest.t
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return this.a.R(function, (String) obj, (Integer) obj2);
            }
        });
    }

    public PagedIterable(Supplier<PagedResponse<T>> supplier) {
        this(supplier, (Function) null);
    }

    public PagedIterable(Function<Integer, PagedResponse<T>> function) {
        this(function, new BiFunction() { // from class: com.azure.core.http.rest.n
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return PagedIterable.T((String) obj, (Integer) obj2);
            }
        });
    }

    public PagedIterable(final Supplier<PagedResponse<T>> supplier, final Function<String, PagedResponse<T>> function) {
        this(new Supplier() { // from class: com.azure.core.http.rest.p
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedIterable.V(supplier, function);
            }
        }, new Function() { // from class: com.azure.core.http.rest.q
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return PagedIterable.W(supplier, (Integer) obj);
            }
        }, new BiFunction() { // from class: com.azure.core.http.rest.r
            @Override // java.util.function.BiFunction
            public final Object apply(Object obj, Object obj2) {
                return PagedIterable.X(function, (String) obj, (Integer) obj2);
            }
        });
    }

    public PagedIterable(final Function<Integer, PagedResponse<T>> function, final BiFunction<String, Integer, PagedResponse<T>> biFunction) {
        this(new Supplier() { // from class: com.azure.core.http.rest.o
            @Override // java.util.function.Supplier
            public final Object get() {
                return PagedIterable.Z(function, biFunction);
            }
        }, function, biFunction);
    }

    public PagedIterable(Supplier<PageRetrieverSync<String, PagedResponse<T>>> supplier, Function<Integer, PagedResponse<T>> function, BiFunction<String, Integer, PagedResponse<T>> biFunction) {
        super(supplier);
        this.f1199j = null;
        this.f1200k = function;
        this.l = biFunction;
    }
}
