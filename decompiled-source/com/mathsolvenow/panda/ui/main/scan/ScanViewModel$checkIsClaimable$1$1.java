package com.mathsolvenow.panda.ui.main.scan;

import com.mathsolvenow.libbase.network.BaseResponse;
import com.mathsolvenow.panda.app.network.ApiService;
import com.mathsolvenow.panda.app.network.ApiServiceKt;
import com.mathsolvenow.panda.app.network.HeadInterceptorKt;
import com.mathsolvenow.panda.data.model.bean.ClaimableBean;
import com.mathsolvenow.panda.user.provider.IUserInfoProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ScanViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/libbase/network/BaseResponse;", "Lcom/mathsolvenow/panda/data/model/bean/ClaimableBean;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.scan.ScanViewModel$checkIsClaimable$1$1", f = "ScanViewModel.kt", i = {}, l = {20}, m = "invokeSuspend", n = {}, s = {})
public final class ScanViewModel$checkIsClaimable$1$1 extends SuspendLambda implements Function1<Continuation<? super BaseResponse<ClaimableBean>>, Object> {
    final /* synthetic */ IUserInfoProvider $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanViewModel$checkIsClaimable$1$1(IUserInfoProvider iUserInfoProvider, Continuation<? super ScanViewModel$checkIsClaimable$1$1> continuation) {
        super(1, continuation);
        this.$it = iUserInfoProvider;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ScanViewModel$checkIsClaimable$1$1(this.$it, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ApiService apiService = ApiServiceKt.getApiService();
            Map<String, Object> mapAddCommonParts = HeadInterceptorKt.addCommonParts(MapsKt.mapOf(TuplesKt.to("deviceId", this.$it.getUserId())));
            this.label = 1;
            obj = apiService.checkIsClaimable(mapAddCommonParts, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    public final Object invoke(Continuation<? super BaseResponse<ClaimableBean>> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
