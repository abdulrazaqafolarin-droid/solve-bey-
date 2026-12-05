package com.qonversion.android.sdk.internal.dto.purchase;

import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseUpdatePolicy;
import com.qonversion.android.sdk.dto.products.QProduct;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PurchaseOptionsInternal.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, d2 = {"Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternal;", "", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "options", "Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "(Lcom/qonversion/android/sdk/dto/products/QProduct;Lcom/qonversion/android/sdk/dto/QPurchaseOptions;)V", "oldProductId", "", "updatePolicy", "Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;", "(Lcom/qonversion/android/sdk/dto/products/QProduct;Ljava/lang/String;Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;Lcom/qonversion/android/sdk/dto/QPurchaseOptions;)V", "getOldProductId", "()Ljava/lang/String;", "getOptions", "()Lcom/qonversion/android/sdk/dto/QPurchaseOptions;", "getProduct", "()Lcom/qonversion/android/sdk/dto/products/QProduct;", "getUpdatePolicy", "()Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;", "enrich", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternalEnriched;", "oldProduct", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class PurchaseOptionsInternal {

    @Nullable
    private final String oldProductId;

    @Nullable
    private final QPurchaseOptions options;

    @NotNull
    private final QProduct product;

    @Nullable
    private final QPurchaseUpdatePolicy updatePolicy;

    public PurchaseOptionsInternal(@NotNull QProduct product, @Nullable String str, @Nullable QPurchaseUpdatePolicy qPurchaseUpdatePolicy, @Nullable QPurchaseOptions qPurchaseOptions) {
        Intrinsics.checkNotNullParameter(product, "product");
        this.product = product;
        this.oldProductId = str;
        this.updatePolicy = qPurchaseUpdatePolicy;
        this.options = qPurchaseOptions;
    }

    @NotNull
    public final PurchaseOptionsInternalEnriched enrich(@Nullable QProduct oldProduct) {
        return new PurchaseOptionsInternalEnriched(this.product, oldProduct, this.updatePolicy, this.options);
    }

    @Nullable
    public final String getOldProductId() {
        return this.oldProductId;
    }

    @Nullable
    public final QPurchaseOptions getOptions() {
        return this.options;
    }

    @NotNull
    public final QProduct getProduct() {
        return this.product;
    }

    @Nullable
    public final QPurchaseUpdatePolicy getUpdatePolicy() {
        return this.updatePolicy;
    }

    public /* synthetic */ PurchaseOptionsInternal(QProduct qProduct, QPurchaseOptions qPurchaseOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(qProduct, (i & 2) != 0 ? null : qPurchaseOptions);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PurchaseOptionsInternal(@NotNull QProduct product, @Nullable QPurchaseOptions qPurchaseOptions) {
        QProduct oldProduct;
        Intrinsics.checkNotNullParameter(product, "product");
        this(product, (qPurchaseOptions == null || (oldProduct = qPurchaseOptions.getOldProduct()) == null) ? null : oldProduct.getQonversionId(), qPurchaseOptions != null ? qPurchaseOptions.getUpdatePolicy() : null, qPurchaseOptions);
    }
}
