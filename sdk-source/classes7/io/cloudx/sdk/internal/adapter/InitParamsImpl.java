package io.cloudx.sdk.internal.adapter;

import android.content.Context;
import android.os.Bundle;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0014\u0010)\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lio/cloudx/sdk/internal/adapter/InitParamsImpl;", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "Landroid/content/Context;", "context", "Landroid/os/Bundle;", "serverExtras", "", "testMode", "Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Landroid/os/Bundle;ZLio/cloudx/sdk/adapter/CloudXAdapterInitListener;Lio/cloudx/sdk/CloudXLogger;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Landroid/os/Bundle;", "getServerExtras", "()Landroid/os/Bundle;", "c", "Z", "getTestMode", "()Z", "d", "Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "getListener", "()Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "e", "Lio/cloudx/sdk/CloudXLogger;", "getLogger", "()Lio/cloudx/sdk/CloudXLogger;", "", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "", "getSdkVersionCode", "()I", "sdkVersionCode", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class InitParamsImpl implements CloudXAdapterInitParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final boolean testMode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdapterInitListener listener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    public InitParamsImpl(@NotNull Context context, @NotNull Bundle serverExtras, boolean z, @NotNull CloudXAdapterInitListener listener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.serverExtras = serverExtras;
        this.testMode = z;
        this.listener = listener;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public Context getContext() {
        return this.context;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitParams
    @NotNull
    public CloudXAdapterInitListener getListener() {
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

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitParams
    @NotNull
    public Bundle getServerExtras() {
        return this.serverExtras;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterInitParams
    public boolean getTestMode() {
        return this.testMode;
    }
}
