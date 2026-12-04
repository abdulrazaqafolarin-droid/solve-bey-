package com.mathsolvenow.panda.app.speech;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.RequiresPermission;
import com.inmobi.media.core.config.models.AdConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.microsoft.cognitiveservices.speech.CancellationDetails;
import com.microsoft.cognitiveservices.speech.CancellationErrorCode;
import com.microsoft.cognitiveservices.speech.Recognizer;
import com.microsoft.cognitiveservices.speech.ResultReason;
import com.microsoft.cognitiveservices.speech.SessionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionCanceledEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognitionEventArgs;
import com.microsoft.cognitiveservices.speech.SpeechRecognizer;
import com.microsoft.cognitiveservices.speech.audio.AudioConfig;
import com.microsoft.cognitiveservices.speech.audio.AudioStreamFormat;
import com.microsoft.cognitiveservices.speech.audio.PushAudioInputStream;
import com.microsoft.cognitiveservices.speech.util.EventHandler;
import java.io.File;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SpeechRecognitionManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JF\u0010\u000e\u001a\u00020\u00072\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u00042\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0005H\u0083@¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0083@¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00052\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J>\u0010\u0016\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0083@¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010 \u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010#\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010\u0003J\u001a\u0010&\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010$H\u0082@¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0007H\u0002¢\u0006\u0004\b)\u0010\u0003J\u0017\u0010,\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010*¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u00072\u0006\u0010.\u001a\u00020\u0006¢\u0006\u0004\b/\u00100J)\u00101\u001a\u00020\u00072\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b1\u00102J9\u00105\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b5\u00106JA\u00107\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\r\u001a\u00020\u00052\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004H\u0007¢\u0006\u0004\b7\u00108J)\u00109\u001a\u00020\u00072\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b9\u00102J\u0019\u0010;\u001a\u00020\u00072\n\b\u0002\u0010:\u001a\u0004\u0018\u00010*¢\u0006\u0004\b;\u0010-J\r\u0010<\u001a\u00020\u0005¢\u0006\u0004\b<\u0010\u0019J\r\u0010=\u001a\u00020\u0005¢\u0006\u0004\b=\u0010\u0019R\u0018\u0010@\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010?R\u0018\u0010E\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010Y\u001a\u0004\u0018\u00010V8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010<\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010]\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010[R\u0016\u0010_\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010[R,\u0010a\u001a\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010`R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010?R\u0016\u0010d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010cR\u0016\u0010e\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010cR\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010fR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010m\u001a\u00020k8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010l¨\u0006n"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionManager;", "", "<init>", "()V", "Lkotlin/Function2;", "", "", "", "callback", "Ljava/io/File;", "fallbackFile", "", "expected", "recognizeSpeech", "o", "(Lkotlin/jvm/functions/Function2;Ljava/io/File;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "s", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasFallback", "G", "(JZLkotlin/jvm/functions/Function2;)V", "message", CampaignEx.JSON_KEY_AD_R, "(JLjava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "F", "()Z", "H", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "buffer", "", "bytesRead", "l", "([BI)I", TtmlNode.TAG_P, "n", "Lcom/microsoft/cognitiveservices/speech/SpeechRecognizer;", "recognizer", "t", "(Lcom/microsoft/cognitiveservices/speech/SpeechRecognizer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "u", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "listener", "setListener", "(Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;)V", "locale", "setLanguage", "(Ljava/lang/String;)V", "configureWithAutoToken", "(Lkotlin/jvm/functions/Function2;)V", BidResponsed.KEY_TOKEN, TtmlNode.TAG_REGION, "configure", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;)V", "startRecognition", "(Ljava/io/File;ZLkotlin/jvm/functions/Function2;)V", "stopRecognition", "callerListener", "release", "isRecognizing", "isConfigured", "a", "Ljava/lang/String;", "authToken", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "authRegion", "c", "Lcom/microsoft/cognitiveservices/speech/SpeechRecognizer;", "speechRecognizer", "Lcom/microsoft/cognitiveservices/speech/audio/AudioConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/microsoft/cognitiveservices/speech/audio/AudioConfig;", "audioConfig", "Lcom/microsoft/cognitiveservices/speech/audio/PushAudioInputStream;", "e", "Lcom/microsoft/cognitiveservices/speech/audio/PushAudioInputStream;", "pushStream", "Landroid/media/AudioRecord;", "f", "Landroid/media/AudioRecord;", "audioRecord", "Lkotlinx/coroutines/Job;", "g", "Lkotlinx/coroutines/Job;", "audioJob", "Lcom/mathsolvenow/panda/app/speech/SpeechFallbackRecording;", "h", "Lcom/mathsolvenow/panda/app/speech/SpeechFallbackRecording;", "fallbackRecording", "i", "Z", "j", "isTransitioning", CampaignEx.JSON_KEY_AD_K, "pendingStop", "Lkotlin/jvm/functions/Function2;", "pendingStopCallback", "currentLanguage", "J", "generation", "configurationGeneration", "Lcom/mathsolvenow/panda/app/speech/SpeechRecognitionListener;", "Landroid/os/Handler;", CampaignEx.JSON_KEY_AD_Q, "Landroid/os/Handler;", "mainHandler", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "scope", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpeechRecognitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechRecognitionManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechRecognitionManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
public final class SpeechRecognitionManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public static String authToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @Nullable
    public static String authRegion;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @Nullable
    public static SpeechRecognizer speechRecognizer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @Nullable
    public static AudioConfig audioConfig;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    public static PushAudioInputStream pushStream;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    public static AudioRecord audioRecord;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    public static Job audioJob;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    public static SpeechFallbackRecording fallbackRecording;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static volatile boolean isRecognizing;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static volatile boolean isTransitioning;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static volatile boolean pendingStop;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    public static Function2<? super Boolean, ? super String, Unit> pendingStopCallback;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static long generation;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static long configurationGeneration;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @Nullable
    public static SpeechRecognitionListener listener;

    @NotNull
    public static final SpeechRecognitionManager INSTANCE = new SpeechRecognitionManager();

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static String currentLanguage = "en-US";

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final Handler mainHandler = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt.Job$default((Job) null, 1, (Object) null)));

    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CancellationErrorCode.values().length];
            try {
                iArr[CancellationErrorCode.AuthenticationFailure.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CancellationErrorCode.ConnectionFailure.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CancellationErrorCode.ServiceUnavailable.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CancellationErrorCode.ServiceTimeout.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CancellationErrorCode.TooManyRequests.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CancellationErrorCode.Forbidden.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CancellationErrorCode.RuntimeError.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$configureWithAutoToken$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$configureWithAutoToken$1", f = "SpeechRecognitionManager.kt", i = {}, l = {92}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, String, Unit> $callback;
        final /* synthetic */ long $expected;
        final /* synthetic */ SpeechRecognitionListener $owner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SpeechRecognitionListener speechRecognitionListener, long j, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$owner = speechRecognitionListener;
            this.$expected = j;
            this.$callback = function2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$owner, this.$expected, this.$callback, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SpeechTokenManager companion = SpeechTokenManager.INSTANCE.getInstance();
                    this.label = 1;
                    obj = companion.getSpeechToken(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Pair pair = (Pair) obj;
                if (SpeechRecognitionManager.listener == this.$owner && SpeechRecognitionManager.configurationGeneration == this.$expected) {
                    if (pair != null) {
                        SpeechRecognitionManager.INSTANCE.configure((String) pair.component1(), (String) pair.component2(), this.$callback);
                    } else {
                        this.$callback.invoke(Boxing.boxBoolean(false), "Failed to get speech token");
                    }
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            } catch (Exception e) {
                if (SpeechRecognitionManager.listener != this.$owner || SpeechRecognitionManager.configurationGeneration != this.$expected) {
                    return Unit.INSTANCE;
                }
                LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "自动配置失败: " + e.getMessage());
                this.$callback.invoke(Boxing.boxBoolean(false), e.getMessage());
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2", f = "SpeechRecognitionManager.kt", i = {}, l = {343, 345, 348, 357}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AudioConfig $oldAudioConfig;
        final /* synthetic */ Job $oldAudioJob;
        final /* synthetic */ AudioRecord $oldAudioRecord;
        final /* synthetic */ SpeechFallbackRecording $oldFallbackRecording;
        final /* synthetic */ PushAudioInputStream $oldPushStream;
        final /* synthetic */ SpeechRecognizer $oldRecognizer;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Result;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$2", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nSpeechRecognitionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechRecognitionManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechRecognitionManager$release$2$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,647:1\n1#2:648\n*E\n"})
        public static final class C00292 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends Unit>>, Object> {
            final /* synthetic */ SpeechFallbackRecording $oldFallbackRecording;
            private /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00292(SpeechFallbackRecording speechFallbackRecording, Continuation<? super C00292> continuation) {
                super(2, continuation);
                this.$oldFallbackRecording = speechFallbackRecording;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00292 c00292 = new C00292(this.$oldFallbackRecording, continuation);
                c00292.L$0 = obj;
                return c00292;
            }

            public final Object invokeSuspend(Object obj) {
                Object obj2;
                Unit unit;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SpeechFallbackRecording speechFallbackRecording = this.$oldFallbackRecording;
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
                return Result.box-impl(obj2);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<Unit>> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$3, reason: invalid class name */
        /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$3", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Void>, Object> {
            final /* synthetic */ SpeechRecognizer $oldRecognizer;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(SpeechRecognizer speechRecognizer, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$oldRecognizer = speechRecognizer;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$oldRecognizer, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.$oldRecognizer.stopContinuousRecognitionAsync().get(10L, TimeUnit.SECONDS);
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Void> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$4, reason: invalid class name */
        /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$release$2$4", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ AudioConfig $oldAudioConfig;
            final /* synthetic */ PushAudioInputStream $oldPushStream;
            final /* synthetic */ SpeechRecognizer $oldRecognizer;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(SpeechRecognizer speechRecognizer, AudioConfig audioConfig, PushAudioInputStream pushAudioInputStream, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$oldRecognizer = speechRecognizer;
                this.$oldAudioConfig = audioConfig;
                this.$oldPushStream = pushAudioInputStream;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$oldRecognizer, this.$oldAudioConfig, this.$oldPushStream, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                try {
                    SpeechRecognizer speechRecognizer = this.$oldRecognizer;
                    if (speechRecognizer != null) {
                        speechRecognizer.close();
                    }
                } catch (Exception unused) {
                }
                try {
                    AudioConfig audioConfig = this.$oldAudioConfig;
                    if (audioConfig != null) {
                        audioConfig.close();
                    }
                } catch (Exception unused2) {
                }
                try {
                    PushAudioInputStream pushAudioInputStream = this.$oldPushStream;
                    if (pushAudioInputStream == null) {
                        return null;
                    }
                    pushAudioInputStream.close();
                    return Unit.INSTANCE;
                } catch (Exception unused3) {
                    return Unit.INSTANCE;
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Job job, AudioRecord audioRecord, SpeechRecognizer speechRecognizer, SpeechFallbackRecording speechFallbackRecording, AudioConfig audioConfig, PushAudioInputStream pushAudioInputStream, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$oldAudioJob = job;
            this.$oldAudioRecord = audioRecord;
            this.$oldRecognizer = speechRecognizer;
            this.$oldFallbackRecording = speechFallbackRecording;
            this.$oldAudioConfig = audioConfig;
            this.$oldPushStream = pushAudioInputStream;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$oldAudioJob, this.$oldAudioRecord, this.$oldRecognizer, this.$oldFallbackRecording, this.$oldAudioConfig, this.$oldPushStream, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0061 A[Catch: Exception -> 0x0028, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0028, blocks: (B:11:0x0024, B:30:0x0061), top: B:43:0x000d }] */
        /* JADX WARN: Code duplicated, block: B:32:0x0074 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            CoroutineDispatcher io;
            AnonymousClass4 anonymousClass4;
            CoroutineDispatcher io2;
            AnonymousClass3 anonymousClass3;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i != 0) {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            if (this.$oldRecognizer != null) {
                                io2 = Dispatchers.getIO();
                                anonymousClass3 = new AnonymousClass3(this.$oldRecognizer, null);
                                this.label = 3;
                                if (BuildersKt.withContext(io2, anonymousClass3, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                            io = Dispatchers.getIO();
                            anonymousClass4 = new AnonymousClass4(this.$oldRecognizer, this.$oldAudioConfig, this.$oldPushStream, null);
                            this.label = 4;
                            if (BuildersKt.withContext(io, anonymousClass4, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else if (i == 3) {
                            ResultKt.throwOnFailure(obj);
                            io = Dispatchers.getIO();
                            anonymousClass4 = new AnonymousClass4(this.$oldRecognizer, this.$oldAudioConfig, this.$oldPushStream, null);
                            this.label = 4;
                            if (BuildersKt.withContext(io, anonymousClass4, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            if (i != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "release: 旧资源已异步释放完成");
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                    Job job = this.$oldAudioJob;
                    if (job != null) {
                        this.label = 1;
                        if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    AudioRecord audioRecord = this.$oldAudioRecord;
                    if (audioRecord != null) {
                        audioRecord.release();
                    }
                } catch (Exception unused) {
                }
                CoroutineDispatcher io3 = Dispatchers.getIO();
                C00292 c00292 = new C00292(this.$oldFallbackRecording, null);
                this.label = 2;
                if (BuildersKt.withContext(io3, c00292, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                if (this.$oldRecognizer != null) {
                    io2 = Dispatchers.getIO();
                    anonymousClass3 = new AnonymousClass3(this.$oldRecognizer, null);
                    this.label = 3;
                    if (BuildersKt.withContext(io2, anonymousClass3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "release: 停止旧recognizer异常(已忽略): " + e.getMessage());
            }
            io = Dispatchers.getIO();
            anonymousClass4 = new AnonymousClass4(this.$oldRecognizer, this.$oldAudioConfig, this.$oldPushStream, null);
            this.label = 4;
            if (BuildersKt.withContext(io, anonymousClass4, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "release: 旧资源已异步释放完成");
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startRecognition$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startRecognition$1", f = "SpeechRecognitionManager.kt", i = {}, l = {146, 148, 159}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, String, Unit> $callback;
        final /* synthetic */ long $expected;
        final /* synthetic */ File $fallbackFile;
        final /* synthetic */ SpeechRecognizer $oldRecognizer;
        final /* synthetic */ boolean $recognizeSpeech;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SpeechRecognizer speechRecognizer, long j, Function2<? super Boolean, ? super String, Unit> function2, File file, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$oldRecognizer = speechRecognizer;
            this.$expected = j;
            this.$callback = function2;
            this.$fallbackFile = file;
            this.$recognizeSpeech = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$oldRecognizer, this.$expected, this.$callback, this.$fallbackFile, this.$recognizeSpeech, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x0058  */
        /* JADX WARN: Code duplicated, block: B:26:0x005b  */
        /* JADX WARN: Code duplicated, block: B:28:0x006a  */
        /* JADX WARN: Code duplicated, block: B:30:0x006d  */
        /* JADX WARN: Code duplicated, block: B:32:0x0077  */
        /* JADX WARN: Code duplicated, block: B:34:0x0087  */
        /* JADX WARN: Code duplicated, block: B:36:0x0099 A[RETURN] */
        public final Object invokeSuspend(Object obj) {
            SpeechRecognitionManager speechRecognitionManager;
            Function2<Boolean, String, Unit> function2;
            File file;
            long j;
            boolean z;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    if (SpeechRecognitionManager.generation != this.$expected) {
                        return Unit.INSTANCE;
                    }
                    speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                    speechRecognitionManager.m();
                    if (SpeechRecognitionManager.generation != this.$expected) {
                        return Unit.INSTANCE;
                    }
                    SpeechRecognitionManager.isTransitioning = false;
                    if (SpeechRecognitionManager.pendingStop) {
                        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "残留清理完成，但有待停止请求，取消启动");
                        speechRecognitionManager.n();
                        return Unit.INSTANCE;
                    }
                    function2 = this.$callback;
                    file = this.$fallbackFile;
                    j = this.$expected;
                    z = this.$recognizeSpeech;
                    this.label = 3;
                    if (speechRecognitionManager.o(function2, file, j, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            SpeechRecognitionManager speechRecognitionManager2 = SpeechRecognitionManager.INSTANCE;
            SpeechRecognizer speechRecognizer = this.$oldRecognizer;
            this.label = 1;
            if (speechRecognitionManager2.t(speechRecognizer, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (SpeechRecognitionManager.generation != this.$expected) {
                return Unit.INSTANCE;
            }
            SpeechRecognitionManager speechRecognitionManager3 = SpeechRecognitionManager.INSTANCE;
            this.label = 2;
            if (speechRecognitionManager3.H(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            if (SpeechRecognitionManager.generation != this.$expected) {
                return Unit.INSTANCE;
            }
            speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
            speechRecognitionManager.m();
            if (SpeechRecognitionManager.generation != this.$expected) {
                return Unit.INSTANCE;
            }
            SpeechRecognitionManager.isTransitioning = false;
            if (SpeechRecognitionManager.pendingStop) {
                LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "残留清理完成，但有待停止请求，取消启动");
                speechRecognitionManager.n();
                return Unit.INSTANCE;
            }
            function2 = this.$callback;
            file = this.$fallbackFile;
            j = this.$expected;
            z = this.$recognizeSpeech;
            this.label = 3;
            if (speechRecognitionManager.o(function2, file, j, z, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startRecognition$2, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$startRecognition$2", f = "SpeechRecognitionManager.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, String, Unit> $callback;
        final /* synthetic */ long $expected;
        final /* synthetic */ File $fallbackFile;
        final /* synthetic */ boolean $recognizeSpeech;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(long j, Function2<? super Boolean, ? super String, Unit> function2, File file, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$expected = j;
            this.$callback = function2;
            this.$fallbackFile = file;
            this.$recognizeSpeech = z;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$expected, this.$callback, this.$fallbackFile, this.$recognizeSpeech, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                long j = SpeechRecognitionManager.generation;
                long j2 = this.$expected;
                if (j == j2) {
                    SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                    Function2<Boolean, String, Unit> function2 = this.$callback;
                    File file = this.$fallbackFile;
                    boolean z = this.$recognizeSpeech;
                    this.label = 1;
                    if (speechRecognitionManager.o(function2, file, j2, z, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$stopRecognition$1, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$stopRecognition$1", f = "SpeechRecognitionManager.kt", i = {0, 1, 2}, l = {281, 284, 293}, m = "invokeSuspend", n = {"failure", "failure", "failure"}, s = {"L$0", "L$0", "L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function2<Boolean, String, Unit> $callback;
        final /* synthetic */ long $expected;
        final /* synthetic */ boolean $hasFallback;
        final /* synthetic */ SpeechRecognizer $recognizer;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$stopRecognition$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: SpeechRecognitionManager.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Ljava/lang/Void;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechRecognitionManager$stopRecognition$1$1", f = "SpeechRecognitionManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00301 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Void>, Object> {
            final /* synthetic */ boolean $hasFallback;
            final /* synthetic */ SpeechRecognizer $recognizer;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00301(SpeechRecognizer speechRecognizer, boolean z, Continuation<? super C00301> continuation) {
                super(2, continuation);
                this.$recognizer = speechRecognizer;
                this.$hasFallback = z;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00301(this.$recognizer, this.$hasFallback, continuation);
            }

            public final Object invokeSuspend(Object obj) throws ExecutionException, InterruptedException, TimeoutException {
                Object obj2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SpeechRecognizer speechRecognizer = this.$recognizer;
                Future futureStopContinuousRecognitionAsync = speechRecognizer != null ? speechRecognizer.stopContinuousRecognitionAsync() : null;
                if (this.$hasFallback) {
                    if (futureStopContinuousRecognitionAsync == null) {
                        return null;
                    }
                    obj2 = futureStopContinuousRecognitionAsync.get(10L, TimeUnit.SECONDS);
                } else {
                    if (futureStopContinuousRecognitionAsync == null) {
                        return null;
                    }
                    obj2 = futureStopContinuousRecognitionAsync.get();
                }
                return (Void) obj2;
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Void> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(boolean z, long j, SpeechRecognizer speechRecognizer, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$hasFallback = z;
            this.$expected = j;
            this.$recognizer = speechRecognizer;
            this.$callback = function2;
        }

        public static final void c(long j, Function2 function2, Ref.ObjectRef objectRef) {
            if (SpeechRecognitionManager.generation == j) {
                function2.invoke(Boolean.valueOf(objectRef.element == null), objectRef.element);
            }
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$hasFallback, this.$expected, this.$recognizer, this.$callback, continuation);
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0088  */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
        /* JADX WARN: Code duplicated, block: B:38:0x0092  */
        /* JADX WARN: Code duplicated, block: B:40:0x009e A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:41:0x009f  */
        /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:47:0x00ae  */
        /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:51:0x00c0  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v7 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v14 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public final Object invokeSuspend(Object obj) {
            SpeechRecognitionManager speechRecognitionManager;
            ?? r2;
            final ?? r3;
            Ref.ObjectRef objectRef;
            Ref.ObjectRef objectRef2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r4 = this.label;
            try {
                if (r4 != 0) {
                    if (r4 == 1) {
                        Ref.ObjectRef objectRef3 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objectRef2 = objectRef3;
                    } else {
                        if (r4 == 2) {
                            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) this.L$0;
                            ResultKt.throwOnFailure(obj);
                            r4 = objectRef4;
                            r4 = objectRef2;
                            if (SpeechRecognitionManager.generation != this.$expected) {
                                return Unit.INSTANCE;
                            }
                            SpeechRecognitionManager.isRecognizing = false;
                            if (!this.$hasFallback) {
                                speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                                this.L$0 = r4;
                                this.label = 3;
                                if (speechRecognitionManager.H(this) == coroutine_suspended) {
                                    r3 = r4;
                                    return coroutine_suspended;
                                }
                                r3 = r4;
                                r2 = r4;
                            }
                            r3 = r4;
                            if (SpeechRecognitionManager.generation != this.$expected) {
                                return Unit.INSTANCE;
                            }
                            SpeechRecognitionManager.INSTANCE.m();
                            if (SpeechRecognitionManager.generation != this.$expected) {
                                return Unit.INSTANCE;
                            }
                            SpeechRecognitionManager.isTransitioning = false;
                            Handler handler = SpeechRecognitionManager.mainHandler;
                            final long j = this.$expected;
                            final Function2<Boolean, String, Unit> function2 = this.$callback;
                            handler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.o
                                @Override // java.lang.Runnable
                                public final void run() {
                                    SpeechRecognitionManager.AnonymousClass1.c(j, function2, r3);
                                }
                            });
                            return Unit.INSTANCE;
                        }
                        if (r4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Ref.ObjectRef objectRef5 = (Ref.ObjectRef) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        r2 = objectRef5;
                    }
                    r3 = r2;
                    r3 = r4;
                    if (SpeechRecognitionManager.generation != this.$expected) {
                        return Unit.INSTANCE;
                    }
                    SpeechRecognitionManager.INSTANCE.m();
                    if (SpeechRecognitionManager.generation != this.$expected) {
                        return Unit.INSTANCE;
                    }
                    SpeechRecognitionManager.isTransitioning = false;
                    Handler handler2 = SpeechRecognitionManager.mainHandler;
                    final long j2 = this.$expected;
                    final Function2 function3 = this.$callback;
                    handler2.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.o
                        @Override // java.lang.Runnable
                        public final void run() {
                            SpeechRecognitionManager.AnonymousClass1.c(j2, function3, r3);
                        }
                    });
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
                objectRef = new Ref.ObjectRef();
                if (this.$hasFallback) {
                    SpeechRecognitionManager speechRecognitionManager2 = SpeechRecognitionManager.INSTANCE;
                    this.L$0 = objectRef;
                    this.label = 1;
                    if (speechRecognitionManager2.H(this) == coroutine_suspended) {
                        objectRef2 = objectRef;
                        objectRef2 = objectRef;
                        return coroutine_suspended;
                    }
                }
                objectRef2 = objectRef;
                objectRef2 = objectRef;
                objectRef2 = objectRef;
                if (SpeechRecognitionManager.generation != this.$expected) {
                    return Unit.INSTANCE;
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                C00301 c00301 = new C00301(this.$recognizer, this.$hasFallback, null);
                this.L$0 = objectRef2;
                this.label = 2;
                if (BuildersKt.withContext(io, c00301, this) == coroutine_suspended) {
                    r4 = objectRef2;
                    return coroutine_suspended;
                }
                r4 = objectRef2;
                if (SpeechRecognitionManager.generation != this.$expected) {
                    return Unit.INSTANCE;
                }
                SpeechRecognitionManager.isRecognizing = false;
                if (!this.$hasFallback) {
                    speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
                    this.L$0 = r4;
                    this.label = 3;
                    if (speechRecognitionManager.H(this) == coroutine_suspended) {
                        r3 = r4;
                        return coroutine_suspended;
                    }
                    r3 = r4;
                    r2 = r4;
                    r3 = r2;
                }
                r3 = r4;
                if (SpeechRecognitionManager.generation != this.$expected) {
                    return Unit.INSTANCE;
                }
                SpeechRecognitionManager.INSTANCE.m();
                if (SpeechRecognitionManager.generation != this.$expected) {
                    return Unit.INSTANCE;
                }
                SpeechRecognitionManager.isTransitioning = false;
                Handler handler3 = SpeechRecognitionManager.mainHandler;
                final long j3 = this.$expected;
                final Function2 function4 = this.$callback;
                handler3.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.o
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpeechRecognitionManager.AnonymousClass1.c(j3, function4, r3);
                    }
                });
                return Unit.INSTANCE;
            } catch (Exception e) {
                String message = e.getMessage();
                if (message == null) {
                    message = "Speech SDK stop failed";
                }
                ((Ref.ObjectRef) r4).element = message;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final void A(long j, SpeechRecognitionListener speechRecognitionListener, SpeechRecognitionResult speechRecognitionResult) {
        if (generation == j && listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onRecognizing(speechRecognitionResult);
        }
    }

    public static final void B(final long j, final SpeechRecognitionListener speechRecognitionListener, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        com.microsoft.cognitiveservices.speech.SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
        if (result.getReason() == ResultReason.RecognizedSpeech) {
            String text = result.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                String text2 = result.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                long j2 = 10000;
                final SpeechRecognitionResult speechRecognitionResult = new SpeechRecognitionResult(text2, result.getOffset().longValue() / j2, result.getDuration().longValue() / j2, null, true, 8, null);
                mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.k
                    @Override // java.lang.Runnable
                    public final void run() {
                        SpeechRecognitionManager.C(j, speechRecognitionListener, speechRecognitionResult);
                    }
                });
            }
        }
    }

    public static final void C(long j, SpeechRecognitionListener speechRecognitionListener, SpeechRecognitionResult speechRecognitionResult) {
        if (generation == j && listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onRecognized(speechRecognitionResult);
        }
    }

    public static final void D(final long j, final SpeechRecognitionListener speechRecognitionListener, Object obj, SessionEventArgs sessionEventArgs) {
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "会话已开始");
        mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.h
            @Override // java.lang.Runnable
            public final void run() {
                SpeechRecognitionManager.E(j, speechRecognitionListener);
            }
        });
    }

    public static final void E(long j, SpeechRecognitionListener speechRecognitionListener) {
        if (generation == j && listener == speechRecognitionListener && speechRecognitionListener != null) {
            speechRecognitionListener.onSessionStarted();
        }
    }

    public static final Unit q(boolean z, String str) {
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void release$default(SpeechRecognitionManager speechRecognitionManager, SpeechRecognitionListener speechRecognitionListener, int i, Object obj) {
        if ((i & 1) != 0) {
            speechRecognitionListener = null;
        }
        speechRecognitionManager.release(speechRecognitionListener);
    }

    public static /* synthetic */ void startRecognition$default(SpeechRecognitionManager speechRecognitionManager, File file, boolean z, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            file = null;
        }
        if ((i & 2) != 0) {
            z = true;
        }
        speechRecognitionManager.startRecognition(file, z, function2);
    }

    public static final void v(final long j, final SpeechRecognitionListener speechRecognitionListener, final boolean z, Object obj, SessionEventArgs sessionEventArgs) {
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "会话已停止");
        mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.b
            @Override // java.lang.Runnable
            public final void run() {
                SpeechRecognitionManager.w(j, speechRecognitionListener, z);
            }
        });
    }

    public static final void w(long j, SpeechRecognitionListener speechRecognitionListener, boolean z) {
        if (generation == j && listener == speechRecognitionListener) {
            if (!z) {
                isRecognizing = false;
            } else if (!isTransitioning && speechRecognitionListener != null) {
                speechRecognitionListener.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "sdk_session_stopped", "Speech SDK session ended early"));
            }
            if (speechRecognitionListener != null) {
                speechRecognitionListener.onSessionStopped();
            }
        }
    }

    public static final void x(final long j, final SpeechRecognitionListener speechRecognitionListener, final boolean z, Object obj, SpeechRecognitionCanceledEventArgs speechRecognitionCanceledEventArgs) {
        SpeechRecognitionErrorType speechRecognitionErrorType;
        final CancellationDetails cancellationDetailsFromResult = CancellationDetails.fromResult(speechRecognitionCanceledEventArgs.getResult());
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "识别取消: " + cancellationDetailsFromResult.getReason() + ", 错误详情: " + cancellationDetailsFromResult.getErrorDetails());
        CancellationErrorCode errorCode = cancellationDetailsFromResult.getErrorCode();
        switch (errorCode == null ? -1 : WhenMappings.$EnumSwitchMapping$0[errorCode.ordinal()]) {
            case 1:
                speechRecognitionErrorType = SpeechRecognitionErrorType.AUTHENTICATION_FAILURE;
                break;
            case 2:
                speechRecognitionErrorType = SpeechRecognitionErrorType.CONNECTION_FAILURE;
                break;
            case 3:
                speechRecognitionErrorType = SpeechRecognitionErrorType.SERVICE_UNAVAILABLE;
                break;
            case 4:
                speechRecognitionErrorType = SpeechRecognitionErrorType.SERVICE_TIMEOUT;
                break;
            case 5:
                speechRecognitionErrorType = SpeechRecognitionErrorType.TOO_MANY_REQUESTS;
                break;
            case 6:
                speechRecognitionErrorType = SpeechRecognitionErrorType.FORBIDDEN;
                break;
            case 7:
                speechRecognitionErrorType = SpeechRecognitionErrorType.RUNTIME_ERROR;
                break;
            default:
                speechRecognitionErrorType = SpeechRecognitionErrorType.UNKNOWN_ERROR;
                break;
        }
        String string = cancellationDetailsFromResult.getErrorCode().toString();
        String errorDetails = cancellationDetailsFromResult.getErrorDetails();
        if (errorDetails == null) {
            errorDetails = "";
        }
        final SpeechRecognitionError speechRecognitionError = new SpeechRecognitionError(speechRecognitionErrorType, string, errorDetails);
        mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.i
            @Override // java.lang.Runnable
            public final void run() {
                SpeechRecognitionManager.y(j, speechRecognitionListener, cancellationDetailsFromResult, z, speechRecognitionError);
            }
        });
    }

    public static final void y(long j, SpeechRecognitionListener speechRecognitionListener, CancellationDetails cancellationDetails, boolean z, SpeechRecognitionError speechRecognitionError) {
        if (generation == j && listener == speechRecognitionListener) {
            if (cancellationDetails.getErrorCode() == CancellationErrorCode.AuthenticationFailure) {
                authToken = null;
                authRegion = null;
                SpeechTokenManager.INSTANCE.getInstance().clearCache();
            }
            if (z) {
                if (speechRecognitionListener != null) {
                    speechRecognitionListener.onError(speechRecognitionError);
                }
            } else {
                isRecognizing = false;
                BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new SpeechRecognitionManager$setupRecognizerEvents$1$5$1$1(speechRecognizer, j, speechRecognitionListener, speechRecognitionError, null), 3, (Object) null);
            }
        }
    }

    public static final void z(final long j, final SpeechRecognitionListener speechRecognitionListener, Object obj, SpeechRecognitionEventArgs speechRecognitionEventArgs) {
        com.microsoft.cognitiveservices.speech.SpeechRecognitionResult result = speechRecognitionEventArgs.getResult();
        String text = result.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (text.length() > 0) {
            String text2 = result.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            long j2 = 10000;
            final SpeechRecognitionResult speechRecognitionResult = new SpeechRecognitionResult(text2, result.getOffset().longValue() / j2, result.getDuration().longValue() / j2, null, false, 8, null);
            mainHandler.post(new Runnable() { // from class: com.mathsolvenow.panda.app.speech.j
                @Override // java.lang.Runnable
                public final void run() {
                    SpeechRecognitionManager.A(j, speechRecognitionListener, speechRecognitionResult);
                }
            });
        }
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final boolean F() {
        try {
            AudioRecord audioRecord2 = new AudioRecord(6, 16000, 16, 2, RangesKt.coerceAtLeast(AudioRecord.getMinBufferSize(16000, 16, 2), 3200));
            audioRecord = audioRecord2;
            if (audioRecord2.getState() != 1) {
                LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "AudioRecord 初始化失败");
                AudioRecord audioRecord3 = audioRecord;
                if (audioRecord3 != null) {
                    audioRecord3.release();
                }
                audioRecord = null;
                return false;
            }
            AudioRecord audioRecord4 = audioRecord;
            if (audioRecord4 != null) {
                audioRecord4.startRecording();
            }
            AudioRecord audioRecord5 = audioRecord;
            SpeechFallbackRecording speechFallbackRecording = fallbackRecording;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = pushStream;
            audioJob = BuildersKt.launch$default(scope, Dispatchers.getIO(), (CoroutineStart) null, new SpeechRecognitionManager$startAudioRecording$1(audioRecord5, speechFallbackRecording, objectRef, generation, listener, null), 2, (Object) null);
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "AudioRecord 启动成功");
            return true;
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "AudioRecord 创建异常: " + e.getMessage());
            AudioRecord audioRecord6 = audioRecord;
            if (audioRecord6 != null) {
                audioRecord6.release();
            }
            audioRecord = null;
            return false;
        }
    }

    public final void G(long expected, boolean hasFallback, Function2<? super Boolean, ? super String, Unit> callback) {
        SpeechRecognizer speechRecognizer2 = speechRecognizer;
        if (speechRecognizer2 == null) {
            return;
        }
        isTransitioning = true;
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new SpeechRecognitionManager$startSdkRecognizer$1(expected, hasFallback, callback, speechRecognizer2, null), 3, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(Continuation<? super Unit> continuation) {
        SpeechRecognitionManager$stopAudioRecording$1 speechRecognitionManager$stopAudioRecording$1;
        AudioRecord audioRecord2;
        SpeechFallbackRecording speechFallbackRecording;
        SpeechRecognitionListener speechRecognitionListener;
        long j;
        SpeechRecognitionListener speechRecognitionListener2;
        long j2;
        if (continuation instanceof SpeechRecognitionManager$stopAudioRecording$1) {
            speechRecognitionManager$stopAudioRecording$1 = (SpeechRecognitionManager$stopAudioRecording$1) continuation;
            int i = speechRecognitionManager$stopAudioRecording$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                speechRecognitionManager$stopAudioRecording$1.label = i - Integer.MIN_VALUE;
            } else {
                speechRecognitionManager$stopAudioRecording$1 = new SpeechRecognitionManager$stopAudioRecording$1(this, continuation);
            }
        } else {
            speechRecognitionManager$stopAudioRecording$1 = new SpeechRecognitionManager$stopAudioRecording$1(this, continuation);
        }
        Object objWithContext = speechRecognitionManager$stopAudioRecording$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = speechRecognitionManager$stopAudioRecording$1.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = speechRecognitionManager$stopAudioRecording$1.J$0;
                speechRecognitionListener = (SpeechRecognitionListener) speechRecognitionManager$stopAudioRecording$1.L$2;
                speechFallbackRecording = (SpeechFallbackRecording) speechRecognitionManager$stopAudioRecording$1.L$1;
                audioRecord2 = (AudioRecord) speechRecognitionManager$stopAudioRecording$1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = speechRecognitionManager$stopAudioRecording$1.J$0;
                speechRecognitionListener2 = (SpeechRecognitionListener) speechRecognitionManager$stopAudioRecording$1.L$0;
                ResultKt.throwOnFailure(objWithContext);
            }
            if (!((Boolean) objWithContext).booleanValue() && generation == j2 && listener == speechRecognitionListener2 && speechRecognitionListener2 != null) {
                speechRecognitionListener2.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "audio_capture_failed", "Audio recording unavailable"));
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objWithContext);
        audioRecord2 = audioRecord;
        Job job = audioJob;
        SpeechFallbackRecording speechFallbackRecording2 = fallbackRecording;
        SpeechRecognitionListener speechRecognitionListener3 = listener;
        long j3 = generation;
        audioRecord = null;
        audioJob = null;
        fallbackRecording = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        if (audioRecord2 != null) {
            try {
                audioRecord2.stop();
            } catch (Exception unused) {
            }
        }
        if (job != null) {
            speechRecognitionManager$stopAudioRecording$1.L$0 = audioRecord2;
            speechRecognitionManager$stopAudioRecording$1.L$1 = speechFallbackRecording2;
            speechRecognitionManager$stopAudioRecording$1.L$2 = speechRecognitionListener3;
            speechRecognitionManager$stopAudioRecording$1.J$0 = j3;
            speechRecognitionManager$stopAudioRecording$1.label = 1;
            if (job.join(speechRecognitionManager$stopAudioRecording$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        speechFallbackRecording = speechFallbackRecording2;
        speechRecognitionListener = speechRecognitionListener3;
        j = j3;
        if (audioRecord2 != null) {
            try {
                audioRecord2.release();
            } catch (Exception unused2) {
            }
        }
        CoroutineDispatcher io = Dispatchers.getIO();
        SpeechRecognitionManager$stopAudioRecording$closed$1 speechRecognitionManager$stopAudioRecording$closed$1 = new SpeechRecognitionManager$stopAudioRecording$closed$1(speechFallbackRecording, null);
        speechRecognitionManager$stopAudioRecording$1.L$0 = speechRecognitionListener;
        speechRecognitionManager$stopAudioRecording$1.L$1 = null;
        speechRecognitionManager$stopAudioRecording$1.L$2 = null;
        speechRecognitionManager$stopAudioRecording$1.J$0 = j;
        speechRecognitionManager$stopAudioRecording$1.label = 2;
        objWithContext = BuildersKt.withContext(io, speechRecognitionManager$stopAudioRecording$closed$1, speechRecognitionManager$stopAudioRecording$1);
        if (objWithContext == coroutine_suspended) {
            return coroutine_suspended;
        }
        speechRecognitionListener2 = speechRecognitionListener;
        j2 = j;
        if (!((Boolean) objWithContext).booleanValue()) {
            speechRecognitionListener2.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "audio_capture_failed", "Audio recording unavailable"));
        }
        return Unit.INSTANCE;
    }

    public final void configure(@NotNull String token, @NotNull String region, @NotNull Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(token, BidResponsed.KEY_TOKEN);
        Intrinsics.checkNotNullParameter(region, TtmlNode.TAG_REGION);
        Intrinsics.checkNotNullParameter(callback, "callback");
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "配置Speech SDK: region=" + region + ", language=" + currentLanguage);
        authToken = token;
        authRegion = region;
        callback.invoke(Boolean.TRUE, (Object) null);
    }

    public final void configureWithAutoToken(@NotNull Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(listener, configurationGeneration, callback, null), 3, (Object) null);
    }

    public final boolean isConfigured() {
        return (authToken == null || authRegion == null) ? false : true;
    }

    public final boolean isRecognizing() {
        return isRecognizing;
    }

    public final int l(byte[] buffer, int bytesRead) {
        int i = bytesRead / 2;
        if (i <= 0) {
            return 0;
        }
        double d = 0.0d;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = i2 * 2;
            double d2 = (buffer[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | (buffer[i3 + 1] << 8);
            d += d2 * d2;
        }
        return RangesKt.coerceIn((int) (Math.sqrt(d / ((double) i)) / ((double) 100)), 0, 100);
    }

    public final void m() {
        SpeechRecognizer speechRecognizer2 = speechRecognizer;
        AudioConfig audioConfig2 = audioConfig;
        PushAudioInputStream pushAudioInputStream = pushStream;
        speechRecognizer = null;
        audioConfig = null;
        pushStream = null;
        BuildersKt.launch$default(scope, Dispatchers.getIO(), (CoroutineStart) null, new SpeechRecognitionManager$cleanupSession$1(speechRecognizer2, audioConfig2, pushAudioInputStream, null), 2, (Object) null);
    }

    public final void n() {
        if (pendingStop) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "清除待停止请求（已自行停止）");
            pendingStop = false;
            Function2<? super Boolean, ? super String, Unit> function2 = pendingStopCallback;
            pendingStopCallback = null;
            if (function2 != null) {
                function2.invoke(Boolean.TRUE, (Object) null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final Object o(Function2<? super Boolean, ? super String, Unit> function2, File file, long j, boolean z, Continuation<? super Unit> continuation) {
        SpeechRecognitionManager$doStartRecognition$1 speechRecognitionManager$doStartRecognition$1;
        Function2<? super Boolean, ? super String, Unit> function3;
        SpeechRecognitionManager speechRecognitionManager;
        SpeechFallbackRecording speechFallbackRecording;
        SpeechRecognitionManager speechRecognitionManager2;
        String message;
        if (continuation instanceof SpeechRecognitionManager$doStartRecognition$1) {
            speechRecognitionManager$doStartRecognition$1 = (SpeechRecognitionManager$doStartRecognition$1) continuation;
            int i = speechRecognitionManager$doStartRecognition$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                speechRecognitionManager$doStartRecognition$1.label = i - Integer.MIN_VALUE;
            } else {
                speechRecognitionManager$doStartRecognition$1 = new SpeechRecognitionManager$doStartRecognition$1(this, continuation);
            }
        } else {
            speechRecognitionManager$doStartRecognition$1 = new SpeechRecognitionManager$doStartRecognition$1(this, continuation);
        }
        SpeechRecognitionManager$doStartRecognition$1 speechRecognitionManager$doStartRecognition$2 = speechRecognitionManager$doStartRecognition$1;
        Object objS = speechRecognitionManager$doStartRecognition$2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = speechRecognitionManager$doStartRecognition$2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                j = speechRecognitionManager$doStartRecognition$2.J$0;
                file = (File) speechRecognitionManager$doStartRecognition$2.L$2;
                function2 = (Function2) speechRecognitionManager$doStartRecognition$2.L$1;
                speechRecognitionManager2 = (SpeechRecognitionManager) speechRecognitionManager$doStartRecognition$2.L$0;
                try {
                    ResultKt.throwOnFailure(objS);
                } catch (Exception e) {
                    e = e;
                    SpeechRecognitionManager speechRecognitionManager3 = speechRecognitionManager2;
                    function3 = function2;
                    speechRecognitionManager = speechRecognitionManager3;
                    message = e.getMessage();
                    speechRecognitionManager$doStartRecognition$2.L$0 = null;
                    speechRecognitionManager$doStartRecognition$2.L$1 = null;
                    speechRecognitionManager$doStartRecognition$2.L$2 = null;
                    speechRecognitionManager$doStartRecognition$2.label = 2;
                    if (speechRecognitionManager.r(j, message, function3, speechRecognitionManager$doStartRecognition$2) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objS);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(objS);
        if (file != null) {
            try {
                speechFallbackRecording = new SpeechFallbackRecording(file);
            } catch (Exception e2) {
                e = e2;
                function3 = function2;
                speechRecognitionManager = this;
                message = e.getMessage();
                speechRecognitionManager$doStartRecognition$2.L$0 = null;
                speechRecognitionManager$doStartRecognition$2.L$1 = null;
                speechRecognitionManager$doStartRecognition$2.L$2 = null;
                speechRecognitionManager$doStartRecognition$2.label = 2;
                if (speechRecognitionManager.r(j, message, function3, speechRecognitionManager$doStartRecognition$2) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            speechFallbackRecording = null;
        }
        fallbackRecording = speechFallbackRecording;
        if (z && authToken != null && authRegion != null) {
            speechRecognitionManager$doStartRecognition$2.L$0 = this;
            speechRecognitionManager$doStartRecognition$2.L$1 = function2;
            speechRecognitionManager$doStartRecognition$2.L$2 = file;
            speechRecognitionManager$doStartRecognition$2.J$0 = j;
            speechRecognitionManager$doStartRecognition$2.label = 1;
            objS = s(j, speechRecognitionManager$doStartRecognition$2);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
            speechRecognitionManager2 = this;
        }
        if (!F()) {
            throw new IllegalStateException("AudioRecord unavailable");
        }
        isRecognizing = true;
        isTransitioning = false;
        function2.invoke(Boxing.boxBoolean(true), (Object) null);
        if (generation == j) {
            p();
        }
        return Unit.INSTANCE;
        if (((Boolean) objS).booleanValue()) {
            speechRecognitionManager2.G(j, file != null, function2);
        }
        return Unit.INSTANCE;
    }

    public final void p() {
        if (pendingStop) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "执行待停止请求");
            pendingStop = false;
            Function2<? super Boolean, ? super String, Unit> function2 = pendingStopCallback;
            pendingStopCallback = null;
            if (function2 == null) {
                function2 = new Function2() { // from class: com.mathsolvenow.panda.app.speech.g
                    public final Object invoke(Object obj, Object obj2) {
                        return SpeechRecognitionManager.q(((Boolean) obj).booleanValue(), (String) obj2);
                    }
                };
            }
            stopRecognition(function2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final Object r(long j, String str, Function2<? super Boolean, ? super String, Unit> function2, Continuation<? super Unit> continuation) {
        SpeechRecognitionManager$handleStartFailure$1 speechRecognitionManager$handleStartFailure$1;
        SpeechRecognitionManager speechRecognitionManager;
        if (continuation instanceof SpeechRecognitionManager$handleStartFailure$1) {
            speechRecognitionManager$handleStartFailure$1 = (SpeechRecognitionManager$handleStartFailure$1) continuation;
            int i = speechRecognitionManager$handleStartFailure$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                speechRecognitionManager$handleStartFailure$1.label = i - Integer.MIN_VALUE;
            } else {
                speechRecognitionManager$handleStartFailure$1 = new SpeechRecognitionManager$handleStartFailure$1(this, continuation);
            }
        } else {
            speechRecognitionManager$handleStartFailure$1 = new SpeechRecognitionManager$handleStartFailure$1(this, continuation);
        }
        Object obj = speechRecognitionManager$handleStartFailure$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = speechRecognitionManager$handleStartFailure$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (generation != j) {
                return Unit.INSTANCE;
            }
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "启动语音识别失败: " + str);
            if (fallbackRecording != null && (audioRecord != null || F())) {
                SpeechRecognitionListener speechRecognitionListener = listener;
                if (speechRecognitionListener != null) {
                    speechRecognitionListener.onError(new SpeechRecognitionError(SpeechRecognitionErrorType.RUNTIME_ERROR, "sdk_start_failed", "Speech SDK unavailable"));
                }
                isRecognizing = true;
                isTransitioning = false;
                function2.invoke(Boxing.boxBoolean(true), (Object) null);
                if (generation == j) {
                    p();
                }
                return Unit.INSTANCE;
            }
            isRecognizing = false;
            speechRecognitionManager$handleStartFailure$1.L$0 = this;
            speechRecognitionManager$handleStartFailure$1.L$1 = str;
            speechRecognitionManager$handleStartFailure$1.L$2 = function2;
            speechRecognitionManager$handleStartFailure$1.J$0 = j;
            speechRecognitionManager$handleStartFailure$1.label = 1;
            if (H(speechRecognitionManager$handleStartFailure$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            speechRecognitionManager = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = speechRecognitionManager$handleStartFailure$1.J$0;
            function2 = (Function2) speechRecognitionManager$handleStartFailure$1.L$2;
            str = (String) speechRecognitionManager$handleStartFailure$1.L$1;
            speechRecognitionManager = (SpeechRecognitionManager) speechRecognitionManager$handleStartFailure$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (generation != j) {
            return Unit.INSTANCE;
        }
        speechRecognitionManager.m();
        isTransitioning = false;
        function2.invoke(Boxing.boxBoolean(false), str);
        if (generation == j) {
            speechRecognitionManager.n();
        }
        return Unit.INSTANCE;
    }

    public final void release(@Nullable SpeechRecognitionListener callerListener) {
        if (callerListener == null || listener == callerListener) {
            generation++;
            configurationGeneration++;
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "释放Speech SDK资源");
            SpeechRecognizer speechRecognizer2 = speechRecognizer;
            AudioConfig audioConfig2 = audioConfig;
            PushAudioInputStream pushAudioInputStream = pushStream;
            AudioRecord audioRecord2 = audioRecord;
            Job job = audioJob;
            SpeechFallbackRecording speechFallbackRecording = fallbackRecording;
            speechRecognizer = null;
            audioConfig = null;
            pushStream = null;
            audioRecord = null;
            audioJob = null;
            fallbackRecording = null;
            isRecognizing = false;
            isTransitioning = false;
            pendingStop = false;
            pendingStopCallback = null;
            if (callerListener == null || listener == callerListener) {
                listener = null;
                authToken = null;
                authRegion = null;
            }
            if (audioRecord2 != null) {
                try {
                    audioRecord2.stop();
                } catch (Exception unused) {
                }
            }
            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(job, audioRecord2, speechRecognizer2, speechFallbackRecording, audioConfig2, pushAudioInputStream, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final Object s(long j, Continuation<? super Boolean> continuation) {
        SpeechRecognitionManager$prepareRecognizer$1 speechRecognitionManager$prepareRecognizer$1;
        SpeechRecognitionManager speechRecognitionManager;
        SpeechConfig speechConfig;
        if (continuation instanceof SpeechRecognitionManager$prepareRecognizer$1) {
            speechRecognitionManager$prepareRecognizer$1 = (SpeechRecognitionManager$prepareRecognizer$1) continuation;
            int i = speechRecognitionManager$prepareRecognizer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                speechRecognitionManager$prepareRecognizer$1.label = i - Integer.MIN_VALUE;
            } else {
                speechRecognitionManager$prepareRecognizer$1 = new SpeechRecognitionManager$prepareRecognizer$1(this, continuation);
            }
        } else {
            speechRecognitionManager$prepareRecognizer$1 = new SpeechRecognitionManager$prepareRecognizer$1(this, continuation);
        }
        Object obj = speechRecognitionManager$prepareRecognizer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = speechRecognitionManager$prepareRecognizer$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = authToken;
            Intrinsics.checkNotNull(str);
            String str2 = authRegion;
            Intrinsics.checkNotNull(str2);
            SpeechConfig speechConfigFromAuthorizationToken = SpeechConfig.fromAuthorizationToken(str, str2);
            speechConfigFromAuthorizationToken.setSpeechRecognitionLanguage(currentLanguage);
            PushAudioInputStream pushAudioInputStreamCreate = PushAudioInputStream.create(AudioStreamFormat.getWaveFormatPCM(16000L, (short) 16, (short) 1));
            pushStream = pushAudioInputStreamCreate;
            audioConfig = AudioConfig.fromStreamInput(pushAudioInputStreamCreate);
            speechRecognizer = new SpeechRecognizer(speechConfigFromAuthorizationToken, audioConfig);
            u();
            if (fallbackRecording != null) {
                return Boxing.boxBoolean(true);
            }
            if (F()) {
                return Boxing.boxBoolean(true);
            }
            PushAudioInputStream pushAudioInputStream = pushStream;
            if (pushAudioInputStream != null) {
                pushAudioInputStream.close();
            }
            pushStream = null;
            AudioConfig audioConfig2 = audioConfig;
            if (audioConfig2 != null) {
                audioConfig2.close();
            }
            audioConfig = AudioConfig.fromDefaultMicrophoneInput();
            SpeechRecognizer speechRecognizer2 = speechRecognizer;
            CoroutineDispatcher io = Dispatchers.getIO();
            SpeechRecognitionManager$prepareRecognizer$2 speechRecognitionManager$prepareRecognizer$2 = new SpeechRecognitionManager$prepareRecognizer$2(speechRecognizer2, null);
            speechRecognitionManager$prepareRecognizer$1.L$0 = this;
            speechRecognitionManager$prepareRecognizer$1.L$1 = speechConfigFromAuthorizationToken;
            speechRecognitionManager$prepareRecognizer$1.J$0 = j;
            speechRecognitionManager$prepareRecognizer$1.label = 1;
            if (BuildersKt.withContext(io, speechRecognitionManager$prepareRecognizer$2, speechRecognitionManager$prepareRecognizer$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            speechRecognitionManager = this;
            speechConfig = speechConfigFromAuthorizationToken;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j = speechRecognitionManager$prepareRecognizer$1.J$0;
            speechConfig = (SpeechConfig) speechRecognitionManager$prepareRecognizer$1.L$1;
            speechRecognitionManager = (SpeechRecognitionManager) speechRecognitionManager$prepareRecognizer$1.L$0;
            ResultKt.throwOnFailure(obj);
        }
        if (generation != j) {
            return Boxing.boxBoolean(false);
        }
        speechRecognizer = new SpeechRecognizer(speechConfig, audioConfig);
        speechRecognitionManager.u();
        return Boxing.boxBoolean(true);
    }

    public final void setLanguage(@NotNull String locale) {
        Intrinsics.checkNotNullParameter(locale, "locale");
        currentLanguage = locale;
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "设置识别语言: " + currentLanguage);
    }

    public final void setListener(@Nullable SpeechRecognitionListener listener2) {
        listener = listener2;
    }

    @RequiresPermission("android.permission.RECORD_AUDIO")
    public final void startRecognition(@Nullable File fallbackFile, boolean recognizeSpeech, @NotNull Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (isRecognizing || isTransitioning) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "正在识别或切换中，忽略重复启动，isRecognizing：" + isRecognizing + ",isTransitioning:" + isTransitioning);
            callback.invoke(Boolean.FALSE, "Already recognizing or transitioning");
            return;
        }
        if ((authToken == null || authRegion == null) && fallbackFile == null) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "未配置认证信息");
            callback.invoke(Boolean.FALSE, "Speech SDK not configured");
            return;
        }
        if (!recognizeSpeech && fallbackFile == null) {
            callback.invoke(Boolean.FALSE, "Audio output required");
            return;
        }
        long j = generation + 1;
        generation = j;
        isTransitioning = true;
        SpeechRecognizer speechRecognizer2 = speechRecognizer;
        if (speechRecognizer2 == null && audioRecord == null && audioJob == null) {
            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(j, callback, fallbackFile, recognizeSpeech, null), 3, (Object) null);
            return;
        }
        LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "检测到残留资源，先异步清理后再启动");
        isTransitioning = true;
        BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(speechRecognizer2, j, callback, fallbackFile, recognizeSpeech, null), 3, (Object) null);
    }

    public final void stopRecognition(@NotNull Function2<? super Boolean, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!isRecognizing && !isTransitioning) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "未在识别中，忽略停止操作");
            callback.invoke(Boolean.TRUE, (Object) null);
        } else if (isTransitioning) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "正在切换中，记录待停止请求，transition完成后自动执行");
            pendingStop = true;
            pendingStopCallback = callback;
        } else {
            isTransitioning = true;
            BuildersKt.launch$default(scope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(fallbackRecording != null, generation, speechRecognizer, callback, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(SpeechRecognizer speechRecognizer2, Continuation<? super Unit> continuation) {
        SpeechRecognitionManager$safeStopRecognizer$1 speechRecognitionManager$safeStopRecognizer$1;
        if (continuation instanceof SpeechRecognitionManager$safeStopRecognizer$1) {
            speechRecognitionManager$safeStopRecognizer$1 = (SpeechRecognitionManager$safeStopRecognizer$1) continuation;
            int i = speechRecognitionManager$safeStopRecognizer$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                speechRecognitionManager$safeStopRecognizer$1.label = i - Integer.MIN_VALUE;
            } else {
                speechRecognitionManager$safeStopRecognizer$1 = new SpeechRecognitionManager$safeStopRecognizer$1(this, continuation);
            }
        } else {
            speechRecognitionManager$safeStopRecognizer$1 = new SpeechRecognitionManager$safeStopRecognizer$1(this, continuation);
        }
        Object obj = speechRecognitionManager$safeStopRecognizer$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = speechRecognitionManager$safeStopRecognizer$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                if (speechRecognizer2 == null) {
                    return Unit.INSTANCE;
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                SpeechRecognitionManager$safeStopRecognizer$2 speechRecognitionManager$safeStopRecognizer$2 = new SpeechRecognitionManager$safeStopRecognizer$2(speechRecognizer2, null);
                speechRecognitionManager$safeStopRecognizer$1.label = 1;
                if (BuildersKt.withContext(io, speechRecognitionManager$safeStopRecognizer$2, speechRecognitionManager$safeStopRecognizer$1) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            LogUtils.INSTANCE.debugInfo("SpeechRecognitionManager", "安全停止recognizer异常(已忽略): " + e.getMessage());
        }
        return Unit.INSTANCE;
    }

    public final void u() {
        final long j = generation;
        final SpeechRecognitionListener speechRecognitionListener = listener;
        final boolean z = fallbackRecording != null;
        SpeechRecognizer speechRecognizer2 = speechRecognizer;
        if (speechRecognizer2 != null) {
            speechRecognizer2.recognizing.addEventListener(new EventHandler() { // from class: com.mathsolvenow.panda.app.speech.a
                public final void onEvent(Object obj, Object obj2) {
                    SpeechRecognitionManager.z(j, speechRecognitionListener, obj, (SpeechRecognitionEventArgs) obj2);
                }
            });
            speechRecognizer2.recognized.addEventListener(new EventHandler() { // from class: com.mathsolvenow.panda.app.speech.c
                public final void onEvent(Object obj, Object obj2) {
                    SpeechRecognitionManager.B(j, speechRecognitionListener, obj, (SpeechRecognitionEventArgs) obj2);
                }
            });
            ((Recognizer) speechRecognizer2).sessionStarted.addEventListener(new EventHandler() { // from class: com.mathsolvenow.panda.app.speech.d
                public final void onEvent(Object obj, Object obj2) {
                    SpeechRecognitionManager.D(j, speechRecognitionListener, obj, (SessionEventArgs) obj2);
                }
            });
            ((Recognizer) speechRecognizer2).sessionStopped.addEventListener(new EventHandler() { // from class: com.mathsolvenow.panda.app.speech.e
                public final void onEvent(Object obj, Object obj2) {
                    SpeechRecognitionManager.v(j, speechRecognitionListener, z, obj, (SessionEventArgs) obj2);
                }
            });
            speechRecognizer2.canceled.addEventListener(new EventHandler() { // from class: com.mathsolvenow.panda.app.speech.f
                public final void onEvent(Object obj, Object obj2) {
                    SpeechRecognitionManager.x(j, speechRecognitionListener, z, obj, (SpeechRecognitionCanceledEventArgs) obj2);
                }
            });
        }
    }
}
