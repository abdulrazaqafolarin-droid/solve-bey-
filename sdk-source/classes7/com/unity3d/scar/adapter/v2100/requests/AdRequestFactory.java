package com.unity3d.scar.adapter.v2100.requests;

import com.google.ads.mediation.admob.AdMobAdapter;
import com.google.android.gms.ads.AdRequest;
import com.unity3d.scar.adapter.common.requests.RequestExtras;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes7.dex */
public class AdRequestFactory {
    public RequestExtras a;

    public AdRequestFactory(RequestExtras requestExtras) {
        this.a = requestExtras;
    }

    public AdRequest buildAdRequest() {
        return getAdRequest().build();
    }

    public AdRequest buildAdRequestWithAdString(String str) {
        return str.isEmpty() ? buildAdRequest() : getAdRequest().setAdString(str).build();
    }

    public AdRequest.Builder getAdRequest() {
        return new AdRequest.Builder().setRequestAgent(this.a.getVersionName()).addNetworkExtrasBundle(AdMobAdapter.class, this.a.getExtras());
    }
}
