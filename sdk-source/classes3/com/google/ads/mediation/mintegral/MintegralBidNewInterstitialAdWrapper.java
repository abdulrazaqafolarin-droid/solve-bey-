package com.google.ads.mediation.mintegral;

import android.content.Context;
import com.mbridge.msdk.newinterstitial.out.NewInterstitialWithCodeListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: compiled from: MintegralFactory.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015"}, d2 = {"Lcom/google/ads/mediation/mintegral/MintegralBidNewInterstitialAdWrapper;", "", "createAd", "", "context", "Landroid/content/Context;", "placementId", "", "adUnitId", "setExtraInfo", "jsonObject", "Lorg/json/JSONObject;", "setInterstitialVideoListener", "listener", "Lcom/mbridge/msdk/newinterstitial/out/NewInterstitialWithCodeListener;", "loadFromBid", "bidToken", "playVideoMute", "muteConstant", "", "showFromBid", "mintegral_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MintegralBidNewInterstitialAdWrapper {
    void createAd(@NotNull Context context, @NotNull String placementId, @NotNull String adUnitId);

    void loadFromBid(@NotNull String bidToken);

    void playVideoMute(int muteConstant);

    void setExtraInfo(@NotNull JSONObject jsonObject);

    void setInterstitialVideoListener(@NotNull NewInterstitialWithCodeListener listener);

    void showFromBid();
}
