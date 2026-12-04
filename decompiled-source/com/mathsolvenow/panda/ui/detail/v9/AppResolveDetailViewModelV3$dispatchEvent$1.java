package com.mathsolvenow.panda.ui.detail.v9;

import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppResolveDetailViewModelV3.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.detail.v9.AppResolveDetailViewModelV3", f = "AppResolveDetailViewModelV3.kt", i = {0, 0, 0, 0}, l = {1337, 1356}, m = "dispatchEvent", n = {"this", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "event"}, s = {"L$0", "L$1", "L$2", "L$3"})
public final class AppResolveDetailViewModelV3$dispatchEvent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AppResolveDetailViewModelV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppResolveDetailViewModelV3$dispatchEvent$1(AppResolveDetailViewModelV3 appResolveDetailViewModelV3, Continuation<? super AppResolveDetailViewModelV3$dispatchEvent$1> continuation) {
        super(continuation);
        this.this$0 = appResolveDetailViewModelV3;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.n(null, null, null, this);
    }
}
