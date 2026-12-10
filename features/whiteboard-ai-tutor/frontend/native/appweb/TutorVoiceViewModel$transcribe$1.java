package com.mathsolvenow.panda.ui.appweb;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel", f = "TutorVoiceViewModel.kt", i = {0, 0}, l = {314}, m = "transcribe", n = {"client", "request"}, s = {"L$0", "L$1"})
public final class TutorVoiceViewModel$transcribe$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TutorVoiceViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TutorVoiceViewModel$transcribe$1(TutorVoiceViewModel tutorVoiceViewModel, Continuation<? super TutorVoiceViewModel$transcribe$1> continuation) {
        super(continuation);
        this.this$0 = tutorVoiceViewModel;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.o(null, null, null, this);
    }
}
