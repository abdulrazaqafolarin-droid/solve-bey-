package io.cloudx.sdk.internal.httpclient;

import android.content.Context;
import io.cloudx.sdk.internal.util.ContextSingleton;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: HttpClient.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00060\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/httpclient/CloudXHttpClient;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "instance", "(Landroid/content/Context;)Lokhttp3/OkHttpClient;", "gzipInstance", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "a", "Lio/cloudx/sdk/internal/util/ContextSingleton;", "singleton", "b", "gzipSingleton", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXHttpClient {

    @NotNull
    public static final CloudXHttpClient INSTANCE = new CloudXHttpClient();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final ContextSingleton<OkHttpClient> singleton = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.httpclient.a
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CloudXHttpClient.d((Context) obj);
        }
    });

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final ContextSingleton<OkHttpClient> gzipSingleton = new ContextSingleton<>(new Function1() { // from class: io.cloudx.sdk.internal.httpclient.b
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return CloudXHttpClient.c((Context) obj);
        }
    });

    public static final OkHttpClient c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return INSTANCE.instance(context).newBuilder().addNetworkInterceptor(new GzipRequestInterceptor()).build();
    }

    public static final OkHttpClient d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        OkHttpClient.Builder builderEventListenerFactory = new OkHttpClient.Builder().addInterceptor(new UserAgentInterceptor(UserAgentProvider.INSTANCE.instance(context))).addInterceptor(HttpClientKt.b()).eventListenerFactory(MetricsEventListener.Companion.factory$default(MetricsEventListener.INSTANCE, null, null, 3, null));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        return builderEventListenerFactory.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit).callTimeout(30L, timeUnit).retryOnConnectionFailure(false).build();
    }

    @NotNull
    public final OkHttpClient gzipInstance(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return gzipSingleton.get(context);
    }

    @NotNull
    public final OkHttpClient instance(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return singleton.get(context);
    }
}
