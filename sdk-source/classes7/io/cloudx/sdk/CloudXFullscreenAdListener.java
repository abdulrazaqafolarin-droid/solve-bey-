package io.cloudx.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXFullscreenAdListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\n"}, d2 = {"Lio/cloudx/sdk/CloudXFullscreenAdListener;", "Lio/cloudx/sdk/CloudXAdListener;", "onAdDisplayed", "", "cloudXAd", "Lio/cloudx/sdk/CloudXAd;", "onAdDisplayFailed", "cloudXError", "Lio/cloudx/sdk/CloudXError;", "onAdHidden", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXFullscreenAdListener extends CloudXAdListener {
    void onAdDisplayFailed(@NotNull CloudXAd cloudXAd, @NotNull CloudXError cloudXError);

    void onAdDisplayed(@NotNull CloudXAd cloudXAd);

    void onAdHidden(@NotNull CloudXAd cloudXAd);
}
