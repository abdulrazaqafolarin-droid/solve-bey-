package io.cloudx.sdk.internal.telemetry;

import android.content.Context;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.CXResultKt;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.Iterator;
import java.util.List;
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
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventTelemetryApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ,\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u000e\u001a\u00020\u00042\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0086@¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/internal/telemetry/EventTelemetryApi;", "", "Landroid/content/Context;", "context", "", "appKey", "", "maxRetries", "", "baseDelayMs", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;IJLokhttp3/OkHttpClient;)V", "endpointUrl", "", "Lorg/json/JSONObject;", "events", "Lio/cloudx/sdk/internal/util/CXResult;", "", "post", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "I", "c", "J", "d", "Lokhttp3/OkHttpClient;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventTelemetryApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTelemetryApi.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryApi\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,47:1\n1869#2,2:48\n88#3,7:50\n66#3:57\n80#3:58\n104#3:59\n*S KotlinDebug\n*F\n+ 1 EventTelemetryApi.kt\nio/cloudx/sdk/internal/telemetry/EventTelemetryApi\n*L\n34#1:48,2\n39#1:50,7\n39#1:57\n39#1:58\n39#1:59\n*E\n"})
public final class EventTelemetryApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int maxRetries;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long baseDelayMs;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    public EventTelemetryApi(@NotNull Context context, @NotNull String appKey, int i, long j, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.appKey = appKey;
        this.maxRetries = i;
        this.baseDelayMs = j;
        this.httpClient = httpClient;
    }

    @Nullable
    public final Object post(@NotNull String str, @NotNull List<? extends JSONObject> list, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        if (list.isEmpty()) {
            return CXResultKt.toSuccess(Unit.INSTANCE);
        }
        Request.Builder builderWithBearerAuth = HttpExtensionsKt.withBearerAuth(new Request.Builder().url(str), this.appKey);
        RequestBody.Companion companion = RequestBody.Companion;
        JSONArray jSONArray = new JSONArray();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            jSONArray.put((JSONObject) it.next());
        }
        Unit unit = Unit.INSTANCE;
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ThreadUtilsKt.withIOContext(new EventTelemetryApi$post$$inlined$executeRequest$default$1(this.httpClient, builderWithBearerAuth.post(companion.create(string, HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Exponential(this.maxRetries, this.baseDelayMs, 0L, 4, null), null, null), continuation);
    }

    public /* synthetic */ EventTelemetryApi(Context context, String str, int i, long j, OkHttpClient okHttpClient, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i2 & 4) != 0 ? 3 : i, (i2 & 8) != 0 ? 1000L : j, (i2 & 16) != 0 ? CloudXHttpClient.INSTANCE.gzipInstance(context) : okHttpClient);
    }
}
