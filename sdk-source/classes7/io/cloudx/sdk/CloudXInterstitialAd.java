package io.cloudx.sdk;

import android.app.Activity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CloudXInterstitialAd.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/cloudx/sdk/CloudXInterstitialAd;", "Lio/cloudx/sdk/CloudXFullscreenAd;", "Lio/cloudx/sdk/CloudXInterstitialListener;", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXInterstitialAd extends CloudXFullscreenAd<CloudXInterstitialListener> {

    /* JADX INFO: compiled from: CloudXInterstitialAd.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void show(@NotNull CloudXInterstitialAd cloudXInterstitialAd, @NotNull Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            CloudXFullscreenAd.DefaultImpls.show(cloudXInterstitialAd, activity);
        }

        public static void show(@NotNull CloudXInterstitialAd cloudXInterstitialAd, @NotNull Activity activity, @Nullable String str) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            CloudXFullscreenAd.DefaultImpls.show(cloudXInterstitialAd, activity, str);
        }
    }
}
