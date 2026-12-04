package com.mathsolvenow.panda.ui.examprep;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: ExamPrepHomeFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000b\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.examprep.ExamPrepHomeFragment$initView$6$2", f = "ExamPrepHomeFragment.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
public final class ExamPrepHomeFragment$initView$6$2 extends SuspendLambda implements Function1<Continuation<? super Boolean>, Object> {
    int label;
    final /* synthetic */ ExamPrepHomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExamPrepHomeFragment$initView$6$2(ExamPrepHomeFragment examPrepHomeFragment, Continuation<? super ExamPrepHomeFragment$initView$6$2> continuation) {
        super(1, continuation);
        this.this$0 = examPrepHomeFragment;
    }

    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new ExamPrepHomeFragment$initView$6$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ExamPrepHomeViewModel examPrepHomeViewModelD = this.this$0.D();
            ExamPrepViewModel examPrepViewModelE = this.this$0.E();
            this.label = 1;
            obj = examPrepHomeViewModelD.refreshAndAwait(examPrepViewModelE, this);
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

    public final Object invoke(Continuation<? super Boolean> continuation) {
        return create(continuation).invokeSuspend(Unit.INSTANCE);
    }
}
