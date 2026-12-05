package com.applovin.impl;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.azure.core.implementation.logging.LoggingKeys;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class s6 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p2 f1020g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Exception f1021h;

    public s6(com.applovin.impl.sdk.k kVar, p2 p2Var, Exception exc) {
        super("TaskValidateLicense", kVar);
        this.f1020g = p2Var;
        this.f1021h = exc;
    }

    private String e() {
        return r0.a((String) this.a.a(x4.v0), (String) this.a.a(x4.w0), this.a);
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        v.a aVarF = this.a.A().f();
        JsonUtils.putBoolean(jSONObject, "dnt", aVarF.c());
        JsonUtils.putString(jSONObject, "dnt_code", aVarF.b().b());
        if (((Boolean) this.a.a(x4.y3)).booleanValue() && StringUtils.isValidString(aVarF.a())) {
            JsonUtils.putString(jSONObject, "idfa", aVarF.a());
        }
        com.applovin.impl.sdk.l.b bVarH = this.a.A().H();
        if (((Boolean) this.a.a(x4.z3)).booleanValue() && bVarH != null) {
            JsonUtils.putString(jSONObject, "idfv", bVarH.a);
            JsonUtils.putInt(jSONObject, "idfv_scope", bVarH.b);
        }
        String strE = this.a.w0().e();
        if (((Boolean) this.a.a(x4.A3)).booleanValue() && StringUtils.isValidString(strE)) {
            JsonUtils.putString(jSONObject, "cuid", strE);
        }
        if (((Boolean) this.a.a(x4.D3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "compass_random_token", this.a.u());
        }
        if (((Boolean) this.a.a(x4.F3)).booleanValue()) {
            JsonUtils.putString(jSONObject, "applovin_random_token", this.a.h0());
        }
        JsonUtils.putAll(jSONObject, (Map<String, ?>) this.a.A().e());
        JSONObject jSONObject2 = new JSONObject();
        p2 p2Var = this.f1020g;
        if (p2Var != null) {
            JsonUtils.putString(jSONObject2, "lsig", p2Var.d());
            JsonUtils.putString(jSONObject2, "lsigd", this.f1020g.e());
            JsonUtils.putInt(jSONObject2, "r_code", this.f1020g.c());
            JsonUtils.putInt(jSONObject2, "n", this.f1020g.b());
        }
        Exception exc = this.f1021h;
        if (exc != null) {
            JsonUtils.putStringIfValid(jSONObject2, "lvfr", exc.toString());
        }
        JsonUtils.putObject(jSONObject, "lvd", jSONObject2);
        return jSONObject;
    }

    private String g() {
        return r0.a((String) this.a.a(x4.u0), (String) this.a.a(x4.w0), this.a);
    }

    @Override // java.lang.Runnable
    public void run() {
        a aVar = new a(com.applovin.impl.sdk.network.a.a(this.a).b(g()).a(e()).a(f()).c("POST").b(((Boolean) this.a.a(x4.Q5)).booleanValue()).a((Object) new JSONObject()).a(((Integer) this.a.a(x4.t3)).intValue()).a(u4.a.a(((Integer) this.a.a(x4.y5)).intValue())).a(), this.a);
        aVar.c(x4.u0);
        aVar.b(x4.v0);
        this.a.q0().a(aVar);
    }

    public class a extends l6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i2) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "License Validation successful");
            }
            a5.b(z4.f1149i, Boolean.FALSE, com.applovin.impl.sdk.k.o());
            Map map = CollectionUtils.map(JThirdPlatFormInterface.KEY_CODE, String.valueOf(i2));
            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, str, map);
            this.a.v0().d(d2.l, map);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i2, String str2, JSONObject jSONObject) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.b(this.b, "Failed to validate license: ");
            }
            if (!this.a.c(x4.A).contains(String.valueOf(i2))) {
                a5.b(z4.f1149i, Boolean.FALSE, com.applovin.impl.sdk.k.o());
            }
            Map map = CollectionUtils.map("error_code", String.valueOf(i2));
            CollectionUtils.putStringIfValid("error_message", str2, map);
            CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, str, map);
            this.a.v0().d(d2.m, map);
        }
    }
}
