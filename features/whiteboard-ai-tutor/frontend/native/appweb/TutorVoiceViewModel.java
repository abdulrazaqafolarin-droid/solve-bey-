package com.mathsolvenow.panda.ui.appweb;

import android.util.Base64;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonObject;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.KtxKt;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.network.DoHDnsProvider;
import com.mathsolvenow.panda.app.network.V9HeaderInterceptor;
import com.mathsolvenow.panda.app.network.flashcards.FlashcardsHeaders;
import com.mathsolvenow.panda.app.speech.SimpleSpeechRecognitionListener;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionError;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionManager;
import com.mathsolvenow.panda.app.speech.SpeechRecognitionResult;
import com.mathsolvenow.panda.app.speech.SpeechTokenManager;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mathsolvenow.panda.app.util.LanguageUtil;
import com.mathsolvenow.panda.config.FirebaseConfigKeys;
import com.mathsolvenow.panda.config.FirebaseConfigManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSchemeDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.microsoft.cognitiveservices.speech.SpeechConfig;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okhttp3.Cache;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TutorVoiceViewModel.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0012\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001WB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010!\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b!\u0010\"J7\u0010#\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u0012H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u0003J(\u0010*\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u000b2\b\b\u0002\u0010,\u001a\u00020\u000e¢\u0006\u0004\b-\u0010.Je\u00106\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u00122\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e002\u0018\u00103\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000b022\u001e\u00105\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b04\u0012\u0004\u0012\u00020\u000b04¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0012¢\u0006\u0004\b8\u00109J\u0015\u0010:\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020\u0012¢\u0006\u0004\b:\u00109J\r\u0010;\u001a\u00020\u000b¢\u0006\u0004\b;\u0010\u0003J\r\u0010<\u001a\u00020\u000b¢\u0006\u0004\b<\u0010\u0003J\u000f\u0010=\u001a\u00020\u000bH\u0014¢\u0006\u0004\b=\u0010\u0003R\u0018\u0010>\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010B\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010FR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00120H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR,\u0010M\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010L\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000e0O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00020\u000e0R8\u0006¢\u0006\f\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V¨\u0006X"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;", "current", "Lcom/mathsolvenow/panda/app/speech/SimpleSpeechRecognitionListener;", "g", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;)Lcom/mathsolvenow/panda/app/speech/SimpleSpeechRecognitionListener;", "Ljava/io/File;", "output", "", "e", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;Ljava/io/File;)V", "", "recognizeSpeech", "l", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;Ljava/io/File;Z)V", "", MimeTypes.BASE_TYPE_TEXT, "f", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;Ljava/lang/String;)V", "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;)Z", "suffix", "Lcom/google/gson/JsonObject;", DataSchemeDataSource.SCHEME_DATA, "j", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;Ljava/lang/String;Lcom/google/gson/JsonObject;)V", "status", "stage", "code", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/google/gson/JsonObject;", "i", "(Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "clear", "", "bytes", BidResponsed.KEY_TOKEN, "uid", "o", "([BLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apiOnly", "prepare", "(Z)V", "id", "Lkotlin/Function0;", "valid", "Lkotlin/Function2;", "emit", "Lkotlin/Function1;", "permission", "start", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "stop", "(Ljava/lang/String;)V", "cancel", "interrupt", "resetDocument", "onCleared", "session", "Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;", "speechListener", "Lcom/mathsolvenow/panda/app/speech/SimpleSpeechRecognitionListener;", "file", "Ljava/io/File;", "Lkotlinx/coroutines/Job;", "work", "Lkotlinx/coroutines/Job;", "timeout", "", "usedIds", "Ljava/util/Set;", "Lkotlinx/coroutines/Deferred;", "Lkotlin/Pair;", "preparation", "Lkotlinx/coroutines/Deferred;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "mutableStarting", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "starting", "Lkotlinx/coroutines/flow/StateFlow;", "getStarting", "()Lkotlinx/coroutines/flow/StateFlow;", "Session", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTutorVoiceViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TutorVoiceViewModel.kt\ncom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 OkHttpClient.kt\nokhttp3/OkHttpClient$Builder\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,311:1\n1#2:312\n563#3:313\n426#4,11:314\n*S KotlinDebug\n*F\n+ 1 TutorVoiceViewModel.kt\ncom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel\n*L\n276#1:313\n283#1:314,11\n*E\n"})
public final class TutorVoiceViewModel extends ViewModel {

    @Nullable
    private File file;

