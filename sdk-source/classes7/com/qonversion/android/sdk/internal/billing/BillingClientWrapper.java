package com.qonversion.android.sdk.internal.billing;

import android.app.Activity;
import androidx.annotation.UiThread;
import com.android.billingclient.api.AcknowledgePurchaseParams;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeParams;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesResponseListener;
import com.android.billingclient.api.QueryProductDetailsParams;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.android.billingclient.api.UnfetchedProduct;
import com.qonversion.android.sdk.dto.QPurchaseUpdatePolicy;
import com.qonversion.android.sdk.dto.products.QProduct;
import com.qonversion.android.sdk.dto.products.QProductInAppDetails;
import com.qonversion.android.sdk.dto.products.QProductOfferDetails;
import com.qonversion.android.sdk.dto.products.QProductStoreDetails;
import com.qonversion.android.sdk.internal.dto.ProductStoreId;
import com.qonversion.android.sdk.internal.dto.QStoreProductType;
import com.qonversion.android.sdk.internal.logger.Logger;
import com.unity3d.ads.metadata.MediationMetaData;
import com.unity3d.services.store.gpbl.bridges.billingclient.v8.BillingClientBridge;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BillingClientWrapper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001MB\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016J\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0011\u001a\u00020\u0002H\u0016JV\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u000b2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u00142!\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u001b\u0012\u0004\u0012\u00020\r0\u0014H\u0016J;\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000b2!\u0010 \u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u0014H\u0002J\u0018\u0010!\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0003JD\u0010&\u001a\u00020\r2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0(2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00142\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030(\u0012\u0004\u0012\u00020\r0\u0014H\u0002J2\u0010*\u001a\u00020\r2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00030(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0(2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0(H\u0002J^\u0010.\u001a\u00020\r2\u0006\u0010\"\u001a\u00020#2\u0006\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u00010\u000b2\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u0001052!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u0014H\u0016¢\u0006\u0002\u00106JL\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0(2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\r0\u00142\u0018\u0010)\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030(\u0012\u0004\u0012\u00020\r0\u0014H\u0002J,\u00109\u001a\u00020\r2\u0006\u0010/\u001a\u0002002\u001a\u0010)\u001a\u0016\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010;\u0012\u0004\u0012\u00020\r0:H\u0016JT\u0010<\u001a\u00020\r2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u00142'\u0010)\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020;0(¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(=\u0012\u0004\u0012\u00020\r0\u0014H\u0016J\u0018\u0010>\u001a\u00020?2\u0006\u0010/\u001a\u0002002\u0006\u0010@\u001a\u00020AH\u0002J1\u0010B\u001a\u00020?2\u0006\u0010/\u001a\u0002002\u0006\u0010@\u001a\u00020A2\b\u00101\u001a\u0004\u0018\u00010\u000b2\b\u00102\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0002\u0010CJG\u0010D\u001a\u00020\r2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020(2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0015¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0004\u0012\u00020\r0\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\r0GH\u0016J\u0016\u00102\u001a\u00020H*\u00020H2\b\u0010I\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010J\u001a\u00020K*\u00020K2\n\b\u0002\u0010L\u001a\u0004\u0018\u000105H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper;", "Lcom/qonversion/android/sdk/internal/billing/IBillingClientWrapper;", "Lcom/qonversion/android/sdk/internal/dto/ProductStoreId;", "Lcom/android/billingclient/api/ProductDetails;", "billingClientHolder", "Lcom/qonversion/android/sdk/internal/billing/BillingClientHolder;", "logger", "Lcom/qonversion/android/sdk/internal/logger/Logger;", "(Lcom/qonversion/android/sdk/internal/billing/BillingClientHolder;Lcom/qonversion/android/sdk/internal/logger/Logger;)V", "productDetails", "", "", "acknowledge", "", "purchaseToken", "consume", "getStoreData", "storeId", "getStoreProductType", "onFailed", "Lkotlin/Function1;", "Lcom/qonversion/android/sdk/internal/billing/BillingError;", "Lkotlin/ParameterName;", MediationMetaData.KEY_NAME, MRAIDPresenter.ERROR, "onSuccess", "Lcom/qonversion/android/sdk/internal/dto/QStoreProductType;", "type", "handlePurchasesQueryError", "billingResult", "Lcom/android/billingclient/api/BillingResult;", "purchaseType", "onQueryFailed", "launchBillingFlow", "activity", "Landroid/app/Activity;", "params", "Lcom/android/billingclient/api/BillingFlowParams;", "loadProducts", "productIds", "", "onCompleted", "logProductDetails", "productDetailsList", "unfetchedProductList", "Lcom/android/billingclient/api/UnfetchedProduct;", "makePurchase", "product", "Lcom/qonversion/android/sdk/dto/products/QProduct;", "offerId", "applyOffer", "", "updatePurchaseInfo", "Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;", "(Landroid/app/Activity;Lcom/qonversion/android/sdk/dto/products/QProduct;Ljava/lang/String;Ljava/lang/Boolean;Lcom/qonversion/android/sdk/internal/billing/UpdatePurchaseInfo;Lkotlin/jvm/functions/Function1;)V", BillingClientBridge.QUERY_PRODUCT_DETAILS_ASYNC_METHOD, "productType", "queryPurchaseForProduct", "Lkotlin/Function2;", "Lcom/android/billingclient/api/Purchase;", "queryPurchases", "purchases", "resolveInAppOfferToken", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution;", "storeDetails", "Lcom/qonversion/android/sdk/dto/products/QProductStoreDetails;", "resolveOfferToken", "(Lcom/qonversion/android/sdk/dto/products/QProduct;Lcom/qonversion/android/sdk/dto/products/QProductStoreDetails;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution;", "withStoreDataLoaded", "storeIds", "onReady", "Lkotlin/Function0;", "Lcom/android/billingclient/api/BillingFlowParams$ProductDetailsParams$Builder;", "offerToken", "setSubscriptionUpdateParams", "Lcom/android/billingclient/api/BillingFlowParams$Builder;", "info", "OfferTokenResolution", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBillingClientWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,408:1\n1549#2:409\n1620#2,3:410\n819#2:413\n847#2,2:414\n1549#2:416\n1620#2,3:417\n1855#2,2:421\n1855#2,2:423\n1#3:420\n*S KotlinDebug\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper\n*L\n34#1:409\n34#1:410,3\n36#1:413\n36#1:414,2\n293#1:416\n293#1:417,3\n332#1:421,2\n338#1:423,2\n*E\n"})
public final class BillingClientWrapper implements IBillingClientWrapper<ProductStoreId, ProductDetails> {

    @NotNull
    private final BillingClientHolder billingClientHolder;

    @NotNull
    private final Logger logger;

    @NotNull
    private Map<String, ProductDetails> productDetails;

    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution;", "", "()V", "Failure", "Success", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution$Failure;", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution$Success;", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static abstract class OfferTokenResolution {

        /* JADX INFO: compiled from: BillingClientWrapper.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution$Failure;", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Failure extends OfferTokenResolution {

            @NotNull
            private final String message;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull String message) {
                super(null);
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = failure.message;
                }
                return failure.copy(str);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            @NotNull
            public final Failure copy(@NotNull String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Failure(message);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.areEqual(this.message, ((Failure) other).message);
            }

            @NotNull
            public final String getMessage() {
                return this.message;
            }

            public int hashCode() {
                return this.message.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(message=" + this.message + ")";
            }
        }

        /* JADX INFO: compiled from: BillingClientWrapper.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution$Success;", "Lcom/qonversion/android/sdk/internal/billing/BillingClientWrapper$OfferTokenResolution;", "offerToken", "", "(Ljava/lang/String;)V", "getOfferToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final /* data */ class Success extends OfferTokenResolution {

            @Nullable
            private final String offerToken;

            public Success(@Nullable String str) {
                super(null);
                this.offerToken = str;
            }

            public static /* synthetic */ Success copy$default(Success success, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = success.offerToken;
                }
                return success.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getOfferToken() {
                return this.offerToken;
            }

            @NotNull
            public final Success copy(@Nullable String offerToken) {
                return new Success(offerToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.offerToken, ((Success) other).offerToken);
            }

            @Nullable
            public final String getOfferToken() {
                return this.offerToken;
            }

            public int hashCode() {
                String str = this.offerToken;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(offerToken=" + this.offerToken + ")";
            }
        }

        public /* synthetic */ OfferTokenResolution(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private OfferTokenResolution() {
        }
    }

    /* JADX INFO: renamed from: com.qonversion.android.sdk.internal.billing.BillingClientWrapper$acknowledge$1, reason: invalid class name */
    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/BillingClient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1<BillingClient, Unit> {
        final /* synthetic */ AcknowledgePurchaseParams $params;
        final /* synthetic */ String $purchaseToken;
        final /* synthetic */ BillingClientWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AcknowledgePurchaseParams acknowledgePurchaseParams, String str, BillingClientWrapper billingClientWrapper) {
            super(1);
            this.$params = acknowledgePurchaseParams;
            this.$purchaseToken = str;
            this.this$0 = billingClientWrapper;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(String purchaseToken, BillingClientWrapper this$0, BillingResult billingResult) {
            Intrinsics.checkNotNullParameter(purchaseToken, "$purchaseToken");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
            if (UtilsKt.isOk(billingResult)) {
                return;
            }
            String str = "Failed to acknowledge purchase with token " + purchaseToken + " " + UtilsKt.getDescription(billingResult);
            this$0.logger.debug("acknowledge() -> " + str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
            invoke2(billingClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull BillingClient withReadyClient) {
            Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
            AcknowledgePurchaseParams acknowledgePurchaseParams = this.$params;
            final String str = this.$purchaseToken;
            final BillingClientWrapper billingClientWrapper = this.this$0;
            withReadyClient.acknowledgePurchase(acknowledgePurchaseParams, new AcknowledgePurchaseResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.b
                public final void onAcknowledgePurchaseResponse(BillingResult billingResult) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$0(str, billingClientWrapper, billingResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qonversion.android.sdk.internal.billing.BillingClientWrapper$consume$1, reason: invalid class name */
    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/BillingClient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1<BillingClient, Unit> {
        final /* synthetic */ ConsumeParams $params;
        final /* synthetic */ BillingClientWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ConsumeParams consumeParams, BillingClientWrapper billingClientWrapper) {
            super(1);
            this.$params = consumeParams;
            this.this$0 = billingClientWrapper;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(BillingClientWrapper this$0, BillingResult billingResult, String purchaseToken) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
            Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
            if (UtilsKt.isOk(billingResult)) {
                return;
            }
            String str = "Failed to consume purchase with token " + purchaseToken + " " + UtilsKt.getDescription(billingResult);
            this$0.logger.debug("consume() -> " + str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
            invoke2(billingClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull BillingClient withReadyClient) {
            Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
            ConsumeParams consumeParams = this.$params;
            final BillingClientWrapper billingClientWrapper = this.this$0;
            withReadyClient.consumeAsync(consumeParams, new ConsumeResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.c
                public final void onConsumeResponse(BillingResult billingResult, String str) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$0(billingClientWrapper, billingResult, str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qonversion.android.sdk.internal.billing.BillingClientWrapper$queryProductDetailsAsync$1, reason: invalid class name */
    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/BillingClient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements Function1<BillingClient, Unit> {
        final /* synthetic */ Function1<List<ProductDetails>, Unit> $onCompleted;
        final /* synthetic */ Function1<BillingError, Unit> $onFailed;
        final /* synthetic */ QueryProductDetailsParams $params;
        final /* synthetic */ List<String> $productIds;
        final /* synthetic */ BillingClientWrapper this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(QueryProductDetailsParams queryProductDetailsParams, BillingClientWrapper billingClientWrapper, List<String> list, Function1<? super List<ProductDetails>, Unit> function1, Function1<? super BillingError, Unit> function2) {
            super(1);
            this.$params = queryProductDetailsParams;
            this.this$0 = billingClientWrapper;
            this.$productIds = list;
            this.$onCompleted = function1;
            this.$onFailed = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(BillingClientWrapper this$0, List productIds, Function1 onCompleted, Function1 onFailed, BillingResult billingResult, QueryProductDetailsResult productDetailsResult) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(productIds, "$productIds");
            Intrinsics.checkNotNullParameter(onCompleted, "$onCompleted");
            Intrinsics.checkNotNullParameter(onFailed, "$onFailed");
            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
            Intrinsics.checkNotNullParameter(productDetailsResult, "productDetailsResult");
            if (!UtilsKt.isOk(billingResult)) {
                onFailed.invoke(new BillingError(billingResult.getResponseCode(), "Failed to fetch products. " + UtilsKt.getDescription(billingResult)));
                return;
            }
            List productDetailsList = productDetailsResult.getProductDetailsList();
            Intrinsics.checkNotNullExpressionValue(productDetailsList, "getProductDetailsList(...)");
            List unfetchedProductList = productDetailsResult.getUnfetchedProductList();
            Intrinsics.checkNotNullExpressionValue(unfetchedProductList, "getUnfetchedProductList(...)");
            this$0.logProductDetails(productDetailsList, unfetchedProductList, productIds);
            List productDetailsList2 = productDetailsResult.getProductDetailsList();
            Intrinsics.checkNotNullExpressionValue(productDetailsList2, "getProductDetailsList(...)");
            onCompleted.invoke(productDetailsList2);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
            invoke2(billingClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull BillingClient withReadyClient) {
            Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
            QueryProductDetailsParams queryProductDetailsParams = this.$params;
            final BillingClientWrapper billingClientWrapper = this.this$0;
            final List<String> list = this.$productIds;
            final Function1<List<ProductDetails>, Unit> function1 = this.$onCompleted;
            final Function1<BillingError, Unit> function2 = this.$onFailed;
            withReadyClient.queryProductDetailsAsync(queryProductDetailsParams, new ProductDetailsResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.d
                public final void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$0(billingClientWrapper, list, function1, function2, billingResult, queryProductDetailsResult);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qonversion.android.sdk.internal.billing.BillingClientWrapper$queryPurchaseForProduct$1, reason: invalid class name */
    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/BillingClient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBillingClientWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper$queryPurchaseForProduct$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n288#2,2:409\n*S KotlinDebug\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper$queryPurchaseForProduct$1\n*L\n118#1:409,2\n*E\n"})
    public static final class AnonymousClass1 extends Lambda implements Function1<BillingClient, Unit> {
        final /* synthetic */ Function2<BillingResult, Purchase, Unit> $onCompleted;
        final /* synthetic */ String $productType;
        final /* synthetic */ QProductStoreDetails $storeDetails;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(QProductStoreDetails qProductStoreDetails, String str, Function2<? super BillingResult, ? super Purchase, Unit> function2) {
            super(1);
            this.$storeDetails = qProductStoreDetails;
            this.$productType = str;
            this.$onCompleted = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$1(Function2 onCompleted, QProductStoreDetails storeDetails, BillingResult billingResult, List purchasesList) {
            Intrinsics.checkNotNullParameter(onCompleted, "$onCompleted");
            Intrinsics.checkNotNullParameter(storeDetails, "$storeDetails");
            Intrinsics.checkNotNullParameter(billingResult, "billingResult");
            Intrinsics.checkNotNullParameter(purchasesList, "purchasesList");
            for (Object obj : purchasesList) {
                Purchase purchase = (Purchase) obj;
                String productId = storeDetails.getProductId();
                Intrinsics.checkNotNull(purchase);
                if (Intrinsics.areEqual(productId, UtilsKt.getProductId(purchase))) {
                    onCompleted.invoke(billingResult, obj);
                }
            }
            obj = null;
            onCompleted.invoke(billingResult, obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
            invoke2(billingClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull BillingClient withReadyClient) {
            Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
            BillingClientWrapper.this.logger.debug("queryPurchaseHistoryForProduct() -> Querying purchase history for " + this.$storeDetails.getProductId() + " with type " + this.$productType);
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType(this.$productType).build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            final Function2<BillingResult, Purchase, Unit> function2 = this.$onCompleted;
            final QProductStoreDetails qProductStoreDetails = this.$storeDetails;
            withReadyClient.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.e
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$1(function2, qProductStoreDetails, billingResult, list);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.qonversion.android.sdk.internal.billing.BillingClientWrapper$queryPurchases$1, reason: invalid class name */
    /* JADX INFO: compiled from: BillingClientWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "", "Lcom/android/billingclient/api/BillingClient;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nBillingClientWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper$queryPurchases$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,408:1\n1#2:409\n1855#3,2:410\n*S KotlinDebug\n*F\n+ 1 BillingClientWrapper.kt\ncom/qonversion/android/sdk/internal/billing/BillingClientWrapper$queryPurchases$1\n*L\n152#1:410,2\n*E\n"})
    public static final class AnonymousClass1 extends Lambda implements Function1<BillingClient, Unit> {
        final /* synthetic */ Function1<List<? extends Purchase>, Unit> $onCompleted;
        final /* synthetic */ Function1<BillingError, Unit> $onFailed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super BillingError, Unit> function1, Function1<? super List<? extends Purchase>, Unit> function2) {
            super(1);
            this.$onFailed = function1;
            this.$onCompleted = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$3(final BillingClientWrapper this$0, final Function1 onFailed, BillingClient this_withReadyClient, final Function1 onCompleted, final BillingResult subsResult, final List activeSubs) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(onFailed, "$onFailed");
            Intrinsics.checkNotNullParameter(this_withReadyClient, "$this_withReadyClient");
            Intrinsics.checkNotNullParameter(onCompleted, "$onCompleted");
            Intrinsics.checkNotNullParameter(subsResult, "subsResult");
            Intrinsics.checkNotNullParameter(activeSubs, "activeSubs");
            if (!UtilsKt.isOk(subsResult)) {
                this$0.handlePurchasesQueryError(subsResult, "subscription", onFailed);
                return;
            }
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType("inapp").build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            this_withReadyClient.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.g
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$3$lambda$2(this$0, subsResult, onFailed, activeSubs, onCompleted, billingResult, list);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$3$lambda$2(BillingClientWrapper this$0, BillingResult subsResult, Function1 onFailed, List activeSubs, Function1 onCompleted, BillingResult inAppsResult, List unconsumedInApp) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(subsResult, "$subsResult");
            Intrinsics.checkNotNullParameter(onFailed, "$onFailed");
            Intrinsics.checkNotNullParameter(activeSubs, "$activeSubs");
            Intrinsics.checkNotNullParameter(onCompleted, "$onCompleted");
            Intrinsics.checkNotNullParameter(inAppsResult, "inAppsResult");
            Intrinsics.checkNotNullParameter(unconsumedInApp, "unconsumedInApp");
            if (!UtilsKt.isOk(inAppsResult)) {
                this$0.handlePurchasesQueryError(subsResult, "in-app", onFailed);
                return;
            }
            List<Purchase> listPlus = CollectionsKt.plus((Collection) activeSubs, (Iterable) unconsumedInApp);
            onCompleted.invoke(listPlus);
            Unit unit = null;
            if (listPlus.isEmpty()) {
                listPlus = null;
            }
            if (listPlus != null) {
                for (Purchase purchase : listPlus) {
                    Logger logger = this$0.logger;
                    Intrinsics.checkNotNull(purchase);
                    logger.debug("queryPurchases() -> purchases cache is retrieved " + UtilsKt.getDescription(purchase));
                }
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                this$0.logger.release("queryPurchases() -> purchases cache is empty.");
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
            invoke2(billingClient);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull final BillingClient withReadyClient) {
            Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
            QueryPurchasesParams queryPurchasesParamsBuild = QueryPurchasesParams.newBuilder().setProductType("subs").build();
            Intrinsics.checkNotNullExpressionValue(queryPurchasesParamsBuild, "build(...)");
            final BillingClientWrapper billingClientWrapper = BillingClientWrapper.this;
            final Function1<BillingError, Unit> function1 = this.$onFailed;
            final Function1<List<? extends Purchase>, Unit> function2 = this.$onCompleted;
            withReadyClient.queryPurchasesAsync(queryPurchasesParamsBuild, new PurchasesResponseListener() { // from class: com.qonversion.android.sdk.internal.billing.f
                public final void onQueryPurchasesResponse(BillingResult billingResult, List list) {
                    BillingClientWrapper.AnonymousClass1.invoke$lambda$3(billingClientWrapper, function1, withReadyClient, function2, billingResult, list);
                }
            });
        }
    }

    public BillingClientWrapper(@NotNull BillingClientHolder billingClientHolder, @NotNull Logger logger) {
        Intrinsics.checkNotNullParameter(billingClientHolder, "billingClientHolder");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.billingClientHolder = billingClientHolder;
        this.logger = logger;
        this.productDetails = MapsKt.emptyMap();
    }

    private final BillingFlowParams.ProductDetailsParams.Builder applyOffer(BillingFlowParams.ProductDetailsParams.Builder builder, String str) {
        if (str != null) {
            builder.setOfferToken(str);
        }
        return builder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handlePurchasesQueryError(BillingResult billingResult, String purchaseType, Function1<? super BillingError, Unit> onQueryFailed) {
        String str = "Failed to query " + purchaseType + " purchases from cache: " + UtilsKt.getDescription(billingResult);
        onQueryFailed.invoke(new BillingError(billingResult.getResponseCode(), str));
        this.logger.error("queryPurchases() -> " + str);
    }

    @UiThread
    private final void launchBillingFlow(final Activity activity, final BillingFlowParams params) {
        this.billingClientHolder.withReadyClient(new Function1<BillingClient, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.BillingClientWrapper.launchBillingFlow.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BillingClient billingClient) {
                invoke2(billingClient);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull BillingClient withReadyClient) {
                Intrinsics.checkNotNullParameter(withReadyClient, "$this$withReadyClient");
                BillingResult billingResultLaunchBillingFlow = withReadyClient.launchBillingFlow(activity, params);
                Intrinsics.checkNotNull(billingResultLaunchBillingFlow);
                if (UtilsKt.isOk(billingResultLaunchBillingFlow)) {
                    billingResultLaunchBillingFlow = null;
                }
                if (billingResultLaunchBillingFlow != null) {
                    this.logger.error("launchBillingFlow() -> Failed to launch billing flow. " + UtilsKt.getDescription(billingResultLaunchBillingFlow));
                }
            }
        });
    }

    private final void loadProducts(final List<String> productIds, final Function1<? super BillingError, Unit> onFailed, final Function1<? super List<ProductDetails>, Unit> onCompleted) {
        queryProductDetailsAsync("subs", productIds, onFailed, new Function1<List<? extends ProductDetails>, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.BillingClientWrapper.loadProducts.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends ProductDetails> list) {
                invoke2((List<ProductDetails>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull final List<ProductDetails> subscriptionProductDetails) {
                Intrinsics.checkNotNullParameter(subscriptionProductDetails, "subscriptionProductDetails");
                List<ProductDetails> list = subscriptionProductDetails;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ProductDetails) it.next()).getProductId());
                }
                List listMinus = CollectionsKt.minus((Iterable) productIds, (Iterable) CollectionsKt.toSet(arrayList));
                if (listMinus.isEmpty()) {
                    onCompleted.invoke(subscriptionProductDetails);
                    return;
                }
                BillingClientWrapper billingClientWrapper = this;
                Function1<BillingError, Unit> function1 = onFailed;
                final Function1<List<ProductDetails>, Unit> function2 = onCompleted;
                billingClientWrapper.queryProductDetailsAsync("inapp", listMinus, function1, new Function1<List<? extends ProductDetails>, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.BillingClientWrapper.loadProducts.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<? extends ProductDetails> list2) {
                        invoke2((List<ProductDetails>) list2);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull List<ProductDetails> inAppProductDetails) {
                        Intrinsics.checkNotNullParameter(inAppProductDetails, "inAppProductDetails");
                        function2.invoke(CollectionsKt.plus((Collection) subscriptionProductDetails, (Iterable) inAppProductDetails));
                    }
                });
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logProductDetails(List<ProductDetails> productDetailsList, List<UnfetchedProduct> unfetchedProductList, List<String> productIds) {
        Unit unit;
        if (productDetailsList.isEmpty()) {
            productDetailsList = null;
        }
        if (productDetailsList != null) {
            for (ProductDetails productDetails : productDetailsList) {
                this.logger.debug("queryProductDetailsAsync() -> " + productDetails);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.logger.warn("queryProductDetailsAsync() -> ProductDetails list for " + productIds + " is empty.");
        }
        if (unfetchedProductList.isEmpty()) {
            unfetchedProductList = null;
        }
        if (unfetchedProductList != null) {
            for (UnfetchedProduct unfetchedProduct : unfetchedProductList) {
                this.logger.warn("queryProductDetailsAsync() -> Unfetched product: " + unfetchedProduct);
            }
        }
    }

    private static final void makePurchase$fireError(Function1<? super BillingError, Unit> function1, String str) {
        function1.invoke(new BillingError(4, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void queryProductDetailsAsync(String productType, List<String> productIds, Function1<? super BillingError, Unit> onFailed, Function1<? super List<ProductDetails>, Unit> onCompleted) {
        List<String> list = productIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(QueryProductDetailsParams.Product.newBuilder().setProductId((String) it.next()).setProductType(productType).build());
        }
        QueryProductDetailsParams queryProductDetailsParamsBuild = QueryProductDetailsParams.newBuilder().setProductList(arrayList).build();
        Intrinsics.checkNotNullExpressionValue(queryProductDetailsParamsBuild, "build(...)");
        this.billingClientHolder.withReadyClient(new AnonymousClass1(queryProductDetailsParamsBuild, this, productIds, onCompleted, onFailed));
    }

    private final OfferTokenResolution resolveInAppOfferToken(QProduct product, QProductStoreDetails storeDetails) {
        String offerToken;
        if (storeDetails.getPurchaseOptionId() == null) {
            return new OfferTokenResolution.Success(null);
        }
        if (!storeDetails.getIsInAppPurchaseOptionResolved()) {
            this.logger.warn("makePurchase() -> Purchase option " + storeDetails.getPurchaseOptionId() + " not found for Qonversion product " + product.getQonversionId() + "; falling back to the default one-time offer");
            QProductInAppDetails inAppOfferDetails = storeDetails.getInAppOfferDetails();
            return new OfferTokenResolution.Success(inAppOfferDetails != null ? inAppOfferDetails.getOfferToken() : null);
        }
        QProductInAppDetails inAppOfferDetails2 = storeDetails.getInAppOfferDetails();
        if (inAppOfferDetails2 != null && (offerToken = inAppOfferDetails2.getOfferToken()) != null) {
            return new OfferTokenResolution.Success(offerToken);
        }
        return new OfferTokenResolution.Failure("Purchase option " + storeDetails.getPurchaseOptionId() + " for Qonversion product " + product.getQonversionId() + " has no offer token");
    }

    private final OfferTokenResolution resolveOfferToken(QProduct product, QProductStoreDetails storeDetails, String offerId, Boolean applyOffer) {
        OfferTokenResolution.Failure failure;
        String offerToken;
        String offerToken2;
        String offerToken3;
        if (storeDetails.getIsInApp()) {
            return resolveInAppOfferToken(product, storeDetails);
        }
        if (Intrinsics.areEqual(applyOffer, Boolean.FALSE)) {
            QProductOfferDetails basePlanSubscriptionOfferDetails = storeDetails.getBasePlanSubscriptionOfferDetails();
            if (basePlanSubscriptionOfferDetails != null && (offerToken3 = basePlanSubscriptionOfferDetails.getOfferToken()) != null) {
                return new OfferTokenResolution.Success(offerToken3);
            }
            failure = new OfferTokenResolution.Failure("Failed to find base plan offer for Qonversion product " + product.getQonversionId());
        } else if (offerId == null || offerId.length() <= 0) {
            QProductOfferDetails defaultSubscriptionOfferDetails = storeDetails.getDefaultSubscriptionOfferDetails();
            if (defaultSubscriptionOfferDetails != null && (offerToken = defaultSubscriptionOfferDetails.getOfferToken()) != null) {
                return new OfferTokenResolution.Success(offerToken);
            }
            failure = new OfferTokenResolution.Failure("No offer found for purchasing Qonversion subscription product " + product.getQonversionId());
        } else {
            QProductOfferDetails qProductOfferDetailsFindOffer = storeDetails.findOffer(offerId);
            if (qProductOfferDetailsFindOffer != null && (offerToken2 = qProductOfferDetailsFindOffer.getOfferToken()) != null) {
                return new OfferTokenResolution.Success(offerToken2);
            }
            failure = new OfferTokenResolution.Failure("Failed to find offer " + offerId + " for Qonversion product " + product.getQonversionId());
        }
        return failure;
    }

    private final BillingFlowParams.Builder setSubscriptionUpdateParams(BillingFlowParams.Builder builder, UpdatePurchaseInfo updatePurchaseInfo) {
        if (updatePurchaseInfo != null) {
            BillingFlowParams.SubscriptionUpdateParams.Builder builderNewBuilder = BillingFlowParams.SubscriptionUpdateParams.newBuilder();
            Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder(...)");
            builderNewBuilder.setOldPurchaseToken(updatePurchaseInfo.getPurchaseToken());
            QPurchaseUpdatePolicy updatePolicy = updatePurchaseInfo.getUpdatePolicy();
            if (updatePolicy != null) {
                builderNewBuilder.setSubscriptionReplacementMode(updatePolicy.toReplacementMode$sdk_release());
            }
            BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParamsBuild = builderNewBuilder.build();
            Intrinsics.checkNotNullExpressionValue(subscriptionUpdateParamsBuild, "build(...)");
            builder.setSubscriptionUpdateParams(subscriptionUpdateParamsBuild);
        }
        return builder;
    }

    public static /* synthetic */ BillingFlowParams.Builder setSubscriptionUpdateParams$default(BillingClientWrapper billingClientWrapper, BillingFlowParams.Builder builder, UpdatePurchaseInfo updatePurchaseInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            updatePurchaseInfo = null;
        }
        return billingClientWrapper.setSubscriptionUpdateParams(builder, updatePurchaseInfo);
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void acknowledge(@NotNull String purchaseToken) {
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        AcknowledgePurchaseParams acknowledgePurchaseParamsBuild = AcknowledgePurchaseParams.newBuilder().setPurchaseToken(purchaseToken).build();
        Intrinsics.checkNotNullExpressionValue(acknowledgePurchaseParamsBuild, "build(...)");
        this.billingClientHolder.withReadyClient(new AnonymousClass1(acknowledgePurchaseParamsBuild, purchaseToken, this));
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void consume(@NotNull String purchaseToken) {
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        ConsumeParams consumeParamsBuild = ConsumeParams.newBuilder().setPurchaseToken(purchaseToken).build();
        Intrinsics.checkNotNullExpressionValue(consumeParamsBuild, "build(...)");
        this.billingClientHolder.withReadyClient(new AnonymousClass1(consumeParamsBuild, this));
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void getStoreProductType(@NotNull final String storeId, @NotNull final Function1<? super BillingError, Unit> onFailed, @NotNull final Function1<? super QStoreProductType, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        ProductDetails productDetails = this.productDetails.get(storeId);
        if (productDetails == null) {
            loadProducts(CollectionsKt.listOf(storeId), onFailed, new Function1<List<? extends ProductDetails>, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.BillingClientWrapper.getStoreProductType.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends ProductDetails> list) {
                    invoke2((List<ProductDetails>) list);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull List<ProductDetails> details) {
                    Intrinsics.checkNotNullParameter(details, "details");
                    ProductDetails productDetails2 = (ProductDetails) CollectionsKt.firstOrNull((List) details);
                    Unit unit = null;
                    if (productDetails2 != null) {
                        if (!Intrinsics.areEqual(productDetails2.getProductId(), storeId)) {
                            productDetails2 = null;
                        }
                        if (productDetails2 != null) {
                            Function1<QStoreProductType, Unit> function1 = onSuccess;
                            QStoreProductType.Companion companion = QStoreProductType.INSTANCE;
                            String productType = productDetails2.getProductType();
                            Intrinsics.checkNotNullExpressionValue(productType, "getProductType(...)");
                            function1.invoke(companion.fromProductType(productType));
                            unit = Unit.INSTANCE;
                        }
                    }
                    if (unit == null) {
                        onFailed.invoke(new BillingError(4, "Product not found"));
                    }
                }
            });
            return;
        }
        QStoreProductType.Companion companion = QStoreProductType.INSTANCE;
        String productType = productDetails.getProductType();
        Intrinsics.checkNotNullExpressionValue(productType, "getProductType(...)");
        onSuccess.invoke(companion.fromProductType(productType));
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void makePurchase(@NotNull Activity activity, @NotNull QProduct product, @Nullable String offerId, @Nullable Boolean applyOffer, @Nullable UpdatePurchaseInfo updatePurchaseInfo, @NotNull Function1<? super BillingError, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        QProductStoreDetails storeDetails = product.getStoreDetails();
        if (storeDetails == null) {
            onFailed.invoke(new BillingError(4, "Store details not found for purchase"));
            return;
        }
        this.logger.debug("makePurchase() -> Purchasing the product: " + storeDetails.getProductId());
        OfferTokenResolution offerTokenResolutionResolveOfferToken = resolveOfferToken(product, storeDetails, offerId, applyOffer);
        if (!(offerTokenResolutionResolveOfferToken instanceof OfferTokenResolution.Success)) {
            if (!(offerTokenResolutionResolveOfferToken instanceof OfferTokenResolution.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            makePurchase$fireError(onFailed, ((OfferTokenResolution.Failure) offerTokenResolutionResolveOfferToken).getMessage());
            return;
        }
        String offerToken = ((OfferTokenResolution.Success) offerTokenResolutionResolveOfferToken).getOfferToken();
        BillingFlowParams.ProductDetailsParams.Builder productDetails = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(storeDetails.getOriginalProductDetails());
        Intrinsics.checkNotNullExpressionValue(productDetails, "setProductDetails(...)");
        BillingFlowParams.ProductDetailsParams productDetailsParamsBuild = applyOffer(productDetails, offerToken).build();
        Intrinsics.checkNotNullExpressionValue(productDetailsParamsBuild, "build(...)");
        BillingFlowParams.Builder productDetailsParamsList = BillingFlowParams.newBuilder().setProductDetailsParamsList(CollectionsKt.listOf(productDetailsParamsBuild));
        Intrinsics.checkNotNullExpressionValue(productDetailsParamsList, "setProductDetailsParamsList(...)");
        BillingFlowParams billingFlowParamsBuild = setSubscriptionUpdateParams(productDetailsParamsList, updatePurchaseInfo).build();
        Intrinsics.checkNotNullExpressionValue(billingFlowParamsBuild, "build(...)");
        launchBillingFlow(activity, billingFlowParamsBuild);
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void queryPurchaseForProduct(@NotNull QProduct product, @NotNull Function2<? super BillingResult, ? super Purchase, Unit> onCompleted) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(onCompleted, "onCompleted");
        QProductStoreDetails storeDetails = product.getStoreDetails();
        if (storeDetails == null) {
            return;
        }
        String productType = storeDetails.getOriginalProductDetails().getProductType();
        Intrinsics.checkNotNullExpressionValue(productType, "getProductType(...)");
        this.billingClientHolder.withReadyClient(new AnonymousClass1(storeDetails, productType, onCompleted));
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void queryPurchases(@NotNull Function1<? super BillingError, Unit> onFailed, @NotNull Function1<? super List<? extends Purchase>, Unit> onCompleted) {
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onCompleted, "onCompleted");
        this.billingClientHolder.withReadyClient(new AnonymousClass1(onFailed, onCompleted));
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    public void withStoreDataLoaded(@NotNull List<? extends ProductStoreId> storeIds, @NotNull Function1<? super BillingError, Unit> onFailed, @NotNull final Function0<Unit> onReady) {
        Intrinsics.checkNotNullParameter(storeIds, "storeIds");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onReady, "onReady");
        List<? extends ProductStoreId> list = storeIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ProductStoreId) it.next()).getProductId());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (!this.productDetails.containsKey((String) obj)) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            onReady.invoke();
        } else {
            loadProducts(arrayList2, onFailed, new Function1<List<? extends ProductDetails>, Unit>() { // from class: com.qonversion.android.sdk.internal.billing.BillingClientWrapper.withStoreDataLoaded.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends ProductDetails> list2) {
                    invoke2((List<ProductDetails>) list2);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull List<ProductDetails> details) {
                    Intrinsics.checkNotNullParameter(details, "details");
                    List<ProductDetails> list2 = details;
                    LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list2, 10)), 16));
                    for (Object obj2 : list2) {
                        linkedHashMap.put(((ProductDetails) obj2).getProductId(), obj2);
                    }
                    BillingClientWrapper billingClientWrapper = BillingClientWrapper.this;
                    billingClientWrapper.productDetails = MapsKt.plus(billingClientWrapper.productDetails, MapsKt.toMutableMap(linkedHashMap));
                    onReady.invoke();
                }
            });
        }
    }

    @Override // com.qonversion.android.sdk.internal.billing.IBillingClientWrapper
    @Nullable
    public ProductDetails getStoreData(@NotNull ProductStoreId storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        return this.productDetails.get(storeId.getProductId());
    }
}
