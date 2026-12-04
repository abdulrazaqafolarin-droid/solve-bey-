package com.mathsolvenow.panda.app.service;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import com.mathsolvenow.panda.ui.dialog.ReAnswerDialog;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SolvePushHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.service.SolvePushHandler", f = "SolvePushHandler.kt", i = {0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7}, l = {80, 91, 95, 103, 108, 128, 131, 151, 158}, m = "update", n = {"message", "isQuestionMediaMessage", "message", "solvedProblem", "s", "answerId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "isQuestionMediaMessage", "message", "solvedProblem", "s", "answerId", ReAnswerDialog.ARGUMENT_CURRENT_QUESTION_ID, "isQuestionMediaMessage", "message", "solvedProblem", "s", "answerId", V9EventType.ContentSection.QUESTION_TYPE, "isQuestionMediaMessage", "answerPosition", "message", "solvedProblem", "s", "answerId", V9EventType.ContentSection.QUESTION_TYPE, "isQuestionMediaMessage", "answerPosition", "message", "solvedProblem", "s", "answerId", V9EventType.ContentSection.QUESTION_TYPE, "isQuestionMediaMessage", "answerPosition", "message", "solvedProblem", "s", "answerId", V9EventType.ContentSection.QUESTION_TYPE, "isQuestionMediaMessage", "answerPosition", "s", "isQuestionMediaMessage"}, s = {"L$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "I$0", "L$0", "Z$0"})
public final class SolvePushHandler$update$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SolvePushHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SolvePushHandler$update$1(SolvePushHandler solvePushHandler, Continuation<? super SolvePushHandler$update$1> continuation) {
        super(continuation);
        this.this$0 = solvePushHandler;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.h(null, this);
    }
}
