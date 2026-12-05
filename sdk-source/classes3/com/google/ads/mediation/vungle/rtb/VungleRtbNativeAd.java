package com.google.ads.mediation.vungle.rtb;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.ads.mediation.vungle.VungleFactory;
import com.google.ads.mediation.vungle.VungleInitializer;
import com.google.ads.mediation.vungle.VungleMediationAdapter;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.vungle.ads.BaseAd;
import com.vungle.ads.NativeAd;
import com.vungle.ads.NativeAdListener;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.nativead.NativeVideoListener;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class VungleRtbNativeAd extends UnifiedNativeAdMapper implements NativeAdListener {
    public final MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> a;
    public MediationNativeAdCallback b;
    public NativeAd c;
    public MediaView d;
    public String e;
    public final VungleFactory f;

    public static class VungleNativeMappedImage extends com.google.android.gms.ads.formats.NativeAd.Image {
        public Uri a;

        public VungleNativeMappedImage(Uri uri) {
            this.a = uri;
        }

        public Drawable getDrawable() {
            return null;
        }

        public double getScale() {
            return 1.0d;
        }

        public Uri getUri() {
            return this.a;
        }
    }

    public VungleRtbNativeAd(@NonNull MediationAdLoadCallback<UnifiedNativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, VungleFactory vungleFactory) {
        this.a = mediationAdLoadCallback;
        this.f = vungleFactory;
    }

    public final void h() {
        setHeadline(this.c.getAdTitle());
        setBody(this.c.getAdBodyText());
        setCallToAction(this.c.getAdCallToActionText());
        Double adStarRating = this.c.getAdStarRating();
        if (adStarRating != null) {
            setStarRating(adStarRating);
        }
        setAdvertiser(this.c.getAdSponsoredText());
        setHasVideoContent(this.c.hasVideoContent());
        setMediaView(this.d);
        this.d.setNativeVideoListener(new NativeVideoListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.2
            public void onVideoEnd() {
                VungleRtbNativeAd.this.b.onVideoComplete();
            }

            public void onVideoMute() {
                VungleRtbNativeAd.this.b.onVideoMute();
            }

            public void onVideoPause() {
                VungleRtbNativeAd.this.b.onVideoPause();
            }

            public void onVideoPlay() {
                VungleRtbNativeAd.this.b.onVideoPlay();
            }

            public void onVideoUnmute() {
                VungleRtbNativeAd.this.b.onVideoUnmute();
            }
        });
        String appIcon = this.c.getAppIcon();
        if (!TextUtils.isEmpty(appIcon) && appIcon.startsWith("file://")) {
            setIcon(new VungleNativeMappedImage(Uri.parse(appIcon)));
        }
        setMediaContentAspectRatio(this.c.getMediaAspectRatio());
        if (VungleMediationAdapter.runtimeGmaSdkListensToAdapterReportedImpressions()) {
            setOverrideImpressionRecording(true);
        }
        setOverrideClickHandling(true);
    }

    public void onAdClicked(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdClicked();
            this.b.onAdOpened();
        }
    }

    public void onAdFailedToLoad(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        this.a.onFailure(VungleMediationAdapter.getAdError(vungleError));
    }

    public void onAdFailedToPlay(@NonNull BaseAd baseAd, @NonNull VungleError vungleError) {
        Log.w(VungleMediationAdapter.TAG, VungleMediationAdapter.getAdError(vungleError).toString());
    }

    public void onAdImpression(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.reportAdImpression();
        }
    }

    public void onAdLeftApplication(@NonNull BaseAd baseAd) {
        MediationNativeAdCallback mediationNativeAdCallback = this.b;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onAdLeftApplication();
        }
    }

    public void onAdLoaded(@NonNull BaseAd baseAd) {
        h();
        this.b = (MediationNativeAdCallback) this.a.onSuccess(this);
    }

    public void render(@NonNull MediationNativeAdConfiguration mediationNativeAdConfiguration) {
        int i;
        final int i2;
        Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
        NativeAdOptions nativeAdOptions = mediationNativeAdConfiguration.getNativeAdOptions();
        final VideoOptions videoOptions = nativeAdOptions.getVideoOptions();
        final Context context = mediationNativeAdConfiguration.getContext();
        String string = serverParameters.getString("appid");
        if (TextUtils.isEmpty(string)) {
            AdError adError = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or invalid app ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError.toString());
            this.a.onFailure(adError);
            return;
        }
        final String string2 = serverParameters.getString("placementID");
        if (TextUtils.isEmpty(string2)) {
            AdError adError2 = new AdError(101, "Failed to load bidding native ad from Liftoff Monetize. Missing or Invalid placement ID configured for this ad source instance in the AdMob or Ad Manager UI.", VungleMediationAdapter.ERROR_DOMAIN);
            Log.d(VungleMediationAdapter.TAG, adError2.toString());
            this.a.onFailure(adError2);
            return;
        }
        this.e = mediationNativeAdConfiguration.getBidResponse();
        int adChoicesPlacement = nativeAdOptions.getAdChoicesPlacement();
        if (adChoicesPlacement != 0) {
            if (adChoicesPlacement == 2) {
                i2 = 3;
            } else if (adChoicesPlacement != 3) {
                i = 1;
            } else {
                i2 = 2;
            }
            final String watermark = mediationNativeAdConfiguration.getWatermark();
            VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeError(AdError adError3) {
                    Log.d(VungleMediationAdapter.TAG, adError3.toString());
                    VungleRtbNativeAd.this.a.onFailure(adError3);
                }

                @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
                public void onInitializeSuccess() {
                    VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                    vungleRtbNativeAd.c = vungleRtbNativeAd.f.createNativeAd(context, string2);
                    VungleRtbNativeAd.this.c.setAdOptionsPosition(i2);
                    VungleRtbNativeAd.this.c.setAdListener(VungleRtbNativeAd.this);
                    if (videoOptions != null) {
                        VungleRtbNativeAd.this.c.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptions.getStartMuted()));
                    }
                    VungleRtbNativeAd.this.d = new MediaView(context);
                    if (!TextUtils.isEmpty(watermark)) {
                        VungleRtbNativeAd.this.c.getAdConfig().setWatermark(watermark);
                    }
                    VungleRtbNativeAd.this.c.load(VungleRtbNativeAd.this.e);
                }
            });
        }
        i = 0;
        i2 = i;
        final String watermark2 = mediationNativeAdConfiguration.getWatermark();
        VungleInitializer.getInstance().initialize(string, context, new VungleInitializer.VungleInitializationListener() { // from class: com.google.ads.mediation.vungle.rtb.VungleRtbNativeAd.1
            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeError(AdError adError3) {
                Log.d(VungleMediationAdapter.TAG, adError3.toString());
                VungleRtbNativeAd.this.a.onFailure(adError3);
            }

            @Override // com.google.ads.mediation.vungle.VungleInitializer.VungleInitializationListener
            public void onInitializeSuccess() {
                VungleRtbNativeAd vungleRtbNativeAd = VungleRtbNativeAd.this;
                vungleRtbNativeAd.c = vungleRtbNativeAd.f.createNativeAd(context, string2);
                VungleRtbNativeAd.this.c.setAdOptionsPosition(i2);
                VungleRtbNativeAd.this.c.setAdListener(VungleRtbNativeAd.this);
                if (videoOptions != null) {
                    VungleRtbNativeAd.this.c.getVideoOptions().setStartMuted(Boolean.valueOf(videoOptions.getStartMuted()));
                }
                VungleRtbNativeAd.this.d = new MediaView(context);
                if (!TextUtils.isEmpty(watermark2)) {
                    VungleRtbNativeAd.this.c.getAdConfig().setWatermark(watermark2);
                }
                VungleRtbNativeAd.this.c.load(VungleRtbNativeAd.this.e);
            }
        });
    }

    public void trackViews(@NonNull View view, @NonNull Map<String, View> map, @NonNull Map<String, View> map2) {
        super.trackViews(view, map, map2);
        String str = VungleMediationAdapter.TAG;
        Log.d(str, "trackViews()");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (this.c == null) {
                return;
            }
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (!(childAt instanceof FrameLayout)) {
                Log.d(str, "Vungle requires a FrameLayout to render the native ad.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            ImageView imageView = null;
            View value = null;
            for (Map.Entry<String, View> entry : map.entrySet()) {
                arrayList.add(entry.getValue());
                if (entry.getKey().equals("3003")) {
                    value = entry.getValue();
                } else if (entry.getKey().equals("3010")) {
                    arrayList.add(this.d);
                }
            }
            if (value instanceof ImageView) {
                imageView = (ImageView) value;
            } else {
                Log.d(VungleMediationAdapter.TAG, "The view to display a Vungle native icon image is not a type of ImageView, so it can't be registered for click events.");
            }
            this.c.registerViewForInteraction((FrameLayout) childAt, this.d, imageView, arrayList);
        }
    }

    public void untrackView(@NonNull View view) {
        super.untrackView(view);
        Log.d(VungleMediationAdapter.TAG, "untrackView()");
        NativeAd nativeAd = this.c;
        if (nativeAd == null) {
            return;
        }
        nativeAd.unregisterView();
    }

    public void onAdEnd(@NonNull BaseAd baseAd) {
    }

    public void onAdStart(@NonNull BaseAd baseAd) {
    }
}
