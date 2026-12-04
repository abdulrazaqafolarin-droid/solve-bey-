package com.mathsolvenow.panda.ui.vip;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleDestroyedException;
import androidx.lifecycle.WithLifecycleStateKt;
import com.blankj.utilcode.util.ToastUtils;
import com.mathsolvenow.panda.R;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: compiled from: VipBuyFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.vip.VipBuyFragment$createObserver$3$1", f = "VipBuyFragment.kt", i = {}, l = {563}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nVipBuyFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VipBuyFragment.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyFragment$createObserver$3$1\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,553:1\n84#2,2:554\n154#2,8:556\n87#2:564\n*S KotlinDebug\n*F\n+ 1 VipBuyFragment.kt\ncom/mathsolvenow/panda/ui/vip/VipBuyFragment$createObserver$3$1\n*L\n124#1:554,2\n124#1:556,8\n124#1:564\n*E\n"})
public final class VipBuyFragment$createObserver$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $outcome;
    int label;
    final /* synthetic */ VipBuyFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipBuyFragment$createObserver$3$1(VipBuyFragment vipBuyFragment, String str, Continuation<? super VipBuyFragment$createObserver$3$1> continuation) {
        super(2, continuation);
        this.this$0 = vipBuyFragment;
        this.$outcome = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipBuyFragment$createObserver$3$1(this.this$0, this.$outcome, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: androidx.lifecycle.LifecycleDestroyedException */
    /* JADX WARN: Code duplicated, block: B:30:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00ad A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws LifecycleDestroyedException {
        Function0<Unit> function0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lifecycle lifecycle = this.this$0.getViewLifecycleOwner().getLifecycle();
            final VipBuyFragment vipBuyFragment = this.this$0;
            final String str = this.$outcome;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            MainCoroutineDispatcher immediate = Dispatchers.getMain().getImmediate();
            boolean zIsDispatchNeeded = immediate.isDispatchNeeded(getContext());
            if (zIsDispatchNeeded) {
                function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.vip.VipBuyFragment$createObserver$3$1$invokeSuspend$$inlined$withResumed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    public final Unit invoke() {
                        if (Intrinsics.areEqual(((VipBuyViewModel) vipBuyFragment.getMViewModel()).getPurchaseOutcome().getValue(), str)) {
                            ((VipBuyViewModel) vipBuyFragment.getMViewModel()).consumePurchaseOutcome();
                            VipBuyFragment.Host hostE = vipBuyFragment.E();
                            if (hostE != null) {
                                hostE.onPaymentResult(str);
                            }
                            if (Intrinsics.areEqual(str, "purchased")) {
                                VipBuyFragment.Host hostE2 = vipBuyFragment.E();
                                if (hostE2 != null) {
                                    hostE2.onPaywallClosed(true, false);
                                }
                            } else if (Intrinsics.areEqual(str, "failed")) {
                                ToastUtils.showLong(R.string.purchase_failed);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    if (Intrinsics.areEqual(((VipBuyViewModel) vipBuyFragment.getMViewModel()).getPurchaseOutcome().getValue(), str)) {
                        ((VipBuyViewModel) vipBuyFragment.getMViewModel()).consumePurchaseOutcome();
                        VipBuyFragment.Host hostE = vipBuyFragment.E();
                        if (hostE != null) {
                            hostE.onPaymentResult(str);
                        }
                        if (Intrinsics.areEqual(str, "purchased")) {
                            VipBuyFragment.Host hostE2 = vipBuyFragment.E();
                            if (hostE2 != null) {
                                hostE2.onPaywallClosed(true, false);
                            }
                        } else if (Intrinsics.areEqual(str, "failed")) {
                            ToastUtils.showLong(R.string.purchase_failed);
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } else {
                    function0 = new Function0<Unit>() { // from class: com.mathsolvenow.panda.ui.vip.VipBuyFragment$createObserver$3$1$invokeSuspend$$inlined$withResumed$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        public final Unit invoke() {
                            if (Intrinsics.areEqual(((VipBuyViewModel) vipBuyFragment.getMViewModel()).getPurchaseOutcome().getValue(), str)) {
                                ((VipBuyViewModel) vipBuyFragment.getMViewModel()).consumePurchaseOutcome();
                                VipBuyFragment.Host hostE3 = vipBuyFragment.E();
                                if (hostE3 != null) {
                                    hostE3.onPaymentResult(str);
                                }
                                if (Intrinsics.areEqual(str, "purchased")) {
                                    VipBuyFragment.Host hostE4 = vipBuyFragment.E();
                                    if (hostE4 != null) {
                                        hostE4.onPaywallClosed(true, false);
                                    }
                                } else if (Intrinsics.areEqual(str, "failed")) {
                                    ToastUtils.showLong(R.string.purchase_failed);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    this.label = 1;
                    if (WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(lifecycle, state, zIsDispatchNeeded, immediate, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
