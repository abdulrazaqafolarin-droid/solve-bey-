package com.mathsolvenow.panda.ui.appweb;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.user.manager.UserEvent;
import com.mathsolvenow.panda.user.manager.UserManager;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: AppWebFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.AppWebFragment$observeAccountAndMembership$1", f = "AppWebFragment.kt", i = {}, l = {439}, m = "invokeSuspend", n = {}, s = {})
public final class AppWebFragment$observeAccountAndMembership$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AppWebFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppWebFragment$observeAccountAndMembership$1(AppWebFragment appWebFragment, Continuation<? super AppWebFragment$observeAccountAndMembership$1> continuation) {
        super(2, continuation);
        this.this$0 = appWebFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppWebFragment$observeAccountAndMembership$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<UserEvent> userEventFlow = UserManager.INSTANCE.getUserEventFlow();
            final AppWebFragment appWebFragment = this.this$0;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.mathsolvenow.panda.ui.appweb.AppWebFragment$observeAccountAndMembership$1.1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(UserEvent userEvent, Continuation<? super Unit> continuation) {
                    if ((userEvent instanceof UserEvent.LogoutSuccess) || !appWebFragment.b0().isSessionValid()) {
                        LogUtils.INSTANCE.debugInfo("AppWebFragment", "account changed, close container");
                        appWebFragment.finish();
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
