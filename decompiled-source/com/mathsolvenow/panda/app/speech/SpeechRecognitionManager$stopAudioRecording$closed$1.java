package com.mathsolvenow.panda.app.speech;

import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$stopAudioRecording$closed$1", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSpeechRecognitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechRecognitionManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechRecognitionManager$stopAudioRecording$closed$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
public final class SpeechRecognitionManager$stopAudioRecording$closed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ SpeechFallbackRecording $output;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$stopAudioRecording$closed$1(SpeechFallbackRecording speechFallbackRecording, Continuation<? super SpeechRecognitionManager$stopAudioRecording$closed$1> continuation) {
        super(2, continuation);
        this.$output = speechFallbackRecording;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SpeechRecognitionManager$stopAudioRecording$closed$1 speechRecognitionManager$stopAudioRecording$closed$1 = new SpeechRecognitionManager$stopAudioRecording$closed$1(this.$output, continuation);
        speechRecognitionManager$stopAudioRecording$closed$1.L$0 = obj;
        return speechRecognitionManager$stopAudioRecording$closed$1;
    }

    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Unit unit;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        SpeechFallbackRecording speechFallbackRecording = this.$output;
        try {
            Result.Companion companion = Result.Companion;
            if (speechFallbackRecording != null) {
                speechFallbackRecording.close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj2 = Result.constructor-impl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Boxing.boxBoolean(Result.isSuccess-impl(obj2));
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
