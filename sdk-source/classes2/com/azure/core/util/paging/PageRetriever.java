package com.azure.core.util.paging;

import reactor.core.publisher.Flux;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface PageRetriever<C, P> {
    Flux<P> get(C c, Integer num);
}
