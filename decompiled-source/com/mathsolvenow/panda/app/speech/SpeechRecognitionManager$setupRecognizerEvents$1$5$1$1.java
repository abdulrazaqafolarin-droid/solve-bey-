package com.mathsolvenow.panda.app.speech;

import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1", f = "SpeechRecognitionManager.kt", i = {}, l = {635, 637}, m = "invokeSuspend", n = {}, s = {})
public final class SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ SpeechRecognitionError $error;
    final /* synthetic */ long $expected;
    final /* synthetic */ SpeechRecognitionListener $owner;
    final /* synthetic */ SpeechRecognizer $recognizerToStop;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1(SpeechRecognizer speechRecognizer, long j, SpeechRecognitionListener speechRecognitionListener, SpeechRecognitionError speechRecognitionError, Continuation<? super SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1> continuation) {
        super(2, continuation);
        this.$recognizerToStop = speechRecognizer;
        this.$expected = j;
        this.$owner = speechRecognitionListener;
        this.$error = speechRecognitionError;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1(this.$recognizerToStop, this.$expected, this.$owner, this.$error, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    public final Object invokeSuspend(Object obj) {
        SpeechRecognitionListener speechRecognitionListener;
        SpeechRecognitionListener speechRecognitionListener2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (SpeechRecognitionManager.generation != this.$expected) {
                return Unit.INSTANCE;
            }
            SpeechRecognitionManager.INSTANCE.m();
            if (SpeechRecognitionManager.generation == this.$expected) {
                speechRecognitionListener = SpeechRecognitionManager.listener;
                speechRecognitionListener2 = this.$owner;
                if (speechRecognitionListener == speechRecognitionListener2 && speechRecognitionListener2 != null) {
                    speechRecognitionListener2.onError(this.$error);
                }
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
        SpeechRecognizer speechRecognizer = this.$recognizerToStop;
        this.label = 1;
        if (speechRecognitionManager.t(speechRecognizer, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (SpeechRecognitionManager.generation != this.$expected) {
            return Unit.INSTANCE;
        }
        SpeechRecognitionManager speechRecognitionManager2 = SpeechRecognitionManager.INSTANCE;
        this.label = 2;
        if (speechRecognitionManager2.H(this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        if (SpeechRecognitionManager.generation != this.$expected) {
            return Unit.INSTANCE;
        }
        SpeechRecognitionManager.INSTANCE.m();
        if (SpeechRecognitionManager.generation == this.$expected) {
            speechRecognitionListener = SpeechRecognitionManager.listener;
            speechRecognitionListener2 = this.$owner;
            if (speechRecognitionListener == speechRecognitionListener2) {
                speechRecognitionListener2.onError(this.$error);
            }
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
