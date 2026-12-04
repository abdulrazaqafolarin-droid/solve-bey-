package com.mathsolvenow.panda.ui.detail.v9;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolveDetailV9ViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.SolveDetailV9ViewModel", f = "SolveDetailV9ViewModel.kt", i = {}, l = {681}, m = "getSolveLanguageFromAnswer", n = {}, s = {})
public final class SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SolveDetailV9ViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1(SolveDetailV9ViewModel solveDetailV9ViewModel, Continuation<? super SolveDetailV9ViewModel$getSolveLanguageFromAnswer$1> continuation) {
        super(continuation);
        this.this$0 = solveDetailV9ViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.e(null, this);
    }
}
