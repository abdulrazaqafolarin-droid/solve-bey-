package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.analytics.FirebaseEvent;
import com.mathsolvenow.panda.analytics.FirebaseLogger;
import com.mathsolvenow.panda.data.model.entity.SolvedProblem;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptFragmentV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1", f = "AnswerAttemptFragmentV9.kt", i = {}, l = {2499}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AnswerAttemptFragmentV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1(AnswerAttemptFragmentV9 answerAttemptFragmentV9, Continuation<? super AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1> continuation) {
        super(2, continuation);
        this.this$0 = answerAttemptFragmentV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragmentV9$checkHelpfulSolutionViewExposure$1(this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        String questionCategory;
        String realSubject;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnswerAttemptV9ViewModel answerAttemptV9ViewModel = (AnswerAttemptV9ViewModel) this.this$0.getMViewModel();
                String strH0 = this.this$0.H0();
                this.label = 1;
                obj = answerAttemptV9ViewModel.getProblem(strH0, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            SolvedProblem solvedProblem = (SolvedProblem) obj;
            if (this.this$0.isActive()) {
                String str = "";
                if (solvedProblem == null || (questionCategory = solvedProblem.getQuestionCategory()) == null) {
                    questionCategory = "";
                }
                Pair pair = TuplesKt.to("questionCategory", questionCategory);
                if (solvedProblem != null && (realSubject = solvedProblem.getRealSubject()) != null) {
                    str = realSubject;
                }
                FirebaseLogger.INSTANCE.logEvent(FirebaseEvent.page_answer_slide_bottom, MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("realSubject", str), TuplesKt.to("answerId", this.this$0.A0()), TuplesKt.to(ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, this.this$0.H0()), TuplesKt.to("answerPosition", Boxing.boxInt(this.this$0.B0()))}));
                LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "上报 page_answer_slide_bottom: answerId=" + this.this$0.A0());
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo(this.this$0.TAG, "上报 page_answer_slide_bottom 失败: " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
