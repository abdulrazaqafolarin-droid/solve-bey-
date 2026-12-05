package io.cloudx.sdk.internal.ilrd;

import io.cloudx.sdk.internal.httpclient.HttpExtensionsKt;
import io.cloudx.sdk.internal.httpclient.RetryStrategy;
import io.cloudx.sdk.internal.util.CXResult;
import io.cloudx.sdk.internal.util.ThreadUtilsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IlrdTrackerApi.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/cloudx/sdk/internal/ilrd/IlrdTrackerApiImpl;", "Lio/cloudx/sdk/internal/ilrd/IlrdTrackerApi;", "", "appKey", "endpointUrl", "Lokhttp3/OkHttpClient;", "httpClient", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;)V", "payloadJson", "Lio/cloudx/sdk/internal/util/CXResult;", "", "send", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Ljava/lang/String;", "b", "c", "Lokhttp3/OkHttpClient;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nIlrdTrackerApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IlrdTrackerApi.kt\nio/cloudx/sdk/internal/ilrd/IlrdTrackerApiImpl\n+ 2 HttpExtensions.kt\nio/cloudx/sdk/internal/httpclient/HttpExtensionsKt\n*L\n1#1,44:1\n59#2,8:45\n80#2:53\n*S KotlinDebug\n*F\n+ 1 IlrdTrackerApi.kt\nio/cloudx/sdk/internal/ilrd/IlrdTrackerApiImpl\n*L\n35#1:45,8\n35#1:53\n*E\n"})
public final class IlrdTrackerApiImpl implements IlrdTrackerApi {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String appKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String endpointUrl;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final OkHttpClient httpClient;

    public IlrdTrackerApiImpl(@NotNull String appKey, @NotNull String endpointUrl, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(endpointUrl, "endpointUrl");
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.appKey = appKey;
        this.endpointUrl = endpointUrl;
        this.httpClient = httpClient;
    }

    @Override // io.cloudx.sdk.internal.ilrd.IlrdTrackerApi
    @Nullable
    public Object send(@NotNull String str, @NotNull Continuation<? super CXResult<Unit>> continuation) {
        return ThreadUtilsKt.withIOContext(new IlrdTrackerApiImpl$send$$inlined$executeRequest$default$1(this.httpClient, HttpExtensionsKt.withBearerAuth(new Request.Builder().url(this.endpointUrl), this.appKey).post(RequestBody.Companion.create(str, HttpExtensionsKt.getJSON_MEDIA_TYPE())).build(), RetryStrategy.None.INSTANCE, null, null), continuation);
    }
}
