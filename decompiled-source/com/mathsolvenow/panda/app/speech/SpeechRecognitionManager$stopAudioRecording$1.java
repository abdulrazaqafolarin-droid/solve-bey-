package com.mathsolvenow.panda.app.speech;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager", f = "SpeechRecognitionManager.kt", i = {0, 0, 0, 0, 1, 1}, l = {467, 469}, m = "stopAudioRecording", n = {"capture", "output", "owner", "expected", "owner", "expected"}, s = {"L$0", "L$1", "L$2", "J$0", "L$0", "J$0"})
public final class SpeechRecognitionManager$stopAudioRecording$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SpeechRecognitionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$stopAudioRecording$1(SpeechRecognitionManager speechRecognitionManager, Continuation<? super SpeechRecognitionManager$stopAudioRecording$1> continuation) {
        super(continuation);
        this.this$0 = speechRecognitionManager;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.H(this);
    }
}
