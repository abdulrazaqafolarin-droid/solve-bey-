package com.applovin.impl;

import cn.jpush.android.api.JThirdPlatFormInterface;
import com.applovin.impl.sdk.AppLovinError;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.azure.core.implementation.logging.LoggingKeys;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public abstract class r5 extends i5 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected final u f1009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f1010h;

    public r5(u uVar, String str, com.applovin.impl.sdk.k kVar) {
        super(str, kVar);
        this.f1009g = uVar;
        this.f1010h = kVar.b();
    }

    private Map g() {
        HashMap map = new HashMap(3);
        map.put("AppLovin-Zone-Id", this.f1009g.e());
        if (this.f1009g.f() != null) {
            map.put("AppLovin-Ad-Size", this.f1009g.f().getLabel());
        }
        if (this.f1009g.g() != null) {
            map.put("AppLovin-Ad-Type", this.f1009g.g().getLabel());
        }
        return map;
    }

    public abstract i5 a(JSONObject jSONObject);

    public void a(int i2, String str) {
        if (com.applovin.impl.sdk.o.a()) {
            this.c.b(this.b, "Unable to fetch " + this.f1009g + " ad: server returned " + i2);
        }
        this.a.g().a(d2.z, this.f1009g, new AppLovinError(i2, str));
    }

    public void b(JSONObject jSONObject) {
        r0.c(jSONObject, this.a);
        r0.b(jSONObject, this.a);
        r0.a(jSONObject, this.a);
        u.a(jSONObject);
        this.a.q0().a(a(jSONObject));
    }

    public abstract String e();

    public abstract String f();

    public Map h() {
        HashMap map = new HashMap(4);
        map.put(AppLovinUtils.ServerParameterKeys.ZONE_ID, this.f1009g.e());
        if (this.f1009g.f() != null) {
            map.put("size", this.f1009g.f().getLabel());
        }
        if (this.f1009g.g() != null) {
            map.put("require", this.f1009g.g().getLabel());
        }
        return map;
    }

    @Override // java.lang.Runnable
    public void run() {
        u4.a aVarA;
        Map map;
        if (com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "Fetching next ad of zone: " + this.f1009g);
        }
        if (((Boolean) this.a.a(x4.T3)).booleanValue() && n7.k() && com.applovin.impl.sdk.o.a()) {
            this.c.a(this.b, "User is connected to a VPN");
        }
        n7.a(this.a, this.b);
        this.a.g().a(d2.x, this.f1009g, (AppLovinError) null);
        try {
            JSONObject andResetCustomPostBody = this.a.k().getAndResetCustomPostBody();
            String str = "POST";
            if (((Boolean) this.a.a(x4.h3)).booleanValue()) {
                aVarA = u4.a.a(((Integer) this.a.a(x4.s5)).intValue());
                JSONObject jSONObject = new JSONObject(this.a.A().a(h(), false, true));
                map = new HashMap();
                if (!((Boolean) this.a.a(x4.D5)).booleanValue() && !((Boolean) this.a.a(x4.z5)).booleanValue()) {
                    map.put("rid", UUID.randomUUID().toString());
                }
                if (!((Boolean) this.a.a(x4.k5)).booleanValue()) {
                    map.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.i0());
                }
                JsonUtils.putAll(jSONObject, andResetCustomPostBody);
                andResetCustomPostBody = jSONObject;
            } else {
                u4.a aVarA2 = u4.a.a(((Integer) this.a.a(x4.t5)).intValue());
                Map mapA = n7.a(this.a.A().a(h(), false, false));
                if (!((Boolean) this.a.a(x4.M6)).booleanValue()) {
                    mapA.remove("video_decoders");
                }
                if (andResetCustomPostBody == null) {
                    str = "GET";
                    andResetCustomPostBody = null;
                }
                aVarA = aVarA2;
                map = mapA;
            }
            if (n7.h(a()) || n7.j(a())) {
                map.putAll(this.a.k().getAndResetCustomQueryParams());
            }
            if (StringUtils.isValidString(this.f1010h)) {
                map.put("sts", this.f1010h);
            }
            com.applovin.impl.sdk.network.a.C0060a c0060aF = com.applovin.impl.sdk.network.a.a(this.a).b(f()).a(e()).b(map).c(str).a(g()).a((Object) new JSONObject()).a(((Integer) this.a.a(x4.W2)).intValue()).c(((Boolean) this.a.a(x4.X2)).booleanValue()).d(((Boolean) this.a.a(x4.Y2)).booleanValue()).c(((Integer) this.a.a(x4.V2)).intValue()).a(aVarA).f(true);
            if (andResetCustomPostBody != null) {
                c0060aF.a(andResetCustomPostBody);
                c0060aF.b(((Boolean) this.a.a(x4.N5)).booleanValue());
            }
            a aVar = new a(c0060aF.a(), this.a);
            aVar.c(x4.l0);
            aVar.b(x4.m0);
            this.a.q0().a(aVar);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.o.a()) {
                this.c.a(this.b, "Unable to fetch ad for zone id: " + this.f1009g, th);
            }
            a(0, th.getMessage());
        }
    }

    public class a extends l6 {
        public a(com.applovin.impl.sdk.network.a aVar, com.applovin.impl.sdk.k kVar) {
            super(aVar, kVar);
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, JSONObject jSONObject, int i2) {
            if (i2 == 200) {
                JsonUtils.putLong(jSONObject, "ad_fetch_latency_millis", this.l.a());
                JsonUtils.putLong(jSONObject, "ad_fetch_response_size", this.l.b());
                HashMap map = new HashMap(5);
                CollectionUtils.putStringIfValid(LoggingKeys.URL_KEY, StringUtils.getHost(str), map);
                CollectionUtils.putStringIfValid(JThirdPlatFormInterface.KEY_CODE, String.valueOf(i2), map);
                CollectionUtils.putStringIfValid("ad_zone_id", r5.this.f1009g.e(), map);
                CollectionUtils.putStringIfValid("latency_ms", String.valueOf(this.l.a()), map);
                CollectionUtils.putStringIfValid("response_size", String.valueOf(this.l.b()), map);
                this.a.g().d(d2.y, map);
                r5.this.b(jSONObject);
                return;
            }
            r5.this.a(i2, MaxAdapterError.NO_FILL.getErrorMessage());
        }

        @Override // com.applovin.impl.l6, com.applovin.impl.q0.e
        public void a(String str, int i2, String str2, JSONObject jSONObject) {
            r5.this.a(i2, str2);
            this.a.D().a("fetchAd", str, i2, str2);
        }
    }
}
