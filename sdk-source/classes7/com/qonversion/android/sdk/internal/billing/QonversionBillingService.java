package com.qonversion.android.sdk.internal.billing;

import android.app.Activity;
import android.os.Handler;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.qonversion.android.sdk.dto.QPurchaseOptions;
import com.qonversion.android.sdk.dto.QPurchaseUpdatePolicy;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.internal.dto.ProductStoreId;
import com.qonversion.android.sdk.internal.dto.QStoreProductType;
import com.qonversion.android.sdk.internal.dto.purchase.PurchaseOptionsInternalEnriched;
import com.qonversion.android.sdk.internal.logger.Logger;
import com.unity3d.ads.metadata.MediationMetaData;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QonversionBillingService.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001JB7\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J$\u0010\u001d\u001a\u00020\u00182\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001b0\"H\u0016J\u0016\u0010#\u001a\u00020\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001fH\u0016Jb\u0010&\u001a\u00020\u00182\f\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001f2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180\u00132'\u0010)\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020%0\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b($\u0012\u0004\u0012\u00020\u00180\u0013H\u0016J\u001e\u0010*\u001a\u00020\u00182\u0014\u0010+\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\u00180\u0013H\u0002J\b\u0010,\u001a\u00020\u0018H\u0002JV\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u001b2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180\u00132!\u0010/\u001a\u001d\u0012\u0013\u0012\u001100¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(1\u0012\u0004\u0012\u00020\u00180\u0013H\u0016J=\u00102\u001a\u00020\u00182\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020%2\b\u00106\u001a\u0004\u0018\u00010\u001b2\b\u00107\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u00108\u001a\u0004\u0018\u000109H\u0002¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\u0018H\u0016J\u0010\u0010<\u001a\u00020\u00182\u0006\u0010(\u001a\u00020\u0014H\u0016J \u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020?2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0016J\u0018\u0010@\u001a\u00020\u00182\u0006\u00103\u001a\u0002042\u0006\u0010A\u001a\u00020BH\u0016JT\u0010C\u001a\u00020\u00182!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u00180\u00132'\u0010D\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020 0\u001f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\u00180\u0013H\u0016JC\u0010E\u001a\u00020\u00182\u0006\u00103\u001a\u0002042\u0006\u00105\u001a\u00020%2\b\u00106\u001a\u0004\u0018\u00010\u001b2\b\u00107\u001a\u0004\u0018\u00010\u000b2\u0006\u0010F\u001a\u00020%2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002¢\u0006\u0002\u0010IR\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R1\u0010\u0011\u001a%\u0012!\u0012\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0014¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u00180\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/QonversionBillingService;", "Lcom/android/billingclient/api/PurchasesUpdatedListener;", "Lcom/qonversion/android/sdk/internal/billing/BillingClientHolder$ConnectionListener;", "Lcom/qonversion/android/sdk/internal/billing/BillingService;", "mainHandler", "Landroid/os/Handler;", "purchasesListener", "Lcom/qonversion/android/sdk/internal/billing/QonversionBillingService$PurchasesListener;", "logger", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "isAnalyticsMode", "", "billingClientHolder", "Lcom/qonversion/android/sdk/internal/billing/BillingClientHolder;", "billingClientWrapper", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper;", "(Landroid/os/Handler;Lcom/qonversion/android/sdk/internal/billing/QonversionBillingService$PurchasesListener;Lcom/qonversion/android/sdk/internal/logger/Logger;ZLcom/qonversion/android/sdk/internal/billing/BillingClientHolder;Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper;)V", "requestsQueue", "Ljava/util/concurrent/ConcurrentLinkedQueue;", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/internal/billing/BillingError;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, "billingSetupError", "", "acknowledge", "purchaseToken", "", "consume", "consumePurchases", "purchases", "", "Lcom/android/billingclient/api/Purchase;", "nonConsumableStoreIds", "", "enrichStoreData", "products", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "enrichStoreDataAsync", "onFailed", MRAIDPresenter.ERROR, "onEnriched", "executeOnMainThread", AdActivity.REQUEST_KEY_EXTRA, "executeRequestsFromQueue", "getStoreProductType", "storeId", "onSuccess", "Lcom/qonversion/android/sdk/internal/dto/QStoreProductType;", "type", "makePurchase", "activity", "Landroid/app/Activity;", "product", "offerId", "applyOffer", "updatePurchaseInfo", "Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;", "(Landroid/app/Activity;Lcom/qonversion/android/sdk/dto/products/QProduct;Ljava/lang/String;Ljava/lang/Boolean;Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;)V", "onBillingClientConnected", "onBillingClientUnavailable", "onPurchasesUpdated", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "purchase", "purchaseOptions", "Lcom/qonversion/android/sdk/internal/dto/purchase/PurchaseOptionsInternalEnriched;", "queryPurchases", "onCompleted", "updatePurchase", "oldProduct", "updatePolicy", "Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;", "(Landroid/app/Activity;Lcom/qonversion/android/sdk/dto/products/QProduct;Ljava/lang/String;Ljava/lang/Boolean;Lcom/qonversion/android/sdk/dto/products/QProduct;Lcom/qonversion/android/sdk/dto/QPurchaseUpdatePolicy;)V", "PurchasesListener", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQonversionBillingService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QonversionBillingService.kt\ncom/qonversion/android/sdk/internal/billing/QonversionBillingService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,352:1\n1747#2,3:353\n1855#2,2:356\n766#2:358\n857#2,2:359\n1855#2,2:361\n766#2:363\n857#2,2:364\n1549#2:366\n1620#2,3:367\n*S KotlinDebug\n*F\n+ 1 QonversionBillingService.kt\ncom/qonversion/android/sdk/internal/billing/QonversionBillingService\n*L\n40#1:353,3\n73#1:356,2\n124#1:358\n124#1:359,2\n125#1:361,2\n47#1:363\n47#1:364,2\n48#1:366\n48#1:367,3\n*E\n"})
public final class QonversionBillingService implements PurchasesUpdatedListener, BillingClientHolder.ConnectionListener, BillingService {

