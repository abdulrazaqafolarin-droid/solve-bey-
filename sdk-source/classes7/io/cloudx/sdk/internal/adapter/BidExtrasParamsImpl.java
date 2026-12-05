package io.cloudx.sdk.internal.adapter;

import android.content.Context;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasListener;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lio/cloudx/sdk/internal/adapter/BidExtrasParamsImpl;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/CloudXAdFormat;", "adFormat", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/CloudXAdFormat;Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasListener;Lio/cloudx/sdk/CloudXLogger;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Lio/cloudx/sdk/CloudXAdFormat;", "getAdFormat", "()Lio/cloudx/sdk/CloudXAdFormat;", "c", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasListener;", "getListener", "()Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasListener;", "d", "Lio/cloudx/sdk/CloudXLogger;", "getLogger", "()Lio/cloudx/sdk/CloudXLogger;", "", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "", "getSdkVersionCode", "()I", "sdkVersionCode", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BidExtrasParamsImpl implements CloudXAdapterBidExtrasParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdFormat adFormat;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdapterBidExtrasListener listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    public BidExtrasParamsImpl(@NotNull Context context, @NotNull CloudXAdFormat adFormat, @NotNull CloudXAdapterBidExtrasListener listener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.adFormat = adFormat;
        this.listener = listener;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidExtrasParams
    @NotNull
    public CloudXAdFormat getAdFormat() {
        return this.adFormat;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public Context getContext() {
        return this.context;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterBidExtrasParams
    @NotNull
    public CloudXAdapterBidExtrasListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public CloudXLogger getLogger() {
        return this.logger;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public String getSdkVersion() {
        return AdapterParamsFactoryKt.a;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    public int getSdkVersionCode() {
        return AdapterParamsFactoryKt.b;
    }
}
