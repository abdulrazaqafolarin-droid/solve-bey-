package com.mathsolvenow.panda.ui.detail;

import android.os.Handler;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.data.AppDatabase;
import com.mathsolvenow.panda.data.repository.local.SolveAskRepository;
import com.mathsolvenow.panda.databinding.LayoutAnswerAttemptPlaceholderBinding;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AnswerAttemptFragment.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.AnswerAttemptFragment$initHaveAsk$1", f = "AnswerAttemptFragment.kt", i = {}, l = {472}, m = "invokeSuspend", n = {}, s = {})
public final class AnswerAttemptFragment$initHaveAsk$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerId;
    final /* synthetic */ String $questionId;
    int label;
    final /* synthetic */ AnswerAttemptFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnswerAttemptFragment$initHaveAsk$1(String str, String str2, AnswerAttemptFragment answerAttemptFragment, Continuation<? super AnswerAttemptFragment$initHaveAsk$1> continuation) {
        super(2, continuation);
        this.$questionId = str;
        this.$answerId = str2;
        this.this$0 = answerAttemptFragment;
    }

    public static final void c(AnswerAttemptFragment answerAttemptFragment) {
        if (answerAttemptFragment.isActive() && answerAttemptFragment.com.mathsolvenow.panda.ui.detail.v9.V9EventType.ContentSection.QUESTION_TYPE java.lang.String != SolveQuestionType.ART_MORE.getValue()) {
            LogUtils.INSTANCE.debugInfo("流式", "历史记录页进入，isDone完成 调用 updatePagerHeightForCurrentPage");
            SolveDetailHelper solveDetailHelperM0 = answerAttemptFragment.M0();
            if (solveDetailHelperM0 != null) {
                solveDetailHelperM0.updatePagerHeightForCurrentPage(false, answerAttemptFragment.F0(), answerAttemptFragment.D0());
            }
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnswerAttemptFragment$initHaveAsk$1(this.$questionId, this.$answerId, this.this$0, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SolveAskRepository solveAskRepository = new SolveAskRepository(AppDatabase.INSTANCE.getDatabase().problemMessageDao());
            String str = this.$questionId;
            String str2 = this.$answerId;
            this.label = 1;
            obj = solveAskRepository.getConversationsWithMessagesByAnswerId(str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.isHaveAsk = !((List) obj).isEmpty();
        if (this.this$0.isHaveAsk) {
            ((LayoutAnswerAttemptPlaceholderBinding) this.this$0.getMDatabind()).layoutAskHistory.setVisibility(0);
        }
        Handler handlerH0 = this.this$0.H0();
        final AnswerAttemptFragment answerAttemptFragment = this.this$0;
        handlerH0.post(new Runnable() { // from class: com.mathsolvenow.panda.ui.detail.z0
            @Override // java.lang.Runnable
            public final void run() {
                AnswerAttemptFragment$initHaveAsk$1.c(answerAttemptFragment);
            }
        });
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