    @NotNull
    private final MutableStateFlow<Boolean> mutableStarting;

    @Nullable
    private Deferred<Pair<String, String>> preparation;

    @Nullable
    private Session session;

    @Nullable
    private SimpleSpeechRecognitionListener speechListener;

    @NotNull
    private final StateFlow<Boolean> starting;

    @Nullable
    private Job timeout;

    @NotNull
    private final Set<String> usedIds = new LinkedHashSet();

    @Nullable
    private Job work;

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$prepare$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorVoiceViewModel.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$prepare$1", f = "TutorVoiceViewModel.kt", i = {1}, l = {70, 73}, m = "invokeSuspend", n = {BidResponsed.KEY_TOKEN}, s = {"L$0"})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
        Object L$0;
        int label;

        /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$prepare$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: TutorVoiceViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
        @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$prepare$1$1", f = "TutorVoiceViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class C00331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Pair<String, String> $token;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00331(Pair<String, String> pair, Continuation<? super C00331> continuation) {
                super(2, continuation);
                this.$token = pair;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00331(this.$token, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                SpeechConfig speechConfigFromAuthorizationToken = SpeechConfig.fromAuthorizationToken((String) this.$token.getFirst(), (String) this.$token.getSecond());
                try {
                    speechConfigFromAuthorizationToken.setSpeechRecognitionLanguage(LanguageUtil.INSTANCE.getSpeechLocale());
                    Unit unit = Unit.INSTANCE;
                    AutoCloseableKt.closeFinally(speechConfigFromAuthorizationToken, (Throwable) null);
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AutoCloseableKt.closeFinally(speechConfigFromAuthorizationToken, th);
                        throw th2;
                    }
                }
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            Pair pair = null;
            try {
                if (i != 0) {
                    if (i == 1) {
                        ResultKt.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        Pair pair2 = (Pair) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        pair = pair2;
                    }
                    return pair;
                }
                ResultKt.throwOnFailure(obj);
                SpeechTokenManager companion = SpeechTokenManager.INSTANCE.getInstance();
                this.label = 1;
                obj = companion.getSpeechToken(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                Pair pair3 = (Pair) obj;
                if (pair3 == null) {
                    return null;
                }
                CoroutineDispatcher io = Dispatchers.getIO();
                C00331 c00331 = new C00331(pair3, null);
                this.L$0 = pair3;
                this.label = 2;
                if (BuildersKt.withContext(io, c00331, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                pair = pair3;
                return pair;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception unused) {
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$stop$1, reason: invalid class name */
    /* JADX INFO: compiled from: TutorVoiceViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$stop$1", f = "TutorVoiceViewModel.kt", i = {}, l = {180}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Session $current;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Session session, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$current = session;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return TutorVoiceViewModel.this.new AnonymousClass1(this.$current, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (TutorVoiceViewModel.this.d(this.$current)) {
                TutorVoiceViewModel.this.i(this.$current, "Done", "failure", "recognition", "stt_timeout");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public TutorVoiceViewModel() {
        MutableStateFlow<Boolean> MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.mutableStarting = MutableStateFlow;
        this.starting = FlowKt.asStateFlow(MutableStateFlow);
    }

    private final void clear() {
        this.session = null;
        this.mutableStarting.setValue(Boolean.FALSE);
        Deferred<Pair<String, String>> deferred = this.preparation;
        if (deferred != null) {
            Job.DefaultImpls.cancel$default(deferred, (CancellationException) null, 1, (Object) null);
        }
        this.preparation = null;
        Job job = this.timeout;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.timeout = null;
        Job job2 = this.work;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        this.work = null;
        SimpleSpeechRecognitionListener simpleSpeechRecognitionListener = this.speechListener;
        if (simpleSpeechRecognitionListener != null) {
            SpeechRecognitionManager.INSTANCE.release(simpleSpeechRecognitionListener);
        }
        this.speechListener = null;
        File file = this.file;
        if (file != null) {
            file.delete();
        }
        this.file = null;
    }

    public static final Unit k(TutorVoiceViewModel tutorVoiceViewModel, Session session, boolean z) {
        if (!tutorVoiceViewModel.d(session)) {
            return Unit.INSTANCE;
        }
        if (!z) {
            tutorVoiceViewModel.i(session, "Started", "denied", "permission", "microphone_denied");
            return Unit.INSTANCE;
        }
        try {
            tutorVoiceViewModel.mutableStarting.setValue(Boolean.TRUE);
            File fileCreateTempFile = File.createTempFile("tutor-voice-", ".wav", KtxKt.getAppContext().getCacheDir());
            tutorVoiceViewModel.file = fileCreateTempFile;
            SimpleSpeechRecognitionListener simpleSpeechRecognitionListenerG = tutorVoiceViewModel.g(session);
            tutorVoiceViewModel.speechListener = simpleSpeechRecognitionListenerG;
            SpeechRecognitionManager speechRecognitionManager = SpeechRecognitionManager.INSTANCE;
            speechRecognitionManager.setListener(simpleSpeechRecognitionListenerG);
            speechRecognitionManager.setLanguage(LanguageUtil.INSTANCE.getSpeechLocale());
            tutorVoiceViewModel.work = BuildersKt.launch$default(ViewModelKt.getViewModelScope(tutorVoiceViewModel), (CoroutineContext) null, (CoroutineStart) null, new TutorVoiceViewModel$start$1$1(tutorVoiceViewModel, session, null), 3, (Object) null);
            tutorVoiceViewModel.timeout = BuildersKt.launch$default(ViewModelKt.getViewModelScope(tutorVoiceViewModel), (CoroutineContext) null, (CoroutineStart) null, new TutorVoiceViewModel$start$1$2(tutorVoiceViewModel, null), 3, (Object) null);
            Intrinsics.checkNotNull(fileCreateTempFile);
            tutorVoiceViewModel.e(session, fileCreateTempFile);
        } catch (Exception unused) {
            tutorVoiceViewModel.i(session, "Started", "unavailable", "capture", "recorder_start_failed");
        }
        return Unit.INSTANCE;
    }

    public static final Unit m(TutorVoiceViewModel tutorVoiceViewModel, Session session, boolean z, String str) {
        if (!tutorVoiceViewModel.d(session)) {
            return Unit.INSTANCE;
        }
        if (!z) {
            tutorVoiceViewModel.i(session, "Started", "unavailable", "capture", "recorder_start_failed");
            return Unit.INSTANCE;
        }
        Job job = tutorVoiceViewModel.work;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        tutorVoiceViewModel.work = null;
        session.h(true);
        tutorVoiceViewModel.mutableStarting.setValue(Boolean.FALSE);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("mimeType", "audio/wav");
        Unit unit = Unit.INSTANCE;
        tutorVoiceViewModel.j(session, "Started", jsonObject);
        return Unit.INSTANCE;
    }

    public static final Unit n(TutorVoiceViewModel tutorVoiceViewModel, Session session, boolean z, String str) {
        if (!tutorVoiceViewModel.d(session)) {
            return Unit.INSTANCE;
        }
        tutorVoiceViewModel.work = BuildersKt.launch$default(ViewModelKt.getViewModelScope(tutorVoiceViewModel), (CoroutineContext) null, (CoroutineStart) null, new TutorVoiceViewModel$stop$2$1(tutorVoiceViewModel, session, z, null), 3, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void prepare$default(TutorVoiceViewModel tutorVoiceViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = FirebaseConfigManager.INSTANCE.getBoolean(FirebaseConfigKeys.TUTOR_HOME_VOICE_STT_API_ONLY);
        }
        tutorVoiceViewModel.prepare(z);
    }

    public final void cancel(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Session session = this.session;
        if (Intrinsics.areEqual(session != null ? session.getId() : null, id)) {
            clear();
        }
    }

    public final boolean d(Session value) {
        return this.session == value && ((Boolean) value.g().invoke()).booleanValue();
    }

    public final void e(Session current, File output) {
        if (!current.getApiOnly()) {
            prepare(current.getApiOnly());
            BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new TutorVoiceViewModel$beginRecognition$1(this, current, output, null), 3, (Object) null);
            return;
        }
        Deferred<Pair<String, String>> deferred = this.preparation;
        if (deferred != null) {
            Job.DefaultImpls.cancel$default(deferred, (CancellationException) null, 1, (Object) null);
        }
        this.preparation = null;
        l(current, output, false);
    }

    public final void f(Session current, String text) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty(MimeTypes.BASE_TYPE_TEXT, text);
        jsonObject.addProperty("mimeType", "audio/wav");
        Unit unit = Unit.INSTANCE;
        j(current, "Done", jsonObject);
        clear();
    }

    public final SimpleSpeechRecognitionListener g(final Session current) {
        return new SimpleSpeechRecognitionListener() { // from class: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$createListener$1
            @Override // com.mathsolvenow.panda.app.speech.SimpleSpeechRecognitionListener, com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
            public void onError(SpeechRecognitionError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                if (this.a.d(current)) {
                    current.getResult().markFailed();
                    if (Intrinsics.areEqual(error.getErrorCode(), "audio_capture_failed")) {
                        TutorVoiceViewModel tutorVoiceViewModel = this.a;
                        TutorVoiceViewModel.Session session = current;
                        tutorVoiceViewModel.i(session, session.getRecording() ? "Done" : "Started", "failure", "capture", "recorder_failed");
                    }
                }
            }

            @Override // com.mathsolvenow.panda.app.speech.SpeechRecognitionListener
            public void onRecognized(SpeechRecognitionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (this.a.d(current)) {
                    current.getResult().append(result.getText());
                }
            }
        };
    }

    @NotNull
    public final StateFlow<Boolean> getStarting() {
        return this.starting;
    }

    public final JsonObject h(String status, String stage, String code) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("error", code);
        jsonObject.addProperty("errorCode", code);
        jsonObject.addProperty("status", status);
        jsonObject.addProperty("stage", stage);
        return jsonObject;
    }

    public final void i(Session value, String suffix, String status, String stage, String code) {
        LogUtils.INSTANCE.warnInfo("TutorVoice", "stage=" + stage + " status=" + status + " code=" + code);
        j(value, suffix, h(status, stage, code));
        clear();
    }

    public final void interrupt() {
        Session session = this.session;
        if (session != null) {
            j(session, "Done", h("interrupted", "capture", "interrupted"));
        }
        clear();
    }

    public final void j(Session value, String suffix, JsonObject data) {
        if (d(value)) {
            data.addProperty("id", value.getId());
            value.b().invoke("__aiTutorNativeBridgeRecording" + suffix, data);
        }
    }

    public final void l(final Session current, File output, boolean recognizeSpeech) {
        SpeechRecognitionManager.INSTANCE.startRecognition(output, recognizeSpeech, new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.y1
            public final Object invoke(Object obj, Object obj2) {
                return TutorVoiceViewModel.m(this.a, current, ((Boolean) obj).booleanValue(), (String) obj2);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object o(byte[] bArr, String str, final String str2, Continuation<? super String> continuation) {
        TutorVoiceViewModel$transcribe$1 tutorVoiceViewModel$transcribe$1;
        if (continuation instanceof TutorVoiceViewModel$transcribe$1) {
            tutorVoiceViewModel$transcribe$1 = (TutorVoiceViewModel$transcribe$1) continuation;
            int i = tutorVoiceViewModel$transcribe$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                tutorVoiceViewModel$transcribe$1.label = i - Integer.MIN_VALUE;
            } else {
                tutorVoiceViewModel$transcribe$1 = new TutorVoiceViewModel$transcribe$1(this, continuation);
            }
        } else {
            tutorVoiceViewModel$transcribe$1 = new TutorVoiceViewModel$transcribe$1(this, continuation);
        }
        Object result = tutorVoiceViewModel$transcribe$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = tutorVoiceViewModel$transcribe$1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(result);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("audioBase64", Base64.encodeToString(bArr, 2));
            jsonObject.addProperty("mimeType", "audio/wav");
            OkHttpClient.Builder builderCallTimeout = new OkHttpClient.Builder().cache((Cache) null).followRedirects(false).followSslRedirects(false).addInterceptor(new V9HeaderInterceptor()).addInterceptor(new Interceptor() { // from class: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$transcribe$$inlined$-addInterceptor$1
                @NotNull
                public final Response intercept(@NotNull Interceptor.Chain chain) {
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    return chain.proceed(chain.request().newBuilder().header("x-solvely-device-id", str2).header("deviceId", str2).build());
                }
            }).callTimeout(25L, TimeUnit.SECONDS);
            Dns dns = DoHDnsProvider.INSTANCE.getDns();
            if (dns != null) {
                builderCallTimeout.dns(dns);
            }
            OkHttpClient okHttpClientBuild = builderCallTimeout.build();
            Request.Builder builderHeader = new Request.Builder().url(StringsKt.trimEnd(AppUrlConfig.INSTANCE.getPURCHASE_INFO_API_URL(), new char[]{'/'}) + "/solveNowServer/tutor/stt").header(FlashcardsHeaders.AUTHORIZATION, "Bearer " + str);
            RequestBody.Companion companion = RequestBody.Companion;
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Request requestBuild = builderHeader.post(companion.create(string, MediaType.Companion.get("application/json"))).build();
            tutorVoiceViewModel$transcribe$1.L$0 = okHttpClientBuild;
            tutorVoiceViewModel$transcribe$1.L$1 = requestBuild;
            tutorVoiceViewModel$transcribe$1.label = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(tutorVoiceViewModel$transcribe$1), 1);
            cancellableContinuationImpl.initCancellability();
            final Call callNewCall = okHttpClientBuild.newCall(requestBuild);
            cancellableContinuationImpl.invokeOnCancellation(new Function1<Throwable, Unit>() { // from class: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$transcribe$raw$1$1
                public final void a(Throwable th) {
                    callNewCall.cancel();
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    a((Throwable) obj);
                    return Unit.INSTANCE;
                }
            });
            FirebasePerfOkHttpClient.enqueue(callNewCall, new Callback() { // from class: com.mathsolvenow.panda.ui.appweb.TutorVoiceViewModel$transcribe$raw$1$2
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (cancellableContinuationImpl.isActive()) {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion2 = Result.Companion;
                        cancellableContinuation.resumeWith(Result.constructor-impl(ResultKt.createFailure(TutorSttResponse.INSTANCE.networkFailure(e))));
                    }
                }

                public void onResponse(Call call, Response response) {
                    BufferedSource bufferedSourceSource;
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    try {
                        CancellableContinuation<String> cancellableContinuation = cancellableContinuationImpl;
                        try {
                            if (!cancellableContinuation.isActive()) {
                                CloseableKt.closeFinally(response, (Throwable) null);
                                return;
                            }
                            if (!response.isSuccessful()) {
                                throw TutorSttResponse.INSTANCE.httpFailure(response.code());
                            }
                            ResponseBody responseBodyBody = response.body();
                            if (responseBodyBody == null || (bufferedSourceSource = responseBodyBody.source()) == null) {
                                throw new TutorVoiceFailure("stt_empty_response", null, 2, null);
                            }
                            if (bufferedSourceSource.request(262145L)) {
                                throw new TutorVoiceFailure("stt_response_too_large", null, 2, null);
                            }
                            String utf8 = bufferedSourceSource.readUtf8();
                            if (cancellableContinuation.isActive()) {
                                cancellableContinuation.resumeWith(Result.constructor-impl(utf8));
                            }
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(response, (Throwable) null);
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(response, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e) {
                        TutorVoiceFailure tutorVoiceFailureNetworkFailure = e instanceof IOException ? TutorSttResponse.INSTANCE.networkFailure((IOException) e) : new TutorVoiceFailure("stt_invalid_response", null, 2, null);
                        if (cancellableContinuationImpl.isActive()) {
                            CancellableContinuation<String> cancellableContinuation2 = cancellableContinuationImpl;
                            Result.Companion companion2 = Result.Companion;
                            cancellableContinuation2.resumeWith(Result.constructor-impl(ResultKt.createFailure(tutorVoiceFailureNetworkFailure)));
                        }
                    }
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(tutorVoiceViewModel$transcribe$1);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        return TutorSttResponse.INSTANCE.text((String) result);
    }

    public void onCleared() {
        clear();
    }

    public final void prepare(boolean apiOnly) {
        if (apiOnly) {
            return;
        }
        Deferred<Pair<String, String>> deferred = this.preparation;
        if (deferred == null || !deferred.isActive()) {
            if (deferred == null || !deferred.isCompleted() || SpeechTokenManager.INSTANCE.getInstance().isTokenExpiringSoon()) {
                this.preparation = BuildersKt.async$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(null), 3, (Object) null);
            }
        }
    }

    public final void resetDocument() {
        clear();
        this.usedIds.clear();
    }

    public final void start(@NotNull String id, @NotNull String uid, @NotNull Function0<Boolean> valid, @NotNull Function2<? super String, ? super JsonObject, Unit> emit, @NotNull Function1<? super Function1<? super Boolean, Unit>, Unit> permission) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(valid, "valid");
        Intrinsics.checkNotNullParameter(emit, "emit");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (this.session == null && ((Boolean) valid.invoke()).booleanValue() && this.usedIds.size() < 128 && this.usedIds.add(id)) {
            final Session session = new Session(id, uid, valid, emit, FirebaseConfigManager.INSTANCE.getBoolean(FirebaseConfigKeys.TUTOR_HOME_VOICE_STT_API_ONLY), false, null, 96, null);
            this.session = session;
            permission.invoke(new Function1() { // from class: com.mathsolvenow.panda.ui.appweb.x1
                public final Object invoke(Object obj) {
                    return TutorVoiceViewModel.k(this.a, session, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    public final void stop(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        final Session session = this.session;
        if (session != null) {
            if (!Intrinsics.areEqual(session.getId(), id) || !session.getRecording() || !d(session)) {
                session = null;
            }
            if (session == null) {
                return;
            }
            session.h(false);
            Job job = this.timeout;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.timeout = BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(session, null), 3, (Object) null);
            SpeechRecognitionManager.INSTANCE.stopRecognition(new Function2() { // from class: com.mathsolvenow.panda.ui.appweb.z1
                public final Object invoke(Object obj, Object obj2) {
                    return TutorVoiceViewModel.n(this.a, session, ((Boolean) obj).booleanValue(), (String) obj2);
                }
            });
        }
    }

    /* JADX INFO: compiled from: TutorVoiceViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0082\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b \u0010!R)\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001d\u0010$R\u0017\u0010\f\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001a\u0010'R\"\u0010\r\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b\"\u0010'\"\u0004\b(\u0010)R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b%\u0010+¨\u0006,"}, d2 = {"Lcom/mathsolvenow/panda/ui/appweb/TutorVoiceViewModel$Session;", "", "", "id", "uid", "Lkotlin/Function0;", "", "valid", "Lkotlin/Function2;", "Lcom/google/gson/JsonObject;", "", "emit", "apiOnly", "recording", "Lcom/mathsolvenow/panda/ui/appweb/TutorSpeechResult;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;ZZLcom/mathsolvenow/panda/ui/appweb/TutorSpeechResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/jvm/functions/Function2;", "()Lkotlin/jvm/functions/Function2;", "e", "Z", "()Z", "h", "(Z)V", "Lcom/mathsolvenow/panda/ui/appweb/TutorSpeechResult;", "()Lcom/mathsolvenow/panda/ui/appweb/TutorSpeechResult;", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Session {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String uid;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function0<Boolean> valid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Function2<String, JsonObject, Unit> emit;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean apiOnly;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public boolean recording;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final TutorSpeechResult result;

        /* JADX WARN: Multi-variable type inference failed */
        public Session(@NotNull String str, @NotNull String str2, @NotNull Function0<Boolean> function0, @NotNull Function2<? super String, ? super JsonObject, Unit> function2, boolean z, boolean z2, @NotNull TutorSpeechResult tutorSpeechResult) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "uid");
            Intrinsics.checkNotNullParameter(function0, "valid");
            Intrinsics.checkNotNullParameter(function2, "emit");
            Intrinsics.checkNotNullParameter(tutorSpeechResult, "result");
            this.id = str;
            this.uid = str2;
            this.valid = function0;
            this.emit = function2;
            this.apiOnly = z;
            this.recording = z2;
            this.result = tutorSpeechResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getApiOnly() {
            return this.apiOnly;
        }

        @NotNull
        public final Function2<String, JsonObject, Unit> b() {
            return this.emit;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getRecording() {
            return this.recording;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final TutorSpeechResult getResult() {
            return this.result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Session)) {
                return false;
            }
            Session session = (Session) other;
            return Intrinsics.areEqual(this.id, session.id) && Intrinsics.areEqual(this.uid, session.uid) && Intrinsics.areEqual(this.valid, session.valid) && Intrinsics.areEqual(this.emit, session.emit) && this.apiOnly == session.apiOnly && this.recording == session.recording && Intrinsics.areEqual(this.result, session.result);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final String getUid() {
            return this.uid;
        }

        @NotNull
        public final Function0<Boolean> g() {
            return this.valid;
        }

        public final void h(boolean z) {
            this.recording = z;
        }

        public int hashCode() {
            return (((((((((((this.id.hashCode() * 31) + this.uid.hashCode()) * 31) + this.valid.hashCode()) * 31) + this.emit.hashCode()) * 31) + Boolean.hashCode(this.apiOnly)) * 31) + Boolean.hashCode(this.recording)) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "Session(id=" + this.id + ", uid=" + this.uid + ", valid=" + this.valid + ", emit=" + this.emit + ", apiOnly=" + this.apiOnly + ", recording=" + this.recording + ", result=" + this.result + ")";
        }

        public /* synthetic */ Session(String str, String str2, Function0 function0, Function2 function2, boolean z, boolean z2, TutorSpeechResult tutorSpeechResult, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, function0, function2, z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? new TutorSpeechResult() : tutorSpeechResult);
        }
    }
}
