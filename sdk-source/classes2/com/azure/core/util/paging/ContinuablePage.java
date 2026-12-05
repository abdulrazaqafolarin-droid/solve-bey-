package com.azure.core.util.paging;

import com.azure.core.util.IterableStream;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public interface ContinuablePage<C, T> {
    C getContinuationToken();

    IterableStream<T> getElements();
}
