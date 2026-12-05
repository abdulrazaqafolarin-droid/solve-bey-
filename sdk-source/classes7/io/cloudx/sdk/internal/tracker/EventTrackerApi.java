package io.cloudx.sdk.internal.tracker;

import android.content.Context;
import com.vungle.ads.internal.Constants;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventTrackerApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ4\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lio/cloudx/sdk/internal/tracker/EventTrackerApi;", "", "context", "Landroid/content/Context;", "baseEndpointUrl", "", "httpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "send", "Lio/cloudx/sdk/internal/util/CXResult;", "", "pathSegment", "encodedData", "campaignId", "eventName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventTrackerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTrackerApi.kt\nio/cloudx/sdk/internal/tracker/EventTrackerApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,58:1\n88#2,7:59\n66#2:66\n80#2:67\n104#2:68\n*S KotlinDebug\n*F\n+ 1 EventTrackerApi.kt\nio/cloudx/sdk/internal/tracker/EventTrackerApi\n*L\n50#1:59,7\n50#1:66\n50#1:67\n50#1:68\n*E\n"})
public final class EventTrackerApi {

    @NotNull
    private final String baseEndpointUrl;

    @NotNull
    private final OkHttpClient httpClient;

    public EventTrackerApi(@NotNull Context context, @NotNull String baseEndpointUrl, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(baseEndpointUrl, "baseEndpointUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.baseEndpointUrl = baseEndpointUrl;
        this.httpClient = httpClient;
    }

    @Nullable
    public final Object send(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        HttpUrl.Builder builderNewBuilder = HttpUrl.Companion.get(this.baseEndpointUrl + '/' + str).newBuilder();
        Charset charset = Charsets.UTF_8;
        return ThreadUtilsKt.withIOContext(new EventTrackerApi$send$$inlined$executeRequest$default$1(this.httpClient, new Request.Builder().url(builderNewBuilder.addQueryParameter(Constants.IMPRESSION, URLEncoder.encode(str2, charset.name())).addQueryParameter("campaignId", URLEncoder.encode(str3, charset.name())).addQueryParameter("eventName", str4).build()).get().build(), new RetryStrategy.Exponential(3, 0L, 0L, 6, null), null, null), continuation);
    }

    public /* synthetic */ EventTrackerApi(Context context, String str, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
