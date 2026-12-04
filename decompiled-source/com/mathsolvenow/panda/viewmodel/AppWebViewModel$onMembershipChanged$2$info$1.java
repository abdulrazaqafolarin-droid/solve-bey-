package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.data.model.bean.SubscriptionInfo;
import com.mathsolvenow.panda.ui.appweb.AppWebSessionPolicy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AppWebViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/mathsolvenow/panda/data/model/bean/SubscriptionInfo;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppWebViewModel$onMembershipChanged$2$info$1", f = "AppWebViewModel.kt", i = {}, l = {314}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebViewModel$onMembershipChanged$2$info$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super SubscriptionInfo>, Object> {
    int label;
    final /* synthetic */ AppWebViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebViewModel$onMembershipChanged$2$info$1(AppWebViewModel appWebViewModel, Continuation<? super AppWebViewModel$onMembershipChanged$2$info$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebViewModel$onMembershipChanged$2$info$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
            String str = AppWebSessionPolicy.PROFILE_PREFIX + this.this$0.getDestination().getGateKey() + "_resume";
            this.label = 1;
            obj = remotePurchaseInfoManager.refreshPurchaseInfo(str, this);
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

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super SubscriptionInfo> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
