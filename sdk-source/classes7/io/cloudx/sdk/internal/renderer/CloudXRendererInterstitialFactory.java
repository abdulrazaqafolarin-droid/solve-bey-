package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapter;
import io.cloudx.sdk.adapter.CloudXInterstitialAdapterListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXRendererFactories.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lio/cloudx/sdk/internal/renderer/CloudXRendererInterstitialFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "adm", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;", "listener", "Lio/cloudx/sdk/internal/renderer/CreativeType;", "creativeType", "Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "create", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/adapter/CloudXInterstitialAdapterListener;Lio/cloudx/sdk/internal/renderer/CreativeType;)Lio/cloudx/sdk/adapter/CloudXInterstitialAdapter;", "a", "Ljava/lang/String;", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXRendererInterstitialFactory {

    @NotNull
    public static final CloudXRendererInterstitialFactory INSTANCE = new CloudXRendererInterstitialFactory();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final String sdkVersion = "3.2.0";

    /* JADX INFO: compiled from: CloudXRendererFactories.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CreativeType.values().length];
            try {
                iArr[CreativeType.HTML.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CreativeType.MRAID.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CreativeType.VAST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final CloudXInterstitialAdapter create(@NotNull Context context, @NotNull String adm, @NotNull CloudXInterstitialAdapterListener listener, @NotNull CreativeType creativeType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        CloudXLogger.DefaultImpls.d$default(CloudXRendererFactoriesKt.a, "Creating interstitial adapter with creativeType=" + creativeType, null, 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[creativeType.ordinal()];
        if (i == 1) {
            return new StaticBidInterstitial(context, adm, listener, null, 8, null);
        }
        if (i == 2) {
            throw new IllegalStateException("MRAID not yet supported");
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        throw new IllegalStateException("VAST not yet supported");
    }

    @NotNull
    public final String getSdkVersion() {
        return sdkVersion;
    }
}
