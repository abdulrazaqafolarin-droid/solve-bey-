package com.azure.core.implementation.serializer;

import com.azure.core.http.rest.Page;
import com.azure.core.util.IterableStream;
import com.fasterxml.jackson.annotation.JsonAlias;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
class ItemPage<T> implements Page<T> {

    @JsonAlias({"items", "value"})
    public List<T> a;

    @JsonAlias({"nextLink", "nextPageLink"})
    public String b;

    @Override // com.azure.core.util.paging.ContinuablePage
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String getContinuationToken() {
        return this.b;
    }

    @Override // com.azure.core.util.paging.ContinuablePage
    public IterableStream<T> getElements() {
        return IterableStream.of(this.a);
    }
}
