package io.cloudx.sdk.internal.adapter;

import android.content.Context;
import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterParams;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019R\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010-\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"Lio/cloudx/sdk/internal/adapter/InterstitialParamsImpl;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterParams;", "Landroid/content/Context;", "context", "", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adm", "Landroid/os/Bundle;", "serverExtras", "", "", "localExtras", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/CloudXLogger;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Ljava/lang/String;", "getAdUnitId", "()Ljava/lang/String;", "c", "getAdm", "d", "Landroid/os/Bundle;", "getServerExtras", "()Landroid/os/Bundle;", "e", "Ljava/util/Map;", "getLocalExtras", "()Ljava/util/Map;", "f", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "getListener", "()Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "g", "Lio/cloudx/sdk/CloudXLogger;", "getLogger", "()Lio/cloudx/sdk/CloudXLogger;", "getSdkVersion", "sdkVersion", "", "getSdkVersionCode", "()I", "sdkVersionCode", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class InterstitialParamsImpl implements CloudXInterstitialAdapterParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String adUnitId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String adm;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Bundle serverExtras;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> localExtras;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final CloudXInterstitialAdapterListener listener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    public InterstitialParamsImpl(@NotNull Context context, @NotNull String adUnitId, @NotNull String adm, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @NotNull CloudXInterstitialAdapterListener listener, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.adUnitId = adUnitId;
        this.adm = adm;
        this.serverExtras = serverExtras;
        this.localExtras = localExtras;
        this.listener = listener;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterFactoryParams
    @NotNull
    public String getAdUnitId() {
        return this.adUnitId;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterFactoryParams
    @NotNull
    public String getAdm() {
        return this.adm;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public Context getContext() {
        return this.context;
    }

    @Override // io.cloudx.sdk.adapter.CloudXInterstitialAdapterParams
    @NotNull
    public CloudXInterstitialAdapterListener getListener() {
        return this.listener;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterFactoryParams
    @NotNull
    public Map<String, Object> getLocalExtras() {
        return this.localExtras;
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

    @Override // io.cloudx.sdk.adapter.CloudXAdapterFactoryParams
    @NotNull
    public Bundle getServerExtras() {
        return this.serverExtras;
    }
}
