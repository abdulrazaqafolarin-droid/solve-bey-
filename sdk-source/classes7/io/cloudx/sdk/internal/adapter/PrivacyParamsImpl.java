package io.cloudx.sdk.internal.adapter;

import android.content.Context;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyParams;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0019\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lio/cloudx/sdk/internal/adapter/PrivacyParamsImpl;", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyParams;", "Landroid/content/Context;", "context", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "settings", "Lio/cloudx/sdk/CloudXLogger;", "logger", "<init>", "(Landroid/content/Context;Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;Lio/cloudx/sdk/CloudXLogger;)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "b", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "getSettings", "()Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "c", "Lio/cloudx/sdk/CloudXLogger;", "getLogger", "()Lio/cloudx/sdk/CloudXLogger;", "", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "", "getSdkVersionCode", "()I", "sdkVersionCode", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class PrivacyParamsImpl implements CloudXAdapterPrivacyParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CloudXAdapterPrivacySettings settings;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final CloudXLogger logger;

    public PrivacyParamsImpl(@NotNull Context context, @NotNull CloudXAdapterPrivacySettings settings, @NotNull CloudXLogger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.settings = settings;
        this.logger = logger;
    }

    @Override // io.cloudx.sdk.adapter.CloudXAdapterParams
    @NotNull
    public Context getContext() {
        return this.context;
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

    @Override // io.cloudx.sdk.adapter.CloudXAdapterPrivacyParams
    @NotNull
    public CloudXAdapterPrivacySettings getSettings() {
        return this.settings;
    }
}
