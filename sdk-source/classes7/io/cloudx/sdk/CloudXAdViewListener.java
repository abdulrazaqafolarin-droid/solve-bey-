package io.cloudx.sdk;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CloudXAdViewListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lio/cloudx/sdk/CloudXAdViewListener;", "Lio/cloudx/sdk/CloudXAdListener;", "onAdExpanded", "", "cloudXAd", "Lio/cloudx/sdk/CloudXAd;", "onAdCollapsed", "sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CloudXAdViewListener extends CloudXAdListener {
    void onAdCollapsed(@NotNull CloudXAd cloudXAd);

    void onAdExpanded(@NotNull CloudXAd cloudXAd);
}
