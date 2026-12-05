package io.cloudx.sdk.internal.telemetry;

import android.content.Context;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: RemoteLogTelemetryApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ&\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi;", "", "Landroid/content/Context;", "context", "", "appKey", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "endpointUrl", "Lorg/json/JSONObject;", "payload", "Lio/cloudx/sdk/internal/util/CXResult;", "", "post", "(Ljava/lang/String;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "Lokhttp3/OkHttpClient;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRemoteLogTelemetryApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteLogTelemetryApi.kt\nio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,41:1\n88#2,7:42\n66#2:49\n80#2:50\n104#2:51\n*S KotlinDebug\n*F\n+ 1 RemoteLogTelemetryApi.kt\nio/cloudx/sdk/internal/telemetry/RemoteLogTelemetryApi\n*L\n33#1:42,7\n33#1:49\n33#1:50\n33#1:51\n*E\n"})
public final class RemoteLogTelemetryApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    public RemoteLogTelemetryApi(@NotNull Context context, @NotNull String appKey, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.appKey = appKey;
        this.httpClient = httpClient;
    }

    @Nullable
    public final Object post(@NotNull String str, @NotNull JSONObject jSONObject, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        Request.Builder builderWithBearerAuth = HttpExtensionsKt.withBearerAuth(new Request.Builder().url(str), this.appKey);
        RequestBody.Companion companion = RequestBody.Companion;
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ThreadUtilsKt.withIOContext(new RemoteLogTelemetryApi$post$$inlined$executeRequest$default$1(this.httpClient, builderWithBearerAuth.post(companion.create(string, HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Exponential(3, 0L, 0L, 6, null), null, null), continuation);
    }

    public /* synthetic */ RemoteLogTelemetryApi(Context context, String str, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? CloudXHttpClient.INSTANCE.gzipInstance(context) : okHttpClient);
    }
}
