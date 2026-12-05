package io.cloudx.sdk.internal.config;

import android.content.Context;
import io.cloudx.sdk.internal.httpclient.CXRequestType;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.testing.CXDebugConfig;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ConfigApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/config/ConfigApi;", "", "Landroid/content/Context;", "context", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Landroid/content/Context;Lokhttp3/OkHttpClient;)V", "", "appKey", "Lio/cloudx/sdk/internal/config/ConfigRequest;", "configRequest", "Lio/cloudx/sdk/internal/util/CXResult;", "Lio/cloudx/sdk/internal/config/Config;", "fetchConfig", "(Ljava/lang/String;Lio/cloudx/sdk/internal/config/ConfigRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lokhttp3/OkHttpClient;", "()Ljava/lang/String;", "baseUrl", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConfigApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConfigApi.kt\nio/cloudx/sdk/internal/config/ConfigApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,56:1\n59#2,8:57\n80#2:65\n*S KotlinDebug\n*F\n+ 1 ConfigApi.kt\nio/cloudx/sdk/internal/config/ConfigApi\n*L\n47#1:57,8\n47#1:65\n*E\n"})
public final class ConfigApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    public ConfigApi(@NotNull Context context, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.httpClient = httpClient;
    }

    public final String a() {
        return CXDebugConfig.getInitServer().getUrl();
    }

    @Nullable
    public final Object fetchConfig(@NotNull String str, @NotNull ConfigRequest configRequest, @NotNull Continuation<? super CXResult<Config>> continuation) {
        return ThreadUtilsKt.withIOContext(new ConfigApi$fetchConfig$$inlined$executeRequest$default$1(this.httpClient, HttpExtensionsKt.withBearerAuth(new Request.Builder().url(a()), str).tag(CXRequestType.class, CXRequestType.CONFIG).post(RequestBody.Companion.create(ConfigRequestToJsonKt.toJson(configRequest), HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Constant(1, 0L, 0L, 6, null), null, null, HttpExtensionsKt.standardCloudXNoContentHandler()), continuation);
    }

    public /* synthetic */ ConfigApi(Context context, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
