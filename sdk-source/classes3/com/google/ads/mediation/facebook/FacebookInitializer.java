package com.google.ads.mediation.facebook;

import android.content.Context;
import com.facebook.ads.AudienceNetworkAds;
import com.google.android.gms.ads.AdError;
import java.util.ArrayList;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes3.dex */
class FacebookInitializer implements AudienceNetworkAds.InitListener {
    public static FacebookInitializer d;
    public boolean a = false;
    public boolean b = false;
    public final ArrayList<Listener> c = new ArrayList<>();

    public interface Listener {
        void onInitializeError(AdError adError);

        void onInitializeSuccess();
    }

    public static FacebookInitializer a() {
        if (d == null) {
            d = new FacebookInitializer();
        }
        return d;
    }

    public void b(Context context, ArrayList<String> arrayList, Listener listener) {
        if (this.a) {
            this.c.add(listener);
        } else {
            if (this.b) {
                listener.onInitializeSuccess();
                return;
            }
            this.a = true;
            a().c.add(listener);
            AudienceNetworkAds.buildInitSettings(context).withMediationService("GOOGLE:6.21.0.1").withPlacementIds(arrayList).withInitListener(this).initialize();
        }
    }

    @Override // com.facebook.ads.AudienceNetworkAds.InitListener
    public void onInitialized(AudienceNetworkAds.InitResult initResult) {
        this.a = false;
        this.b = initResult.isSuccess();
        for (Listener listener : this.c) {
            if (initResult.isSuccess()) {
                listener.onInitializeSuccess();
            } else {
                listener.onInitializeError(new AdError(104, initResult.getMessage(), "com.google.ads.mediation.facebook"));
            }
        }
        this.c.clear();
    }
}
