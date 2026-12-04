package com.mathsolvenow.panda.viewmodel;

import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppResolveDetailViewModelV2.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.viewmodel.AppResolveDetailViewModelV2", f = "AppResolveDetailViewModelV2.kt", i = {0, 0, 0, 1, 1, 1}, l = {577, 580}, m = "updateProblemSolvelyTimeNow", n = {"this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "repo", "this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "s"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
public final class AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppResolveDetailViewModelV2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1(AppResolveDetailViewModelV2 appResolveDetailViewModelV2, Continuation<? super AppResolveDetailViewModelV2$updateProblemSolvelyTimeNow$1> continuation) {
        super(continuation);
        this.this$0 = appResolveDetailViewModelV2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.P(null, this);
    }
}
