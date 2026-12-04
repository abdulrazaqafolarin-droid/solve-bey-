package com.mathsolvenow.panda.ui.detail.v9;

import com.google.android.material.appbar.AppBarLayout;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.databinding.ActivitySolveyStreamDetailV9Binding;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SolveyStreamDetailActivityV9.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1", f = "SolveyStreamDetailActivityV9.kt", i = {1}, l = {2200, 2229}, m = "invokeSuspend", n = {"firstAnswer"}, s = {"L$0"})
public final class SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ SolveyStreamDetailActivityV9 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1(SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9, Continuation<? super SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1> continuation) {
        super(2, continuation);
        this.this$0 = solveyStreamDetailActivityV9;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SolveyStreamDetailActivityV9$loadAttemptsAndSetupMultiModel$1(this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:34:0x00ea  */
    /* JADX WARN: Instruction removed from duplicated block: B:34:0x00ea, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        AnswerFragmentDataV9 answerFragmentDataV9;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                answerFragmentDataV9 = (AnswerFragmentDataV9) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                SolveyStreamDetailActivityV9 solveyStreamDetailActivityV9 = this.this$0;
                solveyStreamDetailActivityV9.currentSolvingModel = solveyStreamDetailActivityV9.A1(answerFragmentDataV9.getAnswerDisplayModel());
                this.this$0.isSolving = true;
                LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首解正在解答中，设置currentSolvingModel: " + this.this$0.currentSolvingModel);
                this.this$0.E1();
                this.this$0.v2();
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SolveDetailV9ViewModel solveDetailV9ViewModel = (SolveDetailV9ViewModel) this.this$0.getMViewModel();
        this.label = 1;
        obj = solveDetailV9ViewModel.loadAttempts(this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        SolveDetailV9ViewModel.LoadAttemptsResult loadAttemptsResult = (SolveDetailV9ViewModel.LoadAttemptsResult) obj;
        if (loadAttemptsResult instanceof SolveDetailV9ViewModel.LoadAttemptsResult.Empty) {
            LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "加载答案数据为空");
        } else {
            if (!(loadAttemptsResult instanceof SolveDetailV9ViewModel.LoadAttemptsResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            SolveDetailV9ViewModel.LoadAttemptsResult.Success success = (SolveDetailV9ViewModel.LoadAttemptsResult.Success) loadAttemptsResult;
            this.this$0.f1(success.getQuestionRenderProtocol());
            List listH0 = this.this$0.h0(success.getAttemptDataList(), this.this$0.m1(success.getAttemptDataList()));
            this.this$0.Q1(listH0);
            if (this.this$0.pendingOcclusionRestore) {
                this.this$0.pendingOcclusionRestore = false;
                this.this$0.N0(false);
                ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).appBarLayout.setExpanded(true, false);
                AppBarLayout.LayoutParams layoutParams = ((ActivitySolveyStreamDetailV9Binding) this.this$0.getMDatabind()).layoutTop.getLayoutParams();
                AppBarLayout.LayoutParams layoutParams2 = layoutParams instanceof AppBarLayout.LayoutParams ? layoutParams : null;
                if (layoutParams2 != null) {
                    SolveyStreamDetailActivityV9 solveyStreamDetailActivityV10 = this.this$0;
                    layoutParams2.setScrollFlags(0);
                    ((ActivitySolveyStreamDetailV9Binding) solveyStreamDetailActivityV10.getMDatabind()).layoutTop.setLayoutParams(layoutParams2);
                }
            }
            if (!listH0.isEmpty()) {
                AnswerFragmentDataV9 answerFragmentDataV10 = (AnswerFragmentDataV9) CollectionsKt.first(listH0);
                SolveDetailV9ViewModel solveDetailV9ViewModel2 = (SolveDetailV9ViewModel) this.this$0.getMViewModel();
                String answerId = answerFragmentDataV10.getAnswerId();
                this.L$0 = answerFragmentDataV10;
                this.label = 2;
                Object objCheckFirstAnswerSolving = solveDetailV9ViewModel2.checkFirstAnswerSolving(answerId, this);
                if (objCheckFirstAnswerSolving == coroutine_suspended) {
                    return coroutine_suspended;
                }
                answerFragmentDataV9 = answerFragmentDataV10;
                obj = objCheckFirstAnswerSolving;
                if (((Boolean) obj).booleanValue()) {
                    SolveyStreamDetailActivityV9 solveyStreamDetailActivityV11 = this.this$0;
                    solveyStreamDetailActivityV11.currentSolvingModel = solveyStreamDetailActivityV11.A1(answerFragmentDataV9.getAnswerDisplayModel());
                    this.this$0.isSolving = true;
                    LogUtils.INSTANCE.debugInfo(SolveyStreamDetailActivityV9.V9_TAG, "首解正在解答中，设置currentSolvingModel: " + this.this$0.currentSolvingModel);
                    this.this$0.E1();
                    this.this$0.v2();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
