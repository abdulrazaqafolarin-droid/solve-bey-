package com.mathsolvenow.panda.ui.detail;

import androidx.lifecycle.MutableLiveData;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyDetailViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.SolveyDetailViewModel$getSolveProblemByQuestionId$1$1", f = "SolveyDetailViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
public final class SolveyDetailViewModel$getSolveProblemByQuestionId$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $qid;
    Object L$0;
    int label;
    final /* synthetic */ SolveyDetailViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyDetailViewModel$getSolveProblemByQuestionId$1$1(SolveyDetailViewModel solveyDetailViewModel, String str, Continuation<? super SolveyDetailViewModel$getSolveProblemByQuestionId$1$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyDetailViewModel;
        this.$qid = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyDetailViewModel$getSolveProblemByQuestionId$1$1(this.this$0, this.$qid, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        MutableLiveData<SolvedProblem> mutableLiveData;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutableLiveData<SolvedProblem> solvedProblem = this.this$0.getSolvedProblem();
            SolveyRepository repository = this.this$0.getRepository();
            String str = this.$qid;
            this.L$0 = solvedProblem;
            this.label = 1;
            Object byQuestionId = repository.getByQuestionId(str, this);
            if (byQuestionId == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutableLiveData = solvedProblem;
            obj = byQuestionId;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableLiveData = (MutableLiveData) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        mutableLiveData.setValue(obj);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
