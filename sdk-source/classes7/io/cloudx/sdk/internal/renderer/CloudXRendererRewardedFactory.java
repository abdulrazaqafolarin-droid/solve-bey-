package io.cloudx.sdk.internal.renderer;

import android.content.Context;
import io.cloudx.sdk.CloudXLogger;
import io.cloudx.sdk.CloudXReward;
import io.cloudx.sdk.adapter.CloudXRewardedAdapter;
import io.cloudx.sdk.adapter.CloudXRewardedAdapterListener;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXRendererFactories.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lio/cloudx/sdk/internal/renderer/CloudXRendererRewardedFactory;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "adm", "Lio/cloudx/sdk/CloudXReward;", "reward", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;", "listener", "Lio/cloudx/sdk/internal/renderer/CreativeType;", "creativeType", "Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "create", "(Landroid/content/Context;Ljava/lang/String;Lio/cloudx/sdk/CloudXReward;Lio/cloudx/sdk/adapter/CloudXRewardedAdapterListener;Lio/cloudx/sdk/internal/renderer/CreativeType;)Lio/cloudx/sdk/adapter/CloudXRewardedAdapter;", "a", "Ljava/lang/String;", "getSdkVersion", "()Ljava/lang/String;", "sdkVersion", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CloudXRendererRewardedFactory {

    @NotNull
    public static final CloudXRendererRewardedFactory INSTANCE = new CloudXRendererRewardedFactory();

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
    public final CloudXRewardedAdapter create(@NotNull Context context, @NotNull String adm, @NotNull CloudXReward reward, @NotNull CloudXRewardedAdapterListener listener, @NotNull CreativeType creativeType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adm, "adm");
        Intrinsics.checkNotNullParameter(reward, "reward");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        CloudXLogger.DefaultImpls.d$default(CloudXRendererFactoriesKt.a, "Creating rewarded adapter with creativeType=" + creativeType, null, 2, null);
        int i = WhenMappings.$EnumSwitchMapping$0[creativeType.ordinal()];
        if (i == 1) {
            return new StaticBidRewarded(context, adm, reward, listener, null, 16, null);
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
