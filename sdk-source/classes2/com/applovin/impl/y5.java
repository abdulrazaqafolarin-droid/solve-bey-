package com.applovin.impl;

import com.applovin.impl.sdk.AppLovinError;
import com.applovin.sdk.AppLovinAdLoadListener;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class y5 extends r5 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AppLovinAdLoadListener f1140i;

    public y5(u uVar, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.k kVar) {
        this(uVar, appLovinAdLoadListener, "TaskFetchNextAd", kVar);
    }

    @Override // com.applovin.impl.r5
    public i5 a(JSONObject jSONObject) {
        return new e6(jSONObject, this.f1009g, this.f1140i, this.a);
    }

    @Override // com.applovin.impl.r5
    public String e() {
        return r0.a(this.a);
    }

    @Override // com.applovin.impl.r5
    public String f() {
        return r0.b(this.a);
    }

    public y5(u uVar, AppLovinAdLoadListener appLovinAdLoadListener, String str, com.applovin.impl.sdk.k kVar) {
        super(uVar, str, kVar);
        this.f1140i = appLovinAdLoadListener;
    }

    @Override // com.applovin.impl.r5
    public void a(int i2, String str) {
        super.a(i2, str);
        AppLovinAdLoadListener appLovinAdLoadListener = this.f1140i;
        if (!(appLovinAdLoadListener instanceof m2)) {
            appLovinAdLoadListener.failedToReceiveAd(i2);
        } else {
            ((m2) this.f1140i).failedToReceiveAdV2(new AppLovinError(i2, str));
        }
    }
}
