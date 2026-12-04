package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.manager.QonversionSyncManager;
import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: QSViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.QSViewModel$initLoginEvent$1", f = "QSViewModel.kt", i = {}, l = {431}, m = "invokeSuspend", n = {}, s = {})
public final class QSViewModel$initLoginEvent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ QSViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QSViewModel$initLoginEvent$1(QSViewModel qSViewModel, Continuation<? super QSViewModel$initLoginEvent$1> continuation) {
        super(2, continuation);
        this.this$0 = qSViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new QSViewModel$initLoginEvent$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
            final QSViewModel qSViewModel = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.viewmodel.QSViewModel$initLoginEvent$1.1
                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    LogUtils.INSTANCE.debugInfo(qSViewModel.TAG, "监听登录事件，event:" + userEvent);
                    if (userEvent instanceof UserEvent.AnonymousLoginSuccess) {
                        RemotePurchaseInfoManager.INSTANCE.clearPurchaseInfo("AnonymousLoginSuccess");
                        qSViewModel.z();
                    } else if (userEvent instanceof UserEvent.LoginSuccess) {
                        RemotePurchaseInfoManager.INSTANCE.clearPurchaseInfo("LoginSuccess");
                        qSViewModel.z();
                    } else if (userEvent instanceof UserEvent.LoginSyncSuccess) {
                        QonversionSyncManager.updateLoginProperties$default(QonversionSyncManager.INSTANCE, false, 1, null);
                        QSViewModel.w(qSViewModel, "login_success", 0L, 2, null);
                    } else if (userEvent instanceof UserEvent.LogoutSuccess) {
                        QonversionSyncManager.INSTANCE.updateLoginProperties(true);
                        RemotePurchaseInfoManager.INSTANCE.clearPurchaseInfo("logout");
                    } else if (!(userEvent instanceof UserEvent.LoginFailure) && !(userEvent instanceof UserEvent.AnonymousSyncLoginSuccess)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (userEventFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
