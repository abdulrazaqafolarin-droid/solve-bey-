package com.mathsolvenow.panda.ui.vip;

import com.blankj.utilcode.util.StringUtils;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.app.manager.SpPaymentManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: VipPurchasedActivity.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.vip.VipPurchasedActivity$doCancel$1", f = "VipPurchasedActivity.kt", i = {}, l = {67, 68}, m = "invokeSuspend", n = {}, s = {})
public final class VipPurchasedActivity$doCancel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $expiresTimestamp;
    final /* synthetic */ String $subscriptionId;
    int label;
    final /* synthetic */ VipPurchasedActivity this$0;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.vip.VipPurchasedActivity$doCancel$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: VipPurchasedActivity.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.vip.VipPurchasedActivity$doCancel$1$1", f = "VipPurchasedActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $expiresTimestamp;
        final /* synthetic */ String $subscriptionId;
        final /* synthetic */ boolean $success;
        int label;
        final /* synthetic */ VipPurchasedActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VipPurchasedActivity vipPurchasedActivity, boolean z, String str, long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = vipPurchasedActivity;
            this.$success = z;
            this.$subscriptionId = str;
            this.$expiresTimestamp = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$success, this.$subscriptionId, this.$expiresTimestamp, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.dismissLoading();
            if (this.$success) {
                this.this$0.E(FirebaseEvent.SP_Subscription_Cancel_Success, this.$subscriptionId, this.$expiresTimestamp);
                this.this$0.A();
                this.this$0.J(this.$subscriptionId, this.$expiresTimestamp);
            } else {
                this.this$0.E(FirebaseEvent.SP_Subscription_Cancel_Fail, this.$subscriptionId, this.$expiresTimestamp);
                ToastUtils.showShort(StringUtils.getString(R.string.sp_cancel_failed), new Object[0]);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipPurchasedActivity$doCancel$1(String str, VipPurchasedActivity vipPurchasedActivity, long j, Continuation<? super VipPurchasedActivity$doCancel$1> continuation) {
        super(2, continuation);
        this.$subscriptionId = str;
        this.this$0 = vipPurchasedActivity;
        this.$expiresTimestamp = j;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipPurchasedActivity$doCancel$1(this.$subscriptionId, this.this$0, this.$expiresTimestamp, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SpPaymentManager spPaymentManager = SpPaymentManager.INSTANCE;
        String str = this.$subscriptionId;
        this.label = 1;
        obj = spPaymentManager.cancelSubscription(str, "vip_purchased_page", this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        MainCoroutineDispatcher main = Dispatchers.getMain();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, zBooleanValue, this.$subscriptionId, this.$expiresTimestamp, null);
        this.label = 2;
        if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
