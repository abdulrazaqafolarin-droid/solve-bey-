package com.qonversion.android.sdk.internal;

import com.qonversion.android.sdk.QonversionConfig;
import com.qonversion.android.sdk.dto.QEnvironment;
import com.qonversion.android.sdk.dto.QLaunchMode;
import com.qonversion.android.sdk.internal.dto.config.CacheConfig;
import com.qonversion.android.sdk.internal.dto.config.PrimaryConfig;
import com.qonversion.android.sdk.internal.provider.CacheConfigProvider;
import com.qonversion.android.sdk.internal.provider.PrimaryConfigProvider;
import com.qonversion.android.sdk.internal.provider.UidProvider;
import com.qonversion.android.sdk.listeners.QDeferredPurchasesListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InternalConfig.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000 02\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u00010B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B!\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\n\u001a\u00020\u000bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR*\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e8F@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010$\u001a\u00020%8F¢\u0006\u0006\u001a\u0004\b$\u0010&R\u0014\u0010'\u001a\u00020%8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010&R\u001a\u0010\b\u001a\u00020\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R&\u0010,\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00108V@VX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/qonversion/android/sdk/internal/InternalConfig;", "Lcom/qonversion/android/sdk/internal/provider/EnvironmentProvider;", "Lcom/qonversion/android/sdk/internal/provider/PrimaryConfigProvider;", "Lcom/qonversion/android/sdk/internal/provider/CacheConfigProvider;", "Lcom/qonversion/android/sdk/internal/provider/UidProvider;", "qonversionConfig", "Lcom/qonversion/android/sdk/QonversionConfig;", "(Lcom/qonversion/android/sdk/QonversionConfig;)V", "primaryConfig", "Lcom/qonversion/android/sdk/internal/dto/config/PrimaryConfig;", "cacheConfig", "Lcom/qonversion/android/sdk/internal/dto/config/CacheConfig;", "deferredPurchasesListener", "Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "(Lcom/qonversion/android/sdk/internal/dto/config/PrimaryConfig;Lcom/qonversion/android/sdk/internal/dto/config/CacheConfig;Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;)V", "apiUrl", "", "getApiUrl", "()Ljava/lang/String;", "getCacheConfig", "()Lcom/qonversion/android/sdk/internal/dto/config/CacheConfig;", "getDeferredPurchasesListener", "()Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;", "setDeferredPurchasesListener", "(Lcom/qonversion/android/sdk/listeners/QDeferredPurchasesListener;)V", "environment", "Lcom/qonversion/android/sdk/dto/QEnvironment;", "getEnvironment", "()Lcom/qonversion/android/sdk/dto/QEnvironment;", "<set-?>", "Lcom/qonversion/android/sdk/internal/HttpError;", "fatalError", "getFatalError", "()Lcom/qonversion/android/sdk/internal/HttpError;", "setFatalError", "(Lcom/qonversion/android/sdk/internal/HttpError;)V", "isAnalyticsMode", "", "()Z", "isSandbox", "getPrimaryConfig", "()Lcom/qonversion/android/sdk/internal/dto/config/PrimaryConfig;", "setPrimaryConfig", "(Lcom/qonversion/android/sdk/internal/dto/config/PrimaryConfig;)V", "uid", "getUid", "setUid", "(Ljava/lang/String;)V", "Companion", "sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class InternalConfig implements com.qonversion.android.sdk.internal.provider.EnvironmentProvider, PrimaryConfigProvider, CacheConfigProvider, UidProvider {

    @NotNull
    private static final String BASE_URL = "https://api2.qonversion.io/";

    @NotNull
    private final CacheConfig cacheConfig;

    @Nullable
    private QDeferredPurchasesListener deferredPurchasesListener;

    @Nullable
    private volatile HttpError fatalError;

    @NotNull
    private PrimaryConfig primaryConfig;

    @NotNull
    private volatile String uid;

    public InternalConfig(@NotNull PrimaryConfig primaryConfig, @NotNull CacheConfig cacheConfig, @Nullable QDeferredPurchasesListener qDeferredPurchasesListener) {
        Intrinsics.checkNotNullParameter(primaryConfig, "primaryConfig");
        Intrinsics.checkNotNullParameter(cacheConfig, "cacheConfig");
        this.primaryConfig = primaryConfig;
        this.cacheConfig = cacheConfig;
        this.deferredPurchasesListener = qDeferredPurchasesListener;
        this.uid = "";
    }

    @Override // com.qonversion.android.sdk.internal.provider.EnvironmentProvider
    @NotNull
    public String getApiUrl() {
        String proxyUrl = getPrimaryConfig().getProxyUrl();
        return proxyUrl == null ? BASE_URL : proxyUrl;
    }

    @Override // com.qonversion.android.sdk.internal.provider.CacheConfigProvider
    @NotNull
    public CacheConfig getCacheConfig() {
        return this.cacheConfig;
    }

    @Nullable
    public final QDeferredPurchasesListener getDeferredPurchasesListener() {
        return this.deferredPurchasesListener;
    }

    @Override // com.qonversion.android.sdk.internal.provider.EnvironmentProvider
    @NotNull
    public QEnvironment getEnvironment() {
        return getPrimaryConfig().getEnvironment();
    }

    @Nullable
    public final synchronized HttpError getFatalError() {
        return this.fatalError;
    }

    @Override // com.qonversion.android.sdk.internal.provider.PrimaryConfigProvider
    @NotNull
    public PrimaryConfig getPrimaryConfig() {
        return this.primaryConfig;
    }

    @Override // com.qonversion.android.sdk.internal.provider.UidProvider
    @NotNull
    public synchronized String getUid() {
        return this.uid;
    }

    public final boolean isAnalyticsMode() {
        return getPrimaryConfig().getLaunchMode() == QLaunchMode.Analytics;
    }

    @Override // com.qonversion.android.sdk.internal.provider.EnvironmentProvider
    public boolean isSandbox() {
        return getEnvironment() == QEnvironment.Sandbox;
    }

    public final void setDeferredPurchasesListener(@Nullable QDeferredPurchasesListener qDeferredPurchasesListener) {
        this.deferredPurchasesListener = qDeferredPurchasesListener;
    }

    public final synchronized void setFatalError(@Nullable HttpError httpError) {
        this.fatalError = httpError;
    }

    public void setPrimaryConfig(@NotNull PrimaryConfig primaryConfig) {
        Intrinsics.checkNotNullParameter(primaryConfig, "<set-?>");
        this.primaryConfig = primaryConfig;
    }

    public synchronized void setUid(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uid = str;
    }

    public /* synthetic */ InternalConfig(PrimaryConfig primaryConfig, CacheConfig cacheConfig, QDeferredPurchasesListener qDeferredPurchasesListener, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(primaryConfig, cacheConfig, (i & 4) != 0 ? null : qDeferredPurchasesListener);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InternalConfig(@NotNull QonversionConfig qonversionConfig) {
        this(qonversionConfig.getPrimaryConfig(), qonversionConfig.getCacheConfig(), qonversionConfig.getDeferredPurchasesListener());
        Intrinsics.checkNotNullParameter(qonversionConfig, "qonversionConfig");
    }
}
