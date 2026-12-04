package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$triggerModelRequest$1", f = "SolveyStreamDetailActivityV9.kt", i = {}, l = {1213}, m = "invokeSuspend", n = {}, s = {})
public final class SolveyStreamDetailActivityV9$triggerModelRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $answerDisplayModel;
    final /* synthetic */ String $fromAnswerId;
    final /* synthetic */ AnswerFragmentDataV9 $targetAnswer;
    final /* synthetic */ int $targetIndex;
    final /* synthetic */ int $targetModelIndex;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$triggerModelRequest$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, AnswerFragmentDataV9 answerFragmentDataV9, int i, int i2, String str, String str2, Continuation<? super SolveyStreamDetailActivityV9$triggerModelRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
        this.$targetAnswer = answerFragmentDataV9;
        this.$targetIndex = i;
        this.$targetModelIndex = i2;
        this.$answerDisplayModel = str;
        this.$fromAnswerId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$triggerModelRequest$1(this.this$0, this.$targetAnswer, this.$targetIndex, this.$targetModelIndex, this.$answerDisplayModel, this.$fromAnswerId, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) this.this$0.getMViewModel();
            String answerId = this.$targetAnswer.getAnswerId();
            this.label = 1;
            obj = solveDetailV9ViewModel.checkAnswerStatus(answerId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        SolveDetailV9ViewModel.AnswerStatusResult answerStatusResult = (SolveDetailV9ViewModel.AnswerStatusResult) obj;
        if (answerStatusResult instanceof SolveDetailV9ViewModel.AnswerStatusResult.Success) {
            ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).answersPager.setCurrentItem(this.$targetIndex, true);
            int i2 = this.$targetModelIndex;
            if (i2 >= 0) {
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.this$0;
                List list = solveyStreamDetailActivityV9.multiModelOptions;
                if (list == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("multiModelOptions");
                    list = null;
                }
                solveyStreamDetailActivityV9.n2(i2, (ModelOption) list.get(this.$targetModelIndex));
            }
        } else if (answerStatusResult instanceof SolveDetailV9ViewModel.AnswerStatusResult.NotSuccess) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "找到历史记录但状态为错误，复用现有answer重试: answerId=" + this.$targetAnswer.getAnswerId() + ", status=" + ((SolveDetailV9ViewModel.AnswerStatusResult.NotSuccess) answerStatusResult).getStatus());
            this.this$0.retryAnswer(this.$targetAnswer.getAnswerId(), this.$answerDisplayModel);
        } else {
            if (answerStatusResult instanceof SolveDetailV9ViewModel.AnswerStatusResult.NotFound) {
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV10 = this.this$0;
                String str = this.$fromAnswerId;
                solveyStreamDetailActivityV10.D1(str != null ? str : "", this.$answerDisplayModel);
            } else {
                if (!(answerStatusResult instanceof SolveDetailV9ViewModel.AnswerStatusResult.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "检查答案状态失败: " + ((SolveDetailV9ViewModel.AnswerStatusResult.Error) answerStatusResult).getMessage());
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV11 = this.this$0;
                String str2 = this.$fromAnswerId;
                solveyStreamDetailActivityV11.D1(str2 != null ? str2 : "", this.$answerDisplayModel);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
