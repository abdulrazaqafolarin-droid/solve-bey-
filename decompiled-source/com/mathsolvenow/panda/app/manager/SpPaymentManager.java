package com.mathsolvenow.panda.app.manager;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.network.PurchaseInfoApiService;
import com.mathsolvenow.panda.app.network.PurchaseInfoApiServiceKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpPaymentManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\b\u0010\tJ \u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/mathsolvenow/panda/app/manager/SpPaymentManager;", "", "<init>", "()V", "", "subscriptionId", "reason", "", "cancelSubscription", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "reactivateSubscription", "Ljava/util/concurrent/atomic/AtomicBoolean;", "a", "Ljava/util/concurrent/atomic/AtomicBoolean;", "subscriptionCanceling", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "subscriptionReactivating", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpPaymentManager {

    @NotNull
    public static final SpPaymentManager INSTANCE = new SpPaymentManager();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean subscriptionCanceling = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean subscriptionReactivating = new AtomicBoolean(false);

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.SpPaymentManager$cancelSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpPaymentManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.SpPaymentManager", f = "SpPaymentManager.kt", i = {0, 0, 1}, l = {35, 41}, m = "cancelSubscription", n = {"subscriptionId", "reason", "reason"}, s = {"L$0", "L$1", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpPaymentManager.this.cancelSubscription(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.manager.SpPaymentManager$reactivateSubscription$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpPaymentManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.manager.SpPaymentManager", f = "SpPaymentManager.kt", i = {0, 0, 1}, l = {67, 73}, m = "reactivateSubscription", n = {"subscriptionId", "reason", "reason"}, s = {"L$0", "L$1", "L$0"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SpPaymentManager.this.reactivateSubscription(null, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object cancelSubscription(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSpCancelSubscription = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = true;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = (String) anonymousClass1.L$1;
                        str = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objSpCancelSubscription);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objSpCancelSubscription);
                    }
                    subscriptionCanceling.set(false);
                    return Boxing.boxBoolean(z);
                }
                ResultKt.throwOnFailure(objSpCancelSubscription);
                if (str.length() == 0) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "skip cancel subscription, subscriptionId empty, reason=" + str2);
                    return Boxing.boxBoolean(false);
                }
                if (!subscriptionCanceling.compareAndSet(false, true)) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "skip cancel subscription, request already running, reason=" + str2);
                    return Boxing.boxBoolean(false);
                }
                PurchaseInfoApiService purchaseInfoApiService = PurchaseInfoApiServiceKt.getPurchaseInfoApiService();
                Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("subscriptionId", str));
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = str2;
                anonymousClass1.label = 1;
                objSpCancelSubscription = purchaseInfoApiService.spCancelSubscription(mapMapOf, anonymousClass1);
                if (objSpCancelSubscription == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiResponse apiResponse = (ApiResponse) objSpCancelSubscription;
                if (apiResponse.getStatusCode() != 200) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "cancel subscription failed, statusCode=" + apiResponse.getStatusCode() + ", reason=" + str2);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    subscriptionCanceling.set(false);
                    return boolBoxBoolean;
                }
                LogUtils.INSTANCE.debugInfo("SpPaymentManager", "cancel subscription success, reason=" + str2 + ", subscriptionId=" + str);
                RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
                anonymousClass1.L$0 = str2;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (remotePurchaseInfoManager.refreshPurchaseInfo("sp_cancel", anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                subscriptionCanceling.set(false);
                return Boxing.boxBoolean(z);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SpPaymentManager", "cancel subscription exception, reason=" + str2 + ", message=" + e.getMessage());
                subscriptionCanceling.set(false);
                z = false;
            }
        } catch (Throwable th) {
            subscriptionCanceling.set(false);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object reactivateSubscription(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objSpReactivateSubscription = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        boolean z = true;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        str2 = (String) anonymousClass1.L$1;
                        str = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure(objSpReactivateSubscription);
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(objSpReactivateSubscription);
                    }
                    subscriptionReactivating.set(false);
                    return Boxing.boxBoolean(z);
                }
                ResultKt.throwOnFailure(objSpReactivateSubscription);
                if (str.length() == 0) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "skip reactivate subscription, subscriptionId empty, reason=" + str2);
                    return Boxing.boxBoolean(false);
                }
                if (!subscriptionReactivating.compareAndSet(false, true)) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "skip reactivate subscription, request already running, reason=" + str2);
                    return Boxing.boxBoolean(false);
                }
                PurchaseInfoApiService purchaseInfoApiService = PurchaseInfoApiServiceKt.getPurchaseInfoApiService();
                Map<String, Object> mapMapOf = MapsKt.mapOf(TuplesKt.to("subscriptionId", str));
                anonymousClass1.L$0 = str;
                anonymousClass1.L$1 = str2;
                anonymousClass1.label = 1;
                objSpReactivateSubscription = purchaseInfoApiService.spReactivateSubscription(mapMapOf, anonymousClass1);
                if (objSpReactivateSubscription == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ApiResponse apiResponse = (ApiResponse) objSpReactivateSubscription;
                if (apiResponse.getStatusCode() != 200) {
                    LogUtils.INSTANCE.debugInfo("SpPaymentManager", "reactivate subscription failed, statusCode=" + apiResponse.getStatusCode() + ", reason=" + str2);
                    Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                    subscriptionReactivating.set(false);
                    return boolBoxBoolean;
                }
                LogUtils.INSTANCE.debugInfo("SpPaymentManager", "reactivate subscription success, reason=" + str2 + ", subscriptionId=" + str);
                RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
                anonymousClass1.L$0 = str2;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 2;
                if (remotePurchaseInfoManager.refreshPurchaseInfo("sp_reactivate", anonymousClass1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                subscriptionReactivating.set(false);
                return Boxing.boxBoolean(z);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SpPaymentManager", "reactivate subscription exception, reason=" + str2 + ", message=" + e.getMessage());
                subscriptionReactivating.set(false);
                z = false;
            }
        } catch (Throwable th) {
            subscriptionReactivating.set(false);
            throw th;
        }
    }
}
