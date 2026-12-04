package com.mathsolvenow.panda.ui.main.history;

import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.data.model.bean.QuestionBeanV2;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
import com.mathsolvenow.panda.data.repository.request.QuestionStatusApplyResult;
import com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: HistoryViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.main.history.HistoryViewModel$updateAnalyzingProblems$1$2$1$1", f = "HistoryViewModel.kt", i = {}, l = {53, 56}, m = "invokeSuspend", n = {}, s = {})
public final class HistoryViewModel$updateAnalyzingProblems$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ QuestionBeanV2 $it;
    int label;
    final /* synthetic */ HistoryViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryViewModel$updateAnalyzingProblems$1$2$1$1(HistoryViewModel historyViewModel, QuestionBeanV2 questionBeanV2, Continuation<? super HistoryViewModel$updateAnalyzingProblems$1$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = historyViewModel;
        this.$it = questionBeanV2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HistoryViewModel$updateAnalyzingProblems$1$2$1$1(this.this$0, this.$it, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0059 A[Catch: Exception -> 0x0012, TRY_LEAVE, TryCatch #0 {Exception -> 0x0012, blocks: (B:6:0x000e, B:22:0x0051, B:24:0x0059, B:19:0x003f), top: B:29:0x0008 }] */
    public final Object invokeSuspend(Object obj) {
        QuestionStatusApplyResult questionStatusApplyResult;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                questionStatusApplyResult = (QuestionStatusApplyResult) obj;
                if (questionStatusApplyResult.getGraphSolved()) {
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Success, MapsKt.mapOf(TuplesKt.to("answerId", questionStatusApplyResult.getResultAnswerId())));
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SolveyRepository repository = this.this$0.getRepository();
            String questionId = this.$it.getQuestionId();
            this.label = 1;
            obj = repository.getByQuestionId(questionId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (solvedProblem != null) {
                QuestionBeanV2 questionBeanV2 = this.$it;
                QuestionStatusRepository questionStatusRepository = QuestionStatusRepository.INSTANCE;
                this.label = 2;
                obj = QuestionStatusRepository.applyStatusResult$default(questionStatusRepository, solvedProblem, questionBeanV2, null, 0, false, this, 28, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                questionStatusApplyResult = (QuestionStatusApplyResult) obj;
                if (questionStatusApplyResult.getGraphSolved()) {
                    FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.Solve_Graph_Success, MapsKt.mapOf(TuplesKt.to("answerId", questionStatusApplyResult.getResultAnswerId())));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
