package io.cloudx.sdk.internal.httpclient;

import com.qonversion.android.sdk.internal.api.ApiHeadersProvider;
import io.cloudx.sdk.CloudXLogLevel;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.LogcatHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"Lokhttp3/logging/HttpLoggingInterceptor;", "b", "()Lokhttp3/logging/HttpLoggingInterceptor;", "sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpClientKt {
    public static final HttpLoggingInterceptor b() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor(new HttpLoggingInterceptor.Logger() { // from class: io.cloudx.sdk.internal.httpclient.c
            public final void log(String str) {
                HttpClientKt.c(str);
            }
        });
        httpLoggingInterceptor.level(LogcatHandler.INSTANCE.getMinLevel() != CloudXLogLevel.NONE ? HttpLoggingInterceptor.Level.BODY : HttpLoggingInterceptor.Level.NONE);
        httpLoggingInterceptor.redactHeader(ApiHeadersProvider.AUTHORIZATION);
        return httpLoggingInterceptor;
    }

    public static final void c(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CXLogger.d$default(CXLogger.INSTANCE, "CloudXHttpClient", message, null, 4, null);
    }
}
