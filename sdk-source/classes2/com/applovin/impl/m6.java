package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class m6 extends o6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f892g;

    public m6(com.applovin.impl.sdk.ad.b bVar, com.applovin.impl.sdk.k kVar) {
        super("TaskReportAppLovinReward", kVar);
        this.f892g = bVar;
    }

    @Override // com.applovin.impl.q6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.f892g.getAdZone().e());
        JsonUtils.putInt(jSONObject, "fire_percent", this.f892g.P());
        String clCode = this.f892g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.o6
    public void b(JSONObject jSONObject) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Reported reward successfully for ad: " + this.f892g);
        }
    }

    @Override // com.applovin.impl.q6
    public String f() {
        return "2.0/cr";
    }

    @Override // com.applovin.impl.o6
    public o4 h() {
        return this.f892g.i();
    }

    @Override // com.applovin.impl.o6
    public void i() {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "No reward result was found for ad: " + this.f892g);
        }
    }

    @Override // com.applovin.impl.q6
    public void a(int i2) {
        super.a(i2);
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "Failed to report reward for ad: " + this.f892g + " - error code: " + i2);
        }
        this.a.g().a(d2.H, this.f892g);
    }
}
