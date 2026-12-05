package io.cloudx.sdk;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH&J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\f"}, d2 = {"Lio/cloudx/sdk/CloudXAdListener;", "", "onAdLoaded", "", "cloudXAd", "Lio/cloudx/sdk/CloudXAd;", "onAdLoadFailed", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "cloudXError", "Lio/cloudx/sdk/CloudXError;", "onAdClicked", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXAdListener {
    void onAdClicked(@NotNull CloudXAd cloudXAd);

    void onAdLoadFailed(@NotNull String adUnitId, @NotNull CloudXError cloudXError);

    void onAdLoaded(@NotNull CloudXAd cloudXAd);
}
