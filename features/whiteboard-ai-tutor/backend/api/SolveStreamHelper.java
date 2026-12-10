package com.mathsolvenow.panda.app.network;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mathsolvenow.libbase.util.LogUtils;
import com.mathsolvenow.panda.app.util.AppUrlConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SolveStreamHelper.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003R\u001a\u0010\u000f\u001a\u00020\n8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\fR\u0014\u0010\u0012\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\fR\u0014\u0010\u0014\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\fR\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\fR\u0014\u0010\u0016\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\fR\u001b\u0010\u001a\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0006R\u001b\u0010\u001c\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001b\u0010\u0006¨\u0006\u001d"}, d2 = {"Lcom/mathsolvenow/panda/app/network/SolveStreamHelper;", "", "<init>", "()V", "Lokhttp3/OkHttpClient;", "getOkHttpClient", "()Lokhttp3/OkHttpClient;", "getV9OkHttpClient", "", "preRequestHost", "", "a", "Ljava/lang/String;", "getSOLVE_ASK_URL", "()Ljava/lang/String;", "SOLVE_ASK_URL", "SOLVE_V10_URL", "SOLVE_RE_ANSWER_URL", "SOLVE_MORE_AI_URL", "SOLVE_V9_URL", "SOLVE_RE_SOLVE_V9_URL", "SOLVE_MODEL_V9_URL", "CHAT_QUESTION_URL", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/Lazy;", "c", "mOkHttpClient", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "v9OkHttpClientInstance", "Solvely-v3.0.6-11.27.00.41_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSolveStreamHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SolveStreamHelper.kt\ncom/mathsolvenow/panda/app/network/SolveStreamHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
public final class SolveStreamHelper {

    @NotNull
    public static final String CHAT_QUESTION_URL = "/solveNowServer/question/AITutor/v1.3";

    @NotNull
    public static final String SOLVE_MODEL_V9_URL = "/solveNowServer/v9/question/model/solve";

    @NotNull
    public static final String SOLVE_MORE_AI_URL = "/solveNowServer/v10/question/modelSolve";

    @NotNull
    public static final String SOLVE_RE_ANSWER_URL = "/solveNowServer/v10/question/resolve";

    @NotNull
    public static final String SOLVE_RE_SOLVE_V9_URL = "/solveNowServer/v9/question/reSolve";

    @NotNull
    public static final String SOLVE_V10_URL = "/solveNowServer/v10/question/solve";

    @NotNull
    public static final String SOLVE_V9_URL = "/solveNowServer/v9/question/solve";

    @NotNull
    public static final SolveStreamHelper INSTANCE = new SolveStreamHelper();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final String SOLVE_ASK_URL = "/solveNowServer/question/askMore/v1.0";

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Lazy mOkHttpClient = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.s
        public final Object invoke() {
            return SolveStreamHelper.e();
        }
    });

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Lazy v9OkHttpClientInstance = LazyKt.lazy(new Function0() { // from class: com.mathsolvenow.panda.app.network.t
        public final Object invoke() {
            return SolveStreamHelper.f();
        }
    });

    public static final OkHttpClient e() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderAddInterceptor = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).eventListener(new NetworkEventListener()).addInterceptor(new V9HeaderInterceptor());
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderAddInterceptor.dns(dns);
        }
        return builderAddInterceptor.build();
    }

    public static final OkHttpClient f() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderEventListener = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).addInterceptor(new V9HeaderInterceptor()).eventListener(new NetworkEventListener());
        Dns dns = DoHDnsProvider.INSTANCE.getDns();
        if (dns != null) {
            builderEventListener.dns(dns);
        }
        return builderEventListener.build();
    }

    public final OkHttpClient c() {
        return (OkHttpClient) mOkHttpClient.getValue();
    }

    public final OkHttpClient d() {
        return (OkHttpClient) v9OkHttpClientInstance.getValue();
    }

    @NotNull
    public final OkHttpClient getOkHttpClient() {
        return c();
    }

    @NotNull
    public final String getSOLVE_ASK_URL() {
        return SOLVE_ASK_URL;
    }

    @NotNull
    public final OkHttpClient getV9OkHttpClient() {
        return d();
    }

    public final void preRequestHost() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            FirebasePerfOkHttpClient.enqueue(d().newBuilder().build().newCall(new Request.Builder().url(AppUrlConfig.INSTANCE.getBASE_API_URL() + "/solveNowServer/consume/diamondRule/v1.0").head().build()), new Callback() { // from class: com.mathsolvenow.panda.app.network.SolveStreamHelper$preRequestHost$1$1
                public void onFailure(Call call, IOException e) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e, "e");
                    LogUtils.INSTANCE.debugInfo("NetworkTiming", "Pre-request failed: " + e.getMessage());
                }

                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                    LogUtils.INSTANCE.debugInfo("NetworkTiming", "Pre-request successful: " + response.code());
                    try {
                        response.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            });
            obj = Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
        }
        Result.exceptionOrNull-impl(obj);
    }
}
