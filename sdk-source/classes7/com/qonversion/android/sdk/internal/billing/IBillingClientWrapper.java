package com.qonversion.android.sdk.internal.billing;

import android.app.Activity;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.internal.dto.QStoreProductType;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IBillingClientWrapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b`\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0017\u0010\t\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u000bJV\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00072!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00050\u000eH&J`\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000eH&¢\u0006\u0002\u0010 J,\u0010!\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u001a2\u001a\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u00010%\u0012\u0004\u0012\u00020\u00050#H&JT\u0010&\u001a\u00020\u00052!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000e2'\u0010\"\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020%0'¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00050\u000eH&JG\u0010)\u001a\u00020\u00052\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000'2!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00050\u000e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00050,H&¨\u0006-"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/IBillingClientWrapper;", "StoreId", "StoreData", "", "acknowledge", "", "purchaseToken", "", "consume", "getStoreData", "storeId", "(Ljava/lang/Object;)Ljava/lang/Object;", "getStoreProductType", "onFailed", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/internal/billing/BillingError;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, MRAIDPresenter.ERROR, "onSuccess", "Lcom/qonversion/android/sdk/internal/dto/QStoreProductType;", "type", "makePurchase", "activity", "Landroid/app/Activity;", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "offerId", "applyOffer", "", "updatePurchaseInfo", "Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;", "(Landroid/app/Activity;Lcom/qonversion/android/sdk/dto/products/QProduct;Ljava/lang/String;Ljava/lang/Boolean;Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;Lkotlin/jvm/functions/Function1;)V", "queryPurchaseForProduct", "onCompleted", "Lkotlin/Function2;", "Lcom/android/billingclient/api/BillingResult;", "Lcom/android/billingclient/api/Purchase;", "queryPurchases", "", "purchases", "withStoreDataLoaded", "storeIds", "onReady", "Lkotlin/Function0;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface IBillingClientWrapper<StoreId, StoreData> {

    /* JADX INFO: compiled from: IBillingClientWrapper.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void makePurchase$default(IBillingClientWrapper iBillingClientWrapper, Activity activity, QProduct qProduct, String str, Boolean bool, UpdatePurchaseInfo updatePurchaseInfo, Function1 function1, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makePurchase");
            }
            if ((i & 8) != 0) {
                bool = Boolean.TRUE;
            }
            iBillingClientWrapper.makePurchase(activity, qProduct, str, bool, updatePurchaseInfo, function1);
        }
    }

    void acknowledge(@NotNull String purchaseToken);

    void consume(@NotNull String purchaseToken);

    @Nullable
    StoreData getStoreData(StoreId storeId);

    void getStoreProductType(@NotNull String storeId, @NotNull Function1<? super BillingError, Unit> onFailed, @NotNull Function1<? super QStoreProductType, Unit> onSuccess);

    void makePurchase(@NotNull Activity activity, @NotNull QProduct product, @Nullable String offerId, @Nullable Boolean applyOffer, @Nullable UpdatePurchaseInfo updatePurchaseInfo, @NotNull Function1<? super BillingError, Unit> onFailed);

    void queryPurchaseForProduct(@NotNull QProduct product, @NotNull Function2<? super BillingResult, ? super Purchase, Unit> onCompleted);

    void queryPurchases(@NotNull Function1<? super BillingError, Unit> onFailed, @NotNull Function1<? super List<? extends Purchase>, Unit> onCompleted);

    void withStoreDataLoaded(@NotNull List<? extends StoreId> storeIds, @NotNull Function1<? super BillingError, Unit> onFailed, @NotNull Function0<Unit> onReady);
}
