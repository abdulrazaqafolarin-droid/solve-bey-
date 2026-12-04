package com.mathsolvenow.panda.app.speech;

import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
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
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$cleanupSession$1", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SpeechRecognitionManager$cleanupSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AudioConfig $config;
    final /* synthetic */ SpeechRecognizer $recognizer;
    final /* synthetic */ PushAudioInputStream $stream;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$cleanupSession$1(SpeechRecognizer speechRecognizer, AudioConfig audioConfig, PushAudioInputStream pushAudioInputStream, Continuation<? super SpeechRecognitionManager$cleanupSession$1> continuation) {
        super(2, continuation);
        this.$recognizer = speechRecognizer;
        this.$config = audioConfig;
        this.$stream = pushAudioInputStream;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechRecognitionManager$cleanupSession$1(this.$recognizer, this.$config, this.$stream, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            SpeechRecognizer speechRecognizer = this.$recognizer;
            if (speechRecognizer != null) {
                speechRecognizer.close();
            }
        } catch (Exception unused) {
        }
        try {
            AudioConfig audioConfig = this.$config;
            if (audioConfig != null) {
                audioConfig.close();
            }
        } catch (Exception unused2) {
        }
        try {
            PushAudioInputStream pushAudioInputStream = this.$stream;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
            }
        } catch (Exception unused3) {
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
