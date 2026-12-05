package com.applovin.impl;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinAdRewardListener;
import com.applovin.sdk.AppLovinErrorCodes;
import java.util.Collections;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class t6 extends v6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.applovin.impl.sdk.ad.b f1103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AppLovinAdRewardListener f1104h;

    public t6(com.applovin.impl.sdk.ad.b bVar, AppLovinAdRewardListener appLovinAdRewardListener, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateAppLovinReward", kVar);
        this.f1103g = bVar;
        this.f1104h = appLovinAdRewardListener;
    }

    @Override // com.applovin.impl.q6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.ZONE_ID, this.f1103g.getAdZone().e());
        String clCode = this.f1103g.getClCode();
        if (!StringUtils.isValidString(clCode)) {
            clCode = "NO_CLCODE";
        }
        JsonUtils.putString(jSONObject, "clcode", clCode);
    }

    @Override // com.applovin.impl.q6
    public String f() {
        return "2.0/vr";
    }

    @Override // com.applovin.impl.v6
    public boolean h() {
        return this.f1103g.K0();
    }

    @Override // com.applovin.impl.v6
    public void a(o4 o4Var) {
        this.f1103g.a(o4Var);
        String strB = o4Var.b();
        Map<String, String> mapA = o4Var.a();
        if (strB.equals("accepted")) {
            this.f1104h.userRewardVerified(this.f1103g, mapA);
            return;
        }
        if (strB.equals("quota_exceeded")) {
            this.f1104h.userOverQuota(this.f1103g, mapA);
        } else if (strB.equals("rejected")) {
            this.f1104h.userRewardRejected(this.f1103g, mapA);
        } else {
            this.f1104h.validationRequestFailed(this.f1103g, AppLovinErrorCodes.INCENTIVIZED_UNKNOWN_SERVER_ERROR);
        }
    }

    @Override // com.applovin.impl.q6
    public void a(int i2) {
        String str;
        super.a(i2);
        if (i2 >= 400 && i2 < 500) {
            this.f1104h.userRewardRejected(this.f1103g, Collections.emptyMap());
            str = "rejected";
        } else {
            this.f1104h.validationRequestFailed(this.f1103g, i2);
            str = "network_timeout";
        }
        this.f1103g.a(o4.a(str));
    }
}
