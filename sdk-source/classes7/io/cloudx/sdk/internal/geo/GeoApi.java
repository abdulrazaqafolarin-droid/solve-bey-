package io.cloudx.sdk.internal.geo;

import android.content.Context;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.internal.CXLogger;
import io.cloudx.sdk.internal.httpclient.CXRequestType;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GeoApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000b0\nH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/geo/GeoApi;", "", "Landroid/content/Context;", "context", "", "url", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "Lio/cloudx/sdk/internal/util/CXResult;", "", "fetchGeoHeaders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "Lokhttp3/OkHttpClient;", "Lio/cloudx/sdk/CloudXLogger;", "c", "Lio/cloudx/sdk/CloudXLogger;", "logger", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeoApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeoApi.kt\nio/cloudx/sdk/internal/geo/GeoApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,56:1\n59#2,8:57\n80#2:65\n*S KotlinDebug\n*F\n+ 1 GeoApi.kt\nio/cloudx/sdk/internal/geo/GeoApi\n*L\n34#1:57,8\n34#1:65\n*E\n"})
public final class GeoApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String url;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    public GeoApi(@NotNull Context context, @NotNull String url, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.url = url;
        this.httpClient = httpClient;
        this.logger = CXLogger.INSTANCE.forComponent("GeoApi");
    }

    @Nullable
    public final Object fetchGeoHeaders(@NotNull Continuation<? super CXResult<? extends Map<String, String>>> continuation) {
        return ThreadUtilsKt.withIOContext(new GeoApi$fetchGeoHeaders$$inlined$executeRequest$default$1(this.httpClient, new Request.Builder().url(this.url).tag(CXRequestType.class, CXRequestType.GEO).head().build(), new RetryStrategy.Constant(1, 0L, 0L, 6, null), null, null, this), continuation);
    }

    public /* synthetic */ GeoApi(Context context, String str, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
