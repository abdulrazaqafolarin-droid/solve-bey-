package com.mathsolvenow.panda.app.speech;

import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startSdkRecognizer$1", f = "SpeechRecognitionManager.kt", i = {}, l = {220, 231}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSpeechRecognitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechRecognitionManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechRecognitionManager$startSdkRecognizer$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
public final class SpeechRecognitionManager$startSdkRecognizer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<Boolean, String, Unit> $callback;
    final /* synthetic */ long $expected;
    final /* synthetic */ boolean $hasFallback;
    final /* synthetic */ SpeechRecognizer $recognizer;
    int label;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startSdkRecognizer$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startSdkRecognizer$1$1", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Void>, Object> {
        final /* synthetic */ boolean $hasFallback;
        final /* synthetic */ SpeechRecognizer $recognizer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SpeechRecognizer speechRecognizer, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$recognizer = speechRecognizer;
            this.$hasFallback = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$recognizer, this.$hasFallback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Future futureStartContinuousRecognitionAsync = this.$recognizer.startContinuousRecognitionAsync();
            return (Void) (this.$hasFallback ? futureStartContinuousRecognitionAsync.get(10L, TimeUnit.SECONDS) : futureStartContinuousRecognitionAsync.get());
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Void> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SpeechRecognitionManager$startSdkRecognizer$1(long j, boolean z, Function2<? super Boolean, ? super String, Unit> function2, SpeechRecognizer speechRecognizer, Continuation<? super SpeechRecognitionManager$startSdkRecognizer$1> continuation) {
        super(2, continuation);
        this.$expected = j;
        this.$hasFallback = z;
        this.$callback = function2;
        this.$recognizer = speechRecognizer;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SpeechRecognitionManager$startSdkRecognizer$1(this.$expected, this.$hasFallback, this.$callback, this.$recognizer, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher io = Dispatchers.getIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$recognizer, this.$hasFallback, null);
            this.label = 1;
            if (BuildersKt.withContext(io, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (SpeechRecognitionManager.generation != this.$expected) {
                return Unit.INSTANCE;
            }
            if (this.$hasFallback && !SpeechRecognitionManager.INSTANCE.F()) {
                throw new IllegalStateException("Tutor audio capture unavailable");
            }
            SpeechRecognitionManager.isRecognizing = true;
            SpeechRecognitionManager.isTransitioning = false;
            this.$callback.invoke(Boxing.boxBoolean(true), (Object) null);
            if (SpeechRecognitionManager.generation == this.$expected) {
                SpeechRecognitionManager.INSTANCE.p();
            }
            return Unit.INSTANCE;
        } catch (Exception e) {
            SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
            long j = this.$expected;
            String message = e.getMessage();
            Function2<Boolean, String, Unit> function2 = this.$callback;
            this.label = 2;
            if (speechRecognitionManager.r(j, message, function2, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
