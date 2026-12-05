package io.cloudx.sdk.internal.tracker.bulk;

import android.content.Context;
import io.cloudx.sdk.internal.httpclient.CloudXHttpClient;
import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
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

/* JADX INFO: compiled from: EventTrackerBulkApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi;", "", "context", "Landroid/content/Context;", "endpointUrl", "", "httpClient", "Lokhttp3/OkHttpClient;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "send", "Lio/cloudx/sdk/internal/util/CXResult;", "", "items", "", "Lio/cloudx/sdk/internal/tracker/bulk/EventAM;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEventTrackerBulkApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventTrackerBulkApi.kt\nio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,42:1\n88#2,7:43\n66#2:50\n80#2:51\n104#2:52\n*S KotlinDebug\n*F\n+ 1 EventTrackerBulkApi.kt\nio/cloudx/sdk/internal/tracker/bulk/EventTrackerBulkApi\n*L\n34#1:43,7\n34#1:50\n34#1:51\n34#1:52\n*E\n"})
public final class EventTrackerBulkApi {

    @NotNull
    private final String endpointUrl;

    @NotNull
    private final OkHttpClient httpClient;

    public EventTrackerBulkApi(@NotNull Context context, @NotNull String endpointUrl, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.endpointUrl = endpointUrl;
        this.httpClient = httpClient;
    }

    @Nullable
    public final Object send(@NotNull List<EventAM> list, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        return ThreadUtilsKt.withIOContext(new EventTrackerBulkApi$send$$inlined$executeRequest$default$1(this.httpClient, new Request.Builder().url(this.endpointUrl).post(RequestBody.Companion.create(EventBulkRequestToJsonKt.toJson(list), HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), new RetryStrategy.Exponential(3, 0L, 0L, 6, null), null, null), continuation);
    }

    public /* synthetic */ EventTrackerBulkApi(Context context, String str, OkHttpClient okHttpClient, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, (i & 4) != 0 ? CloudXHttpClient.INSTANCE.instance(context) : okHttpClient);
    }
}
