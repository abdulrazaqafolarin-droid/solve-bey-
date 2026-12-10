package com.mathsolvenow.panda.app.speech;

import android.media.AudioRecord;
import android.os.Handler;
import com.mathsolvenow.libbase.util.LogUtils;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startAudioRecording$1", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSpeechRecognitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechRecognitionManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechRecognitionManager$startAudioRecording$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
public final class SpeechRecognitionManager$startAudioRecording$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ AudioRecord $capture;
    final /* synthetic */ long $expected;
    final /* synthetic */ SpeechFallbackRecording $output;
    final /* synthetic */ SpeechRecognitionListener $owner;
    final /* synthetic */ Ref.ObjectRef<PushAudioInputStream> $stream;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SpeechRecognitionManager$startAudioRecording$1(AudioRecord audioRecord, SpeechFallbackRecording speechFallbackRecording, Ref.ObjectRef<PushAudioInputStream> objectRef, long j, SpeechRecognitionListener speechRecognitionListener, Continuation<? super SpeechRecognitionManager$startAudioRecording$1> continuation) {
        super(2, continuation);
        this.$capture = audioRecord;
        this.$output = speechFallbackRecording;
        this.$stream = objectRef;
        this.$expected = j;
        this.$owner = speechRecognitionListener;
    }

    public static final void e(long j, SpeechRecognitionListener speechRecognitionListener) {
        if (SpeechRecognitionManager.generation == j && SpeechRecognitionManager.listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "sdk_stream_failed", "Speech SDK stream unavailable"));
        }
    }

    public static final void f(long j, SpeechRecognitionListener speechRecognitionListener, int i) {
        if (SpeechRecognitionManager.generation == j && SpeechRecognitionManager.listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onAudioLevel(i);
        }
    }

    public static final void g(long j, SpeechRecognitionListener speechRecognitionListener) {
        if (SpeechRecognitionManager.generation == j && SpeechRecognitionManager.listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "audio_capture_failed", "Audio capture unavailable"));
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SpeechRecognitionManager$startAudioRecording$1 speechRecognitionManager$startAudioRecording$1 = new SpeechRecognitionManager$startAudioRecording$1(this.$capture, this.$output, this.$stream, this.$expected, this.$owner, continuation);
        speechRecognitionManager$startAudioRecording$1.L$0 = obj;
        return speechRecognitionManager$startAudioRecording$1;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "音频读取协程已启动");
        byte[] bArr = new byte[3200];
        while (CoroutineScopeKt.isActive(coroutineScope)) {
            try {
                AudioRecord audioRecord = this.$capture;
                int i = audioRecord != null ? audioRecord.read(bArr, 0, 3200) : -1;
                if (!CoroutineScopeKt.isActive(coroutineScope)) {
                    break;
                }
                if (i <= 0) {
                    throw new IllegalStateException("AudioRecord read failed");
                }
                SpeechFallbackRecording speechFallbackRecording = this.$output;
                if (speechFallbackRecording != null) {
                    speechFallbackRecording.write(bArr, i);
                }
                try {
                    PushAudioInputStream pushAudioInputStream = (PushAudioInputStream) this.$stream.element;
                    if (pushAudioInputStream != null) {
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, i);
                        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(...)");
                        pushAudioInputStream.write(bArrCopyOf);
                    }
                } catch (Exception e) {
                    if (this.$output == null) {
                        throw e;
                    }
                    this.$stream.element = null;
                    Handler handler = SpeechRecognitionManager.mainHandler;
                    final long j = this.$expected;
                    final SpeechRecognitionListener speechRecognitionListener = this.$owner;
                    handler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.l
                        @Override // java.lang.Runnable
                        public final void run() {
                            SpeechRecognitionManager$startAudioRecording$1.e(j, speechRecognitionListener);
                        }
                    });
                }
                final int iL = SpeechRecognitionManager.INSTANCE.l(bArr, i);
                Handler handler2 = SpeechRecognitionManager.mainHandler;
                final long j2 = this.$expected;
                final SpeechRecognitionListener speechRecognitionListener2 = this.$owner;
                handler2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.m
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpeechRecognitionManager$startAudioRecording$1.f(j2, speechRecognitionListener2, iL);
                    }
                });
            } catch (Exception unused) {
                if (CoroutineScopeKt.isActive(coroutineScope)) {
                    Handler handler3 = SpeechRecognitionManager.mainHandler;
                    final long j3 = this.$expected;
                    final SpeechRecognitionListener speechRecognitionListener3 = this.$owner;
                    handler3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            SpeechRecognitionManager$startAudioRecording$1.g(j3, speechRecognitionListener3);
                        }
                    });
                }
            }
        }
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "音频读取协程已退出");
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
