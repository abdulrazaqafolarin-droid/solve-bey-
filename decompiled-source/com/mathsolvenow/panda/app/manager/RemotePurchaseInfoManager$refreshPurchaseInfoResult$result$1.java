package com.mathsolvenow.panda.app.manager;

import com.mathsolvenow.libbaseimpl.network.response.ApiResponse;
import com.mathsolvenow.panda.app.util.CacheUtil;
import com.mathsolvenow.panda.data.model.bean.PurchaseInfoV2;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.user.manager.UserManager;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: RemotePurchaseInfoManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/app/manager/PurchaseInfoRefreshResult;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1", f = "RemotePurchaseInfoManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super PurchaseInfoRefreshResult>, Object> {
    final /* synthetic */ PurchaseInfoV2 $data;
    final /* synthetic */ long $epoch;
    final /* synthetic */ ApiResponse<PurchaseInfoV2> $response;
    final /* synthetic */ String $uid;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1(ApiResponse<PurchaseInfoV2> apiResponse, PurchaseInfoV2 purchaseInfoV2, long j, String str, Continuation<? super RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1> continuation) {
        super(2, continuation);
        this.$response = apiResponse;
        this.$data = purchaseInfoV2;
        this.$epoch = j;
        this.$uid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RemotePurchaseInfoManager$refreshPurchaseInfoResult$result$1(this.$response, this.$data, this.$epoch, this.$uid, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        if (this.$response.getStatusCode() != 200 || this.$data == null) {
            return PurchaseInfoRefreshResult.Failed.INSTANCE;
        }
        if (RemotePurchaseInfoManager.generation.get() == this.$epoch) {
            PurchaseInfoAccountPolicy purchaseInfoAccountPolicy = PurchaseInfoAccountPolicy.INSTANCE;
            String str = this.$uid;
            UserManager userManager = UserManager.INSTANCE;
            IUserInfoProvider userInfo = userManager.getUserInfo();
            if (purchaseInfoAccountPolicy.canWrite(str, userInfo != null ? userInfo.getUserId() : null, userManager.isRealLoggedIn())) {
                SubscriptionInfo backendSubscriptionInfo = this.$data.toBackendSubscriptionInfo();
                CacheUtil.INSTANCE.setBackendSubscriptionInfo(backendSubscriptionInfo);
                RemotePurchaseInfoManager.INSTANCE.a();
                return new PurchaseInfoRefreshResult.Success(this.$uid, backendSubscriptionInfo, this.$data.getExamSubscribePlan() == 4);
            }
        }
        return PurchaseInfoRefreshResult.Skipped.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super PurchaseInfoRefreshResult> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
