package com.mathsolvenow.panda.ui.ocr.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.service.SolvedProblemStatus;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.data.repository.local.AnswerAttemptRepository;
import com.mathsolvenow.panda.data.repository.local.SolveyRepository;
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

/* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel$markQuestionResumingStatus$2", f = "OcrSolveBaseViewModel.kt", i = {}, l = {291, 292, 295}, m = "invokeSuspend", n = {}, s = {})
public final class OcrSolveBaseViewModel$markQuestionResumingStatus$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ OcrSolveBaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrSolveBaseViewModel$markQuestionResumingStatus$2(OcrSolveBaseViewModel ocrSolveBaseViewModel, String str, String str2, Continuation<? super OcrSolveBaseViewModel$markQuestionResumingStatus$2> continuation) {
        super(2, continuation);
        this.this$0 = ocrSolveBaseViewModel;
        this.$answerId = str;
        this.$questionId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OcrSolveBaseViewModel$markQuestionResumingStatus$2(this.this$0, this.$answerId, this.$questionId, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:7:0x0011, B:33:0x0084, B:13:0x0020, B:23:0x0053, B:25:0x0057, B:30:0x006c, B:28:0x0066, B:14:0x0024, B:20:0x0042, B:17:0x002b), top: B:38:0x0009 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0083 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0087 A[RETURN, SYNTHETIC] */
    public final Object invokeSuspend(Object obj) {
        SolvedProblem solvedProblem;
        Integer status;
        SolveyRepository solvedProblemRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    solvedProblem = (SolvedProblem) obj;
                    if (solvedProblem != null) {
                        return null;
                    }
                    OcrSolveBaseViewModel ocrSolveBaseViewModel = this.this$0;
                    status = solvedProblem.getStatus();
                    SolvedProblemStatus solvedProblemStatus = SolvedProblemStatus.ANALYZING;
                    int value = solvedProblemStatus.getValue();
                    if (status != null || status.intValue() != value) {
                        solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus.getValue()));
                        solvedProblemRepository = ocrSolveBaseViewModel.getSolvedProblemRepository();
                        this.label = 3;
                        if (solvedProblemRepository.save(solvedProblem, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            AnswerAttemptRepository answerAttemptRepository = this.this$0.getAnswerAttemptRepository();
            String str = this.$answerId;
            int value2 = SolvedProblemStatus.ANALYZING.getValue();
            this.label = 1;
            if (answerAttemptRepository.updateAnswerStatus(str, value2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            SolveyRepository solvedProblemRepository2 = this.this$0.getSolvedProblemRepository();
            String str2 = this.$questionId;
            this.label = 2;
            obj = solvedProblemRepository2.getByQuestionId(str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            solvedProblem = (SolvedProblem) obj;
            if (solvedProblem != null) {
                return null;
            }
            OcrSolveBaseViewModel ocrSolveBaseViewModel2 = this.this$0;
            status = solvedProblem.getStatus();
            SolvedProblemStatus solvedProblemStatus2 = SolvedProblemStatus.ANALYZING;
            int value3 = solvedProblemStatus2.getValue();
            if (status != null) {
            }
            solvedProblem.setStatus(Boxing.boxInt(solvedProblemStatus2.getValue()));
            solvedProblemRepository = ocrSolveBaseViewModel2.getSolvedProblemRepository();
            this.label = 3;
            if (solvedProblemRepository.save(solvedProblem, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("OcrSolveBaseViewModel", "更新重解状态失败: " + e.getMessage());
            return Unit.INSTANCE;
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
