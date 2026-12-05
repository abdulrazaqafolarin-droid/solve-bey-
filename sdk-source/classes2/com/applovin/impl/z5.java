package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class z5 extends r5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinNativeAdLoadListener f1152i;

    public z5(u uVar, String str, AppLovinNativeAdLoadListener appLovinNativeAdLoadListener, com.applovin.impl.sdk.k kVar) {
        super(uVar, str, kVar);
        this.f1152i = appLovinNativeAdLoadListener;
    }

    @Override // com.applovin.impl.r5
    public i5 a(JSONObject jSONObject) {
        return new g6(jSONObject, this.f1152i, this.a);
    }

    @Override // com.applovin.impl.r5
    public String e() {
        return r0.d(this.a);
    }

    @Override // com.applovin.impl.r5
    public String f() {
        return r0.e(this.a);
    }

    @Override // com.applovin.impl.r5
    public void a(int i2, String str) {
        super.a(i2, str);
        this.f1152i.onNativeAdLoadFailed(new AppLovinError(i2, str));
    }
}
