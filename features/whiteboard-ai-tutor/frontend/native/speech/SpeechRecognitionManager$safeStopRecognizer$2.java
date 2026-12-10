package com.mathsolvenow.panda.app.speech;

import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import java.util.concurrent.TimeUnit;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$safeStopRecognizer$2", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class SpeechRecognitionManager$safeStopRecognizer$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Void>, Object> {
    final /* synthetic */ SpeechRecognizer $recognizer;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$safeStopRecognizer$2(SpeechRecognizer speechRecognizer, Continuation<? super SpeechRecognitionManager$safeStopRecognizer$2> continuation) {
        super(2, continuation);
        this.$recognizer = speechRecognizer;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechRecognitionManager$safeStopRecognizer$2(this.$recognizer, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.$recognizer.stopContinuousRecognitionAsync().get(10L, TimeUnit.SECONDS);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Void> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
