package io.cloudx.sdk.internal.adapter;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.cloudx.sdk.CloudXAdFormat;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterListener;
import io.cloudx.sdk.adapter.CloudXAdViewAdapterParams;
import io.cloudx.sdk.adapter.CloudXAdViewSize;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasListener;
import io.cloudx.sdk.adapter.CloudXAdapterBidExtrasParams;
import io.cloudx.sdk.adapter.CloudXAdapterInitListener;
import io.cloudx.sdk.adapter.CloudXAdapterInitParams;
import io.cloudx.sdk.adapter.CloudXAdapterLoadParams;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacyParams;
import io.cloudx.sdk.adapter.CloudXAdapterPrivacySettings;
import io.cloudx.sdk.adapter.CloudXAdapterShowParams;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterParams;
import io.cloudx.sdk.adapter.CloudXNativeAdAdapterListener;
import io.cloudx.sdk.adapter.CloudXNativeAdapterParams;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterParams;
import io.cloudx.sdk.internal.CXLogger;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: AdapterParamsFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000fJR\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\f\u001a\u00020!2\u0006\u0010\u000e\u001a\u00020\u000fJJ\u0010\"\u001a\u00020#2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u0010\f\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000fJR\u0010%\u001a\u00020&2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u0010'\u001a\u00020(2\u0006\u0010\f\u001a\u00020)2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/JJ\u00100\u001a\u0002012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u001e2\u0006\u0010\f\u001a\u0002022\u0006\u0010\u000e\u001a\u00020\u000f¨\u00063"}, d2 = {"Lio/cloudx/sdk/internal/adapter/AdapterParamsFactory;", "", "<init>", "()V", "createInitParams", "Lio/cloudx/sdk/adapter/CloudXAdapterInitParams;", "context", "Landroid/content/Context;", "serverExtras", "Landroid/os/Bundle;", "testMode", "", "listener", "Lio/cloudx/sdk/adapter/CloudXAdapterInitListener;", "component", "", "createBidExtrasParams", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasParams;", "adFormat", "Lio/cloudx/sdk/CloudXAdFormat;", "Lio/cloudx/sdk/adapter/CloudXAdapterBidExtrasListener;", "createPrivacyParams", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacyParams;", "settings", "Lio/cloudx/sdk/adapter/CloudXAdapterPrivacySettings;", "createAdViewParams", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterParams;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "adm", "localExtras", "", "adViewSize", "Lio/cloudx/sdk/adapter/CloudXAdViewSize;", "Lio/cloudx/sdk/adapter/CloudXAdViewAdapterListener;", "createInterstitialParams", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterParams;", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "createRewardedParams", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterParams;", "reward", "Lio/cloudx/sdk/CloudXReward;", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "createLoadParams", "Lio/cloudx/sdk/adapter/CloudXAdapterLoadParams;", "createShowParams", "Lio/cloudx/sdk/adapter/CloudXAdapterShowParams;", "activity", "Landroid/app/Activity;", "createNativeParams", "Lio/cloudx/sdk/adapter/CloudXNativeAdapterParams;", "Lio/cloudx/sdk/adapter/CloudXNativeAdAdapterListener;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdapterParamsFactory {

    @NotNull
    public static final AdapterParamsFactory INSTANCE = new AdapterParamsFactory();

    @NotNull
    public final CloudXAdViewAdapterParams createAdViewParams(@NotNull Context context, @NotNull String adUnitId, @NotNull String adm, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @NotNull CloudXAdViewSize adViewSize, @NotNull CloudXAdViewAdapterListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(adViewSize, "adViewSize");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new AdViewParamsImpl(context, adUnitId, adm, serverExtras, localExtras, adViewSize, listener, CXLogger.INSTANCE.forAdUnit(component, adUnitId));
    }

    @NotNull
    public final CloudXAdapterBidExtrasParams createBidExtrasParams(@NotNull Context context, @NotNull CloudXAdFormat adFormat, @NotNull CloudXAdapterBidExtrasListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adFormat, "adFormat");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new BidExtrasParamsImpl(context, adFormat, listener, CXLogger.INSTANCE.forComponent(component));
    }

    @NotNull
    public final CloudXAdapterInitParams createInitParams(@NotNull Context context, @NotNull Bundle serverExtras, boolean testMode, @NotNull CloudXAdapterInitListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new InitParamsImpl(context, serverExtras, testMode, listener, CXLogger.INSTANCE.forComponent(component));
    }

    @NotNull
    public final CloudXInterstitialAdapterParams createInterstitialParams(@NotNull Context context, @NotNull String adUnitId, @NotNull String adm, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @NotNull CloudXInterstitialAdapterListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new InterstitialParamsImpl(context, adUnitId, adm, serverExtras, localExtras, listener, CXLogger.INSTANCE.forAdUnit(component, adUnitId));
    }

    @NotNull
    public final CloudXAdapterLoadParams createLoadParams() {
        return LoadParamsImpl.a;
    }

    @NotNull
    public final CloudXNativeAdapterParams createNativeParams(@NotNull Context context, @NotNull String adUnitId, @NotNull String adm, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @NotNull CloudXNativeAdAdapterListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new NativeParamsImpl(context, adUnitId, adm, serverExtras, localExtras, listener, CXLogger.INSTANCE.forAdUnit(component, adUnitId));
    }

    @NotNull
    public final CloudXAdapterPrivacyParams createPrivacyParams(@NotNull Context context, @NotNull CloudXAdapterPrivacySettings settings, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(component, "component");
        return new PrivacyParamsImpl(context, settings, CXLogger.INSTANCE.forComponent(component));
    }

    @NotNull
    public final CloudXRewardedAdapterParams createRewardedParams(@NotNull Context context, @NotNull String adUnitId, @NotNull String adm, @NotNull Bundle serverExtras, @NotNull Map<String, ? extends Object> localExtras, @NotNull CloudXReward reward, @NotNull CloudXRewardedAdapterListener listener, @NotNull String component) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adUnitId, "adUnitId");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(serverExtras, "serverExtras");
        Intrinsics.checkNotNullParameter(localExtras, "localExtras");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(component, "component");
        return new RewardedParamsImpl(context, adUnitId, adm, serverExtras, localExtras, reward, listener, CXLogger.INSTANCE.forAdUnit(component, adUnitId));
    }

    @NotNull
    public final CloudXAdapterShowParams createShowParams(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new ShowParamsImpl(activity);
    }
}
