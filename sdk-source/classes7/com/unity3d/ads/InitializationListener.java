package com.unity3d.ads;

import com.vungle.ads.internal.presenter.MRAIDPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: InitializationListener.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
@UnityAdsExperimental
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bç\u0080\u0001\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/InitializationListener;", "", "onInitializationComplete", "", MRAIDPresenter.ERROR, "Lcom/unity3d/ads/UnityAdsError;", "unity-ads_defaultRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface InitializationListener {
    void onInitializationComplete(@Nullable UnityAdsError error);
}
