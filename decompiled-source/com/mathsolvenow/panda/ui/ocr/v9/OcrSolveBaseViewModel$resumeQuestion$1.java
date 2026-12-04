package com.mathsolvenow.panda.ui.ocr.v9;

import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OcrSolveBaseViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.ocr.v9.OcrSolveBaseViewModel", f = "OcrSolveBaseViewModel.kt", i = {0, 0, 0, 0, 0}, l = {247}, m = "resumeQuestion", n = {"this", "solveViewModel", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "answerId", "imagePath"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
public final class OcrSolveBaseViewModel$resumeQuestion$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ OcrSolveBaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OcrSolveBaseViewModel$resumeQuestion$1(OcrSolveBaseViewModel ocrSolveBaseViewModel, Continuation<? super OcrSolveBaseViewModel$resumeQuestion$1> continuation) {
        super(continuation);
        this.this$0 = ocrSolveBaseViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k(null, null, null, null, this);
    }
}
