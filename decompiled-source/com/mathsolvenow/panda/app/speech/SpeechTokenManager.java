package com.mathsolvenow.panda.app.speech;

import android.util.Base64;
import com.inmobi.media.core.config.models.CrashConfig;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.BuildConfig;
import com.mathsolvenow.panda.app.network.NetworkApi;
import com.mathsolvenow.panda.app.speech.api.SpeechApiService;
import com.mathsolvenow.panda.app.speech.model.SpeechToken;
import com.mathsolvenow.panda.app.util.AppConstantInfo;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import retrofit2.Response;

/* JADX INFO: compiled from: SpeechTokenManager.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 !2\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\r\u0010\nJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001f¨\u0006\""}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechTokenManager;", "", "<init>", "()V", "Lkotlin/Pair;", "", "getSpeechToken", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isTokenExpiringSoon", "()Z", "", "clearCache", "e", BidResponsed.KEY_TOKEN, "", "f", "(Ljava/lang/String;)J", "Lcom/mathsolvenow/panda/app/speech/model/SpeechToken;", "a", "Lcom/mathsolvenow/panda/app/speech/model/SpeechToken;", "cachedToken", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "J", "tokenExpireTimeMs", "Lcom/mathsolvenow/panda/app/speech/api/SpeechApiService;", "c", "Lkotlin/Lazy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/mathsolvenow/panda/app/speech/api/SpeechApiService;", "apiService", "()Ljava/lang/String;", "apiKey", "Companion", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SpeechTokenManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public static volatile SpeechTokenManager d;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    public SpeechToken cachedToken;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long tokenExpireTimeMs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final Lazy apiService;

    /* JADX INFO: compiled from: SpeechTokenManager.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\r\u001a\u00020\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/mathsolvenow/panda/app/speech/SpeechTokenManager$Companion;", "", "<init>", "()V", "TAG", "", "BASE_URL_PROD", "BASE_URL_DEBUG", "TOKEN_EXPIRING_SOON_MS", "", "TOKEN_REFRESH_BUFFER_MS", "instance", "Lcom/mathsolvenow/panda/app/speech/SpeechTokenManager;", "getInstance", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpeechTokenManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpeechTokenManager.kt\ncom/mathsolvenow/panda/app/speech/SpeechTokenManager$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final SpeechTokenManager getInstance() {
            SpeechTokenManager speechTokenManager = SpeechTokenManager.d;
            if (speechTokenManager == null) {
                synchronized (this) {
                    speechTokenManager = SpeechTokenManager.d;
                    if (speechTokenManager == null) {
                        speechTokenManager = new SpeechTokenManager(null);
                        SpeechTokenManager.d = speechTokenManager;
                    }
                }
            }
            return speechTokenManager;
        }

        public Companion() {
        }
    }

    /* JADX INFO: renamed from: com.mathsolvenow.panda.app.speech.SpeechTokenManager$getSpeechToken$2, reason: invalid class name */
    /* JADX INFO: compiled from: SpeechTokenManager.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.mathsolvenow.panda.app.speech.SpeechTokenManager$getSpeechToken$2", f = "SpeechTokenManager.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Pair<? extends String, ? extends String>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SpeechTokenManager.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    SpeechToken speechToken = SpeechTokenManager.this.cachedToken;
                    if (speechToken != null && SpeechTokenManager.this.e()) {
                        LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "使用缓存的Token");
                        String token = speechToken.getToken();
                        String str = "";
                        if (token == null) {
                            token = "";
                        }
                        String region = speechToken.getRegion();
                        if (region != null) {
                            str = region;
                        }
                        return new Pair(token, str);
                    }
                    LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "获取新的Speech Token");
                    SpeechApiService speechApiServiceD = SpeechTokenManager.this.d();
                    String strC = SpeechTokenManager.this.c();
                    this.label = 1;
                    obj = speechApiServiceD.getSpeechToken(strC, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Response response = (Response) obj;
                if (response.isSuccessful()) {
                    SpeechToken speechToken2 = (SpeechToken) response.body();
                    if ((speechToken2 != null ? speechToken2.getToken() : null) != null && speechToken2.getRegion() != null) {
                        SpeechTokenManager.this.cachedToken = speechToken2;
                        SpeechTokenManager speechTokenManager = SpeechTokenManager.this;
                        speechTokenManager.tokenExpireTimeMs = speechTokenManager.f(speechToken2.getToken());
                        long jCurrentTimeMillis = SpeechTokenManager.this.tokenExpireTimeMs - System.currentTimeMillis();
                        LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "成功获取Token, region: " + speechToken2.getRegion() + ", 剩余有效期: " + (jCurrentTimeMillis / ((long) 1000)) + "秒");
                        return new Pair(speechToken2.getToken(), speechToken2.getRegion());
                    }
                    LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "Token响应数据为空");
                } else {
                    LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "请求失败: " + response.code() + " " + response.message());
                }
                return null;
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "获取Token异常: " + e.getMessage());
                return null;
            }
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Pair<String, String>> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public /* synthetic */ SpeechTokenManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final SpeechApiService b() {
        return (SpeechApiService) NetworkApi.INSTANCE.getINSTANCE().getApi(SpeechApiService.class, AppConstantInfo.INSTANCE.isDebug() ? "https://solvely-web-stt-server-android-490675215294.us-west1.run.app/" : "https://solvely-web-stt-server-android-824859577044.us-west1.run.app/");
    }

    public final String c() {
        return AppConstantInfo.INSTANCE.isDebug() ? BuildConfig.SPEECH_API_KEY_DEBUG : BuildConfig.SPEECH_API_KEY;
    }

    public final void clearCache() {
        this.cachedToken = null;
        this.tokenExpireTimeMs = 0L;
        LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "Token缓存已清除");
    }

    public final SpeechApiService d() {
        return (SpeechApiService) this.apiService.getValue();
    }

    public final boolean e() {
        boolean z = false;
        if (this.cachedToken != null && this.tokenExpireTimeMs != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.tokenExpireTimeMs;
            z = jCurrentTimeMillis < j - ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS;
            if (!z) {
                LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "Token已过期或即将过期, expireTime=" + j + ", now=" + jCurrentTimeMillis);
            }
        }
        return z;
    }

    public final long f(String token) {
        if (token != null && token.length() != 0) {
            try {
                List listSplit$default = StringsKt.split$default(token, new String[]{"."}, false, 0, 6, (Object) null);
                if (listSplit$default.size() < 2) {
                    return 0L;
                }
                byte[] bArrDecode = Base64.decode((String) listSplit$default.get(1), 11);
                Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                return new JSONObject(new String(bArrDecode, Charsets.UTF_8)).optLong("exp", 0L) * ((long) 1000);
            } catch (Exception e) {
                LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "解析JWT exp失败: " + e.getMessage());
            }
        }
        return 0L;
    }

    @Nullable
    public final Object getSpeechToken(@NotNull Continuation<? super Pair<String, String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(null), continuation);
    }

    public final boolean isTokenExpiringSoon() {
        if (this.cachedToken == null || this.tokenExpireTimeMs == 0) {
            return true;
        }
        long jCurrentTimeMillis = this.tokenExpireTimeMs - System.currentTimeMillis();
        if (jCurrentTimeMillis > CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) {
            return false;
        }
        LogUtils.INSTANCE.debugInfo("SpeechTokenManager", "Token即将过期, 剩余: " + (jCurrentTimeMillis / ((long) 1000)) + "秒");
        return true;
    }

    public SpeechTokenManager() {
        this.apiService = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.speech.p
            public final Object invoke() {
                return SpeechTokenManager.b();
            }
        });
    }
}
