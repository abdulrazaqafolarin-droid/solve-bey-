package com.mathsolvenow.panda.app.gate;

import com.mathsolvenow.panda.app.manager.RemotePurchaseInfoManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: StudyAccessGate.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.gate.StudyAccessGate$refreshEntitlement$1$completed$1", f = "StudyAccessGate.kt", i = {}, l = {169}, m = "invokeSuspend", n = {}, s = {})
public final class StudyAccessGate$refreshEntitlement$1$completed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ StudyAccessGate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StudyAccessGate$refreshEntitlement$1$completed$1(StudyAccessGate studyAccessGate, Continuation<? super StudyAccessGate$refreshEntitlement$1$completed$1> continuation) {
        super(2, continuation);
        this.this$0 = studyAccessGate;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StudyAccessGate$refreshEntitlement$1$completed$1(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            RemotePurchaseInfoManager remotePurchaseInfoManager = RemotePurchaseInfoManager.INSTANCE;
            String str = "study_gate_" + this.this$0.entryKey;
            this.label = 1;
            if (remotePurchaseInfoManager.refreshPurchaseInfo(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Boxing.boxBoolean(true);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
