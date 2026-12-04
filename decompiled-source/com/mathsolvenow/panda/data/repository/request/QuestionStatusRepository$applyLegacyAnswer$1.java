package com.mathsolvenow.panda.data.repository.request;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: QuestionStatusRepository.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.data.repository.request.QuestionStatusRepository", f = "QuestionStatusRepository.kt", i = {0, 0, 0, 0}, l = {201}, m = "applyLegacyAnswer", n = {"problem", "resultAnswerId", "mediaChanged", "annotationChanged"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
public final class QuestionStatusRepository$applyLegacyAnswer$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ QuestionStatusRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QuestionStatusRepository$applyLegacyAnswer$1(QuestionStatusRepository questionStatusRepository, Continuation<? super QuestionStatusRepository$applyLegacyAnswer$1> continuation) {
        super(continuation);
        this.this$0 = questionStatusRepository;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.c(null, null, null, false, false, this);
    }
}
