package com.mathsolvenow.panda.data.repository.request;

import com.mathsolvenow.panda.ui.detail.v9.V9EventType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository", f = "QuestionStatusRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {162, 174}, m = "applyStreamAnswer", n = {"this", "problem", "bean", "resultAnswerId", "answerJsonObject", "annotationChanged", "mediaChanged", "status", V9EventType.ContentSection.QUESTION_TYPE, "resultAnswerId", "answerJsonObject", "annotationChanged", "mediaChanged", V9EventType.ContentSection.QUESTION_TYPE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "I$0", "I$1", "L$0", "L$1", "Z$0", "Z$1", "I$0"})
public final class QuestionStatusRepository$applyStreamAnswer$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QuestionStatusRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionStatusRepository$applyStreamAnswer$1(QuestionStatusRepository questionStatusRepository, Continuation<? super QuestionStatusRepository$applyStreamAnswer$1> continuation) {
        super(continuation);
        this.this$0 = questionStatusRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.d(null, null, null, null, false, false, 0, false, this);
    }
}