    @NotNull
    private final BillingClientHolder billingClientHolder;

    @NotNull
    private final BillingClientWrapper billingClientWrapper;
    private final boolean isAnalyticsMode;

    @NotNull
    private final Logger logger;

    @NotNull
    private final Handler mainHandler;

    @NotNull
    private final PurchasesListener purchasesListener;

    @NotNull
    private final ConcurrentLinkedQueue<Function1<BillingError, Unit>> requestsQueue;

    /* JADX INFO: compiled from: QonversionBillingService.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\n2\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&¨\u0006\u000b"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/QonversionBillingService$PurchasesListener;", "", "onPurchasesCanceled", "", "purchases", "", "Lcom/android/billingclient/api/Purchase;", "onPurchasesCompleted", "onPurchasesFailed", MRAIDPresenter.ERROR, "Lcom/qonversion/android/sdk/internal/billing/BillingError;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public interface PurchasesListener {

        /* JADX INFO: compiled from: QonversionBillingService.kt */
        @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void onPurchasesFailed$default(PurchasesListener purchasesListener, BillingError billingError, List list, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onPurchasesFailed");
                }
                if ((i & 2) != 0) {
                    list = CollectionsKt.emptyList();
                }
                purchasesListener.onPurchasesFailed(billingError, list);
            }
        }

        void onPurchasesCanceled(@NotNull List<? extends Purchase> purchases);

        void onPurchasesCompleted(@NotNull List<? extends Purchase> purchases);

        void onPurchasesFailed(@NotNull BillingError error, @NotNull List<? extends Purchase> purchases);
    }

    public QonversionBillingService(@NotNull Handler mainHandler, @NotNull PurchasesListener purchasesListener, @NotNull Logger logger, boolean z, @NotNull BillingClientHolder billingClientHolder, @NotNull BillingClientWrapper billingClientWrapper) {
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        Intrinsics.checkNotNullParameter(purchasesListener, "purchasesListener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(billingClientHolder, "billingClientHolder");
        Intrinsics.checkNotNullParameter(billingClientWrapper, "billingClientWrapper");
        this.mainHandler = mainHandler;
        this.purchasesListener = purchasesListener;
        this.logger = logger;
        this.isAnalyticsMode = z;
        this.billingClientHolder = billingClientHolder;
        this.billingClientWrapper = billingClientWrapper;
        this.requestsQueue = new ConcurrentLinkedQueue<>();
        billingClientHolder.subscribeOnPurchasesUpdates(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void acknowledge(final String purchaseToken) {
        this.logger.debug("acknowledge() -> Acknowledging purchase with token " + purchaseToken);
        executeOnMainThread(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.acknowledge.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BillingError billingError) {
                if (billingError == null) {
                    QonversionBillingService.this.billingClientWrapper.acknowledge(purchaseToken);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void consume(final String purchaseToken) {
        this.logger.debug("consume() -> Consuming purchase with token " + purchaseToken);
        executeOnMainThread(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.consume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BillingError billingError) {
                if (billingError == null) {
                    QonversionBillingService.this.billingClientWrapper.consume(purchaseToken);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void enrichStoreDataAsync$fetchProductDetails(final List<QProduct> list, final QonversionBillingService qonversionBillingService, Function1<? super BillingError, Unit> function1, final Function1<? super List<QProduct>, Unit> function2) {
        ArrayList<QProduct> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((QProduct) obj).getStoreId() != null) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        for (QProduct qProduct : arrayList) {
            String storeId = qProduct.getStoreId();
            Intrinsics.checkNotNull(storeId);
            arrayList2.add(new ProductStoreId(storeId, qProduct.getStoreBasePlanId$sdk_release(), null, 4, null));
        }
        qonversionBillingService.billingClientWrapper.withStoreDataLoaded(arrayList2, function1, new Function0<Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService$enrichStoreDataAsync$fetchProductDetails$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.this$0.enrichStoreData(list);
                function2.invoke(list);
            }
        });
    }

    private final void executeOnMainThread(Function1<? super BillingError, Unit> request) {
        synchronized (this) {
            try {
                this.requestsQueue.add(request);
                if (this.billingClientHolder.isConnected()) {
                    executeRequestsFromQueue();
                } else {
                    this.billingClientHolder.startConnection(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void executeRequestsFromQueue() {
        synchronized (this) {
            while (this.billingClientHolder.isConnected() && !this.requestsQueue.isEmpty()) {
                try {
                    final Function1<BillingError, Unit> function1Remove = this.requestsQueue.remove();
                    this.mainHandler.post(new Runnable() { // from class: com.qonversion.android.sdk.internal.billing.i
                        @Override // java.lang.Runnable
                        public final void run() {
                            function1Remove.invoke(null);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void makePurchase(final Activity activity, final QProduct product, final String offerId, final Boolean applyOffer, final UpdatePurchaseInfo updatePurchaseInfo) {
        executeOnMainThread(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.makePurchase.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BillingError billingError) {
                if (billingError != null) {
                    return;
                }
                if (product.getStoreDetails() != null) {
                    BillingClientWrapper billingClientWrapper = this.billingClientWrapper;
                    Activity activity2 = activity;
                    QProduct qProduct = product;
                    String str = offerId;
                    Boolean bool = applyOffer;
                    UpdatePurchaseInfo updatePurchaseInfo2 = updatePurchaseInfo;
                    final QonversionBillingService qonversionBillingService = this;
                    billingClientWrapper.makePurchase(activity2, qProduct, str, bool, updatePurchaseInfo2, new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.makePurchase.1.2
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError2) {
                            invoke2(billingError2);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@NotNull BillingError error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            PurchasesListener.DefaultImpls.onPurchasesFailed$default(qonversionBillingService.purchasesListener, error, null, 2, null);
                        }
                    });
                    return;
                }
                QonversionBillingService qonversionBillingService2 = this;
                QProduct qProduct2 = product;
                PurchasesListener.DefaultImpls.onPurchasesFailed$default(qonversionBillingService2.purchasesListener, new BillingError(4, "Store details for purchasing Qonversion product " + qProduct2.getQonversionId() + " were not found"), null, 2, null);
            }
        });
    }

    public static /* synthetic */ void makePurchase$default(QonversionBillingService qonversionBillingService, Activity activity, QProduct qProduct, String str, Boolean bool, UpdatePurchaseInfo updatePurchaseInfo, int i, Object obj) {
        if ((i & 16) != 0) {
            updatePurchaseInfo = null;
        }
        qonversionBillingService.makePurchase(activity, qProduct, str, bool, updatePurchaseInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBillingClientUnavailable$lambda$15$lambda$14$lambda$13(Function1 function1, BillingError error) {
        Intrinsics.checkNotNullParameter(error, "$error");
        function1.invoke(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void purchase$handlePurchase(PurchaseOptionsInternalEnriched purchaseOptionsInternalEnriched, QonversionBillingService qonversionBillingService, Activity activity) {
        QProduct oldProduct = purchaseOptionsInternalEnriched.getOldProduct();
        if ((oldProduct != null ? oldProduct.getStoreDetails() : null) != null) {
            QProduct product = purchaseOptionsInternalEnriched.getProduct();
            QPurchaseOptions options = purchaseOptionsInternalEnriched.getOptions();
            String offerId = options != null ? options.getOfferId() : null;
            QPurchaseOptions options2 = purchaseOptionsInternalEnriched.getOptions();
            qonversionBillingService.updatePurchase(activity, product, offerId, options2 != null ? Boolean.valueOf(options2.getApplyOffer()) : null, purchaseOptionsInternalEnriched.getOldProduct(), purchaseOptionsInternalEnriched.getUpdatePolicy());
            return;
        }
        QProduct product2 = purchaseOptionsInternalEnriched.getProduct();
        QPurchaseOptions options3 = purchaseOptionsInternalEnriched.getOptions();
        String offerId2 = options3 != null ? options3.getOfferId() : null;
        QPurchaseOptions options4 = purchaseOptionsInternalEnriched.getOptions();
        makePurchase$default(qonversionBillingService, activity, product2, offerId2, options4 != null ? Boolean.valueOf(options4.getApplyOffer()) : null, null, 16, null);
    }

    private final void updatePurchase(final Activity activity, final QProduct product, final String offerId, final Boolean applyOffer, final QProduct oldProduct, final QPurchaseUpdatePolicy updatePolicy) {
        if (product.getStoreDetails() != null) {
            this.billingClientWrapper.queryPurchaseForProduct(oldProduct, new Function2<BillingResult, Purchase, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.updatePurchase.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(BillingResult billingResult, Purchase purchase) {
                    invoke2(billingResult, purchase);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingResult billingResult, @Nullable Purchase purchase) {
                    Intrinsics.checkNotNullParameter(billingResult, "billingResult");
                    if (!UtilsKt.isOk(billingResult)) {
                        String str = "Failed to update purchase: " + UtilsKt.getDescription(billingResult);
                        PurchasesListener.DefaultImpls.onPurchasesFailed$default(QonversionBillingService.this.purchasesListener, new BillingError(billingResult.getResponseCode(), str), null, 2, null);
                        QonversionBillingService.this.logger.error("updatePurchase() -> " + str);
                        return;
                    }
                    if (purchase == null) {
                        String str2 = "No existing purchase for Qonversion product: " + oldProduct.getQonversionId();
                        PurchasesListener.DefaultImpls.onPurchasesFailed$default(QonversionBillingService.this.purchasesListener, new BillingError(billingResult.getResponseCode(), str2), null, 2, null);
                        QonversionBillingService.this.logger.error("updatePurchase() -> " + str2);
                        return;
                    }
                    QonversionBillingService.this.logger.debug("updatePurchase() -> Purchase was found successfully for store product: " + UtilsKt.getProductId(purchase));
                    QonversionBillingService qonversionBillingService = QonversionBillingService.this;
                    Activity activity2 = activity;
                    QProduct qProduct = product;
                    String str3 = offerId;
                    Boolean bool = applyOffer;
                    String purchaseToken = purchase.getPurchaseToken();
                    Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
                    qonversionBillingService.makePurchase(activity2, qProduct, str3, bool, new UpdatePurchaseInfo(purchaseToken, updatePolicy));
                }
            });
            return;
        }
        PurchasesListener.DefaultImpls.onPurchasesFailed$default(this.purchasesListener, new BillingError(4, "Store details for purchasing Qonversion product " + product.getQonversionId() + " were not found"), null, 2, null);
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void consumePurchases(@NotNull List<? extends Purchase> purchases, @NotNull final Set<String> nonConsumableStoreIds) {
        final Purchase purchase;
        final String productId;
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        Intrinsics.checkNotNullParameter(nonConsumableStoreIds, "nonConsumableStoreIds");
        if (this.isAnalyticsMode) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : purchases) {
            if (((Purchase) obj).getPurchaseState() == 1) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext() && (productId = UtilsKt.getProductId((purchase = (Purchase) it.next()))) != null) {
            getStoreProductType(productId, new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService$consumePurchases$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                    invoke2(billingError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    this.this$0.logger.error("Failed to fetch product type for purchase " + productId + " - " + error.getMessage());
                }
            }, new Function1<QStoreProductType, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService$consumePurchases$2$2

                /* JADX INFO: compiled from: QonversionBillingService.kt */
                @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[QStoreProductType.values().length];
                        try {
                            iArr[QStoreProductType.InApp.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[QStoreProductType.Subscription.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(QStoreProductType qStoreProductType) {
                    invoke2(qStoreProductType);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull QStoreProductType productType) {
                    Intrinsics.checkNotNullParameter(productType, "productType");
                    int i = WhenMappings.$EnumSwitchMapping$0[productType.ordinal()];
                    if (i != 1) {
                        if (i == 2 && !purchase.isAcknowledged()) {
                            QonversionBillingService qonversionBillingService = this;
                            String purchaseToken = purchase.getPurchaseToken();
                            Intrinsics.checkNotNullExpressionValue(purchaseToken, "getPurchaseToken(...)");
                            qonversionBillingService.acknowledge(purchaseToken);
                            return;
                        }
                        return;
                    }
                    if (!nonConsumableStoreIds.contains(productId)) {
                        QonversionBillingService qonversionBillingService2 = this;
                        String purchaseToken2 = purchase.getPurchaseToken();
                        Intrinsics.checkNotNullExpressionValue(purchaseToken2, "getPurchaseToken(...)");
                        qonversionBillingService2.consume(purchaseToken2);
                        return;
                    }
                    if (purchase.isAcknowledged()) {
                        return;
                    }
                    QonversionBillingService qonversionBillingService3 = this;
                    String purchaseToken3 = purchase.getPurchaseToken();
                    Intrinsics.checkNotNullExpressionValue(purchaseToken3, "getPurchaseToken(...)");
                    qonversionBillingService3.acknowledge(purchaseToken3);
                }
            });
        }
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void enrichStoreData(@NotNull List<QProduct> products) {
        Intrinsics.checkNotNullParameter(products, "products");
        for (QProduct qProduct : products) {
            String storeId = qProduct.getStoreId();
            if (storeId != null) {
                ProductDetails storeData = this.billingClientWrapper.getStoreData(new ProductStoreId(storeId, qProduct.getStoreBasePlanId$sdk_release(), null, 4, null));
                if (storeData != null) {
                    qProduct.setStoreProductDetails$sdk_release(storeData);
                }
            }
        }
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void enrichStoreDataAsync(@NotNull final List<QProduct> products, @NotNull final Function1<? super BillingError, Unit> onFailed, @NotNull final Function1<? super List<QProduct>, Unit> onEnriched) {
        Intrinsics.checkNotNullParameter(products, "products");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onEnriched, "onEnriched");
        List<QProduct> list = products;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((QProduct) it.next()).getStoreId() != null) {
                    executeOnMainThread(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.enrichStoreDataAsync.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                            invoke2(billingError);
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(@Nullable BillingError billingError) {
                            if (billingError == null) {
                                QonversionBillingService.enrichStoreDataAsync$fetchProductDetails(products, QonversionBillingService.this, onFailed, onEnriched);
                                return;
                            }
                            QonversionBillingService.this.logger.error("enrichStoreDataAsync() -> " + billingError);
                            onFailed.invoke(billingError);
                        }
                    });
                    return;
                }
            }
        }
        onEnriched.invoke(products);
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void getStoreProductType(@NotNull String storeId, @NotNull Function1<? super BillingError, Unit> onFailed, @NotNull Function1<? super QStoreProductType, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        this.billingClientWrapper.getStoreProductType(storeId, onFailed, onSuccess);
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingClientHolder.ConnectionListener
    public void onBillingClientConnected() {
        executeRequestsFromQueue();
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingClientHolder.ConnectionListener
    public void onBillingClientUnavailable(@NotNull final BillingError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        synchronized (this) {
            while (!this.requestsQueue.isEmpty()) {
                try {
                    final Function1<BillingError, Unit> function1Remove = this.requestsQueue.remove();
                    this.mainHandler.post(new Runnable() { // from class: com.qonversion.android.sdk.internal.billing.h
                        @Override // java.lang.Runnable
                        public final void run() {
                            QonversionBillingService.onBillingClientUnavailable$lambda$15$lambda$14$lambda$13(function1Remove, error);
                        }
                    });
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public void onPurchasesUpdated(@NotNull BillingResult billingResult, @Nullable List<? extends Purchase> purchases) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        if (UtilsKt.isOk(billingResult) && purchases != null) {
            this.logger.debug("onPurchasesUpdated() -> purchases updated. " + UtilsKt.getDescription(billingResult) + " ");
            this.purchasesListener.onPurchasesCompleted(purchases);
            return;
        }
        String description = UtilsKt.getDescription(billingResult);
        if (billingResult.getResponseCode() == 1) {
            this.logger.debug("onPurchasesUpdated() -> user canceled purchase");
            PurchasesListener purchasesListener = this.purchasesListener;
            if (purchases == null) {
                purchases = CollectionsKt.emptyList();
            }
            purchasesListener.onPurchasesCanceled(purchases);
            return;
        }
        this.purchasesListener.onPurchasesFailed(new BillingError(billingResult.getResponseCode(), description), purchases == null ? CollectionsKt.emptyList() : purchases);
        this.logger.error("onPurchasesUpdated() -> failed to update purchases " + description);
        List<? extends Purchase> list = purchases;
        if (list == null || list.isEmpty()) {
            return;
        }
        this.logger.release("Purchases: " + CollectionsKt.joinToString$default(purchases, ", ", null, null, 0, null, new Function1<Purchase, CharSequence>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.onPurchasesUpdated.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull Purchase it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return UtilsKt.getDescription(it);
            }
        }, 30, null));
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void purchase(@NotNull final Activity activity, @NotNull final PurchaseOptionsInternalEnriched purchaseOptions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(purchaseOptions, "purchaseOptions");
        if (purchaseOptions.getProduct().getStoreDetails() != null) {
            purchase$handlePurchase(purchaseOptions, this, activity);
        } else {
            enrichStoreDataAsync(CollectionsKt.listOfNotNull((Object[]) new QProduct[]{purchaseOptions.getProduct(), purchaseOptions.getOldProduct()}), new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.purchase.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                    invoke2(billingError);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull BillingError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    PurchasesListener.DefaultImpls.onPurchasesFailed$default(QonversionBillingService.this.purchasesListener, error, null, 2, null);
                }
            }, new Function1<List<? extends QProduct>, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.purchase.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends QProduct> list) {
                    invoke2((List<QProduct>) list);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull List<QProduct> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    QonversionBillingService.purchase$handlePurchase(purchaseOptions, this, activity);
                }
            });
        }
    }

    @Override // com.qonversion.android.sdk.internal.billing.BillingService
    public void queryPurchases(@NotNull final Function1<? super BillingError, Unit> onFailed, @NotNull final Function1<? super List<? extends Purchase>, Unit> onCompleted) {
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onCompleted, "onCompleted");
        this.logger.debug("queryPurchases() -> Querying purchases from cache for subs and inapp");
        executeOnMainThread(new Function1<BillingError, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.QonversionBillingService.queryPurchases.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingError billingError) {
                invoke2(billingError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BillingError billingError) {
                if (billingError != null) {
                    onFailed.invoke(billingError);
                } else {
                    this.billingClientWrapper.queryPurchases(onFailed, onCompleted);
                }
            }
        });
    }
}
