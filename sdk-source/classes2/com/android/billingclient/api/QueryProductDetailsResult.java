package com.android.billingclient.api;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.1.0 */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
@zzp
public final class QueryProductDetailsResult {
    public final List<ProductDetails> a;
    public final List<UnfetchedProduct> b;

    public QueryProductDetailsResult(List<ProductDetails> list, List<UnfetchedProduct> list2) {
        this.a = list;
        this.b = list2;
    }

    @NonNull
    public static QueryProductDetailsResult create(@NonNull List<ProductDetails> list, @NonNull List<UnfetchedProduct> list2) {
        return new QueryProductDetailsResult(list, list2);
    }

    @NonNull
    @zzp
    public List<ProductDetails> getProductDetailsList() {
        return this.a;
    }

    @NonNull
    @zzp
    public List<UnfetchedProduct> getUnfetchedProductList() {
        return this.b;
    }
}
