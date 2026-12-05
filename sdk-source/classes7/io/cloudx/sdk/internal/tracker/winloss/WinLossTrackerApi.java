package io.cloudx.sdk.internal.tracker.winloss;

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

/* JADX INFO: compiled from: WinLossTrackerApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/cloudx/sdk/internal/tracker/winloss/WinLossTrackerApi;", "", "context", "Landroid/content/Context;", "appKey", "", "endpointUrl", "httpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "send", "Lio/cloudx/sdk/internal/util/CXResult;", "", "payloadJson", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWinLossTrackerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WinLossTrackerApi.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTrackerApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,39:1\n88#2,7:40\n66#2:47\n80#2:48\n104#2:49\n*S KotlinDebug\n*F\n+ 1 WinLossTrackerApi.kt\nio/cloudx/sdk/internal/tracker/winloss/WinLossTrackerApi\n*L\n31#1:40,7\n31#1:47\n31#1:48\n31#1:49\n*E\n"})
public final class WinLossTrackerApi {

    @NotNull
    private final String appKey;

    @NotNull
    private final String endpointUrl;

    @NotNull
    private final OkHttpClient httpClient;

    public WinLossTrackerApi(@NotNull Context context, @NotNull String appKey, @NotNull String endpointUrl, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.appKey = appKey;
        this.endpointUrl = endpointUrl;
        this.httpClient = httpClient;
    }

    @Nullable
    public final Object send(@NotNull String str, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        return ThreadUtilsKt.withIOContext(new WinLossTrackerApi$send$$inlined$executeRequest$default$1(this.httpClient, HttpExtensionsKt.withBearerAuth(new Request.Builder().url(this.endpointUrl), this.appKey).post(RequestBody.Companion.create(str, HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Exponential(3, 0L, 0L, 6, null), null, null), continuation);
    }

    public /* synthetic */ WinLossTrackerApi(Context context, String str, String str2, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, (i & 8) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
