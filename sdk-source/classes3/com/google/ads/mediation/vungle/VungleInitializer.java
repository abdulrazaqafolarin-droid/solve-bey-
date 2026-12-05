package com.google.ads.mediation.vungle;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.InitializationListener;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleError;
import com.vungle.ads.VunglePrivacySettings;
import com.vungle.ads.VungleWrapperFramework;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
public class VungleInitializer implements InitializationListener {
    public static final VungleInitializer c = new VungleInitializer();
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final ArrayList<VungleInitializationListener> b = new ArrayList<>();

    public interface VungleInitializationListener {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    public VungleInitializer() {
        VungleAds.setIntegrationName(VungleWrapperFramework.admob, "7.7.0.0".replace('.', '_'));
    }

    @NonNull
    public static VungleInitializer getInstance() {
        return c;
    }

    public void initialize(@NonNull String str, @NonNull Context context, @NonNull VungleInitializationListener vungleInitializationListener) {
        if (VungleSdkWrapper.delegate.isInitialized()) {
            vungleInitializationListener.onInitializeSuccess();
        } else {
            if (this.a.getAndSet(true)) {
                this.b.add(vungleInitializationListener);
                return;
            }
            updateCoppaAndUnderageConsentStatus(MobileAds.getRequestConfiguration());
            VungleSdkWrapper.delegate.init(context, str, this);
            this.b.add(vungleInitializationListener);
        }
    }

    public void onError(@NonNull VungleError vungleError) {
        AdError adError = VungleMediationAdapter.getAdError(vungleError);
        Iterator<VungleInitializationListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onInitializeError(adError);
        }
        this.b.clear();
        this.a.set(false);
    }

    public void onSuccess() {
        Iterator<VungleInitializationListener> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onInitializeSuccess();
        }
        this.b.clear();
        this.a.set(false);
    }

    public void updateCoppaAndUnderageConsentStatus(RequestConfiguration requestConfiguration) {
        if (requestConfiguration.getTagForChildDirectedTreatment() == 1 || requestConfiguration.getTagForUnderAgeOfConsent() == 1) {
            VunglePrivacySettings.setCOPPAStatus(true);
        } else if (requestConfiguration.getTagForChildDirectedTreatment() == 0 || requestConfiguration.getTagForUnderAgeOfConsent() == 0) {
            VunglePrivacySettings.setCOPPAStatus(false);
        }
    }
}
