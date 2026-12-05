package com.azure.core.util.paging;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@FunctionalInterface
public interface PageRetrieverSync<C, P> {
    P getPage(C c, Integer num);
}
