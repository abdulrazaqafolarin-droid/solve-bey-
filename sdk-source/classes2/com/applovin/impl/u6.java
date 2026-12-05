package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class u6 extends v6 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final c3 f1114g;

    public u6(c3 c3Var, com.applovin.impl.sdk.k kVar) {
        super("TaskValidateMaxReward", kVar);
        this.f1114g = c3Var;
    }

    @Override // com.applovin.impl.q6
    public void a(JSONObject jSONObject) {
        JsonUtils.putString(jSONObject, AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, this.f1114g.getAdUnitId());
        JsonUtils.putString(jSONObject, "placement", this.f1114g.getPlacement());
        JsonUtils.putString(jSONObject, "custom_data", this.f1114g.e());
        JsonUtils.putString(jSONObject, "ad_format", this.f1114g.getFormat().getLabel());
        String strS0 = this.f1114g.s0();
        if (!StringUtils.isValidString(strS0)) {
            strS0 = "NO_MCODE";
        }
        JsonUtils.putString(jSONObject, "mcode", strS0);
        String strB = this.f1114g.B();
        if (!StringUtils.isValidString(strB)) {
            strB = "NO_BCODE";
        }
        JsonUtils.putString(jSONObject, "bcode", strB);
    }

    @Override // com.applovin.impl.q6
    public String f() {
        return "2.0/mvr";
    }

    @Override // com.applovin.impl.v6
    public boolean h() {
        return this.f1114g.w0();
    }

    @Override // com.applovin.impl.v6
    public void a(o4 o4Var) {
        this.f1114g.a(o4Var);
    }

    @Override // com.applovin.impl.q6
    public void a(int i2) {
        String str;
        super.a(i2);
        if (i2 >= 400 && i2 < 500) {
            str = "rejected";
        } else {
            str = "network_timeout";
        }
        this.f1114g.a(o4.a(str));
        this.a.P().a(d2.v0, this.f1114g, CollectionUtils.hashMap("error_message", str));
    }
}
