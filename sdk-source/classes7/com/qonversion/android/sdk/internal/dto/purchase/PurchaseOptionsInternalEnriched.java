package com.qonversion.android.sdk.internal.dto.purchase;

import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseUpdatePolicy;
import com.qonversion.android.sdk.dto.products.QProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseOptionsInternalEnriched.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternalEnriched;", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternal;", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "oldProduct", "updatePolicy", "Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;", "options", "Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "(Lcom/qonversion/android/sdk/dto/products/QProduct;Lcom/qonversion/android/sdk/dto/products/QProduct;Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;Lcom/qonversion/android/sdk/dto/QPurchaseOptions;)V", "getOldProduct", "()Lcom/qonversion/android/sdk/dto/products/QProduct;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PurchaseOptionsInternalEnriched extends PurchaseOptionsInternal {

    @Nullable
    private final QProduct oldProduct;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchaseOptionsInternalEnriched(@NotNull QProduct product, @Nullable QProduct qProduct, @Nullable QPurchaseUpdatePolicy qPurchaseUpdatePolicy, @Nullable QPurchaseOptions qPurchaseOptions) {
        super(product, qProduct != null ? qProduct.getQonversionId() : null, qPurchaseUpdatePolicy, qPurchaseOptions);
        Intrinsics.checkNotNullParameter(product, "product");
        this.oldProduct = qProduct;
    }

    @Nullable
    public final QProduct getOldProduct() {
        return this.oldProduct;
    }
}
