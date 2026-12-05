package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.u4;
import com.azure.core.util.polling.implementation.PollingConstants;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class d {
    private String a;
    private String b;
    private String c;
    private String d;
    private Map e;
    private Map f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f1088g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private u4.a f1089h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f1090i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f1091j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1092k;
    private boolean l;
    private String m;
    private int n;

    public static class b {
        private String a;
        private String b;
        private String c;
        private String d;
        private Map e;
        private Map f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Map f1093g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private u4.a f1094h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f1095i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f1096j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private boolean f1097k;
        private boolean l;

        public b a(String str) {
            this.d = str;
            return this;
        }

        public b b(String str) {
            this.a = str;
            return this;
        }

        public b c(String str) {
            this.b = str;
            return this;
        }

        public b d(String str) {
            this.c = str;
            return this;
        }

        public b a(Map map) {
            this.f = map;
            return this;
        }

        public b b(Map map) {
            this.e = map;
            return this;
        }

        public b c(Map map) {
            this.f1093g = map;
            return this;
        }

        public b d(boolean z) {
            this.f1097k = z;
            return this;
        }

        public b a(u4.a aVar) {
            this.f1094h = aVar;
            return this;
        }

        public b b(boolean z) {
            this.l = z;
            return this;
        }

        public b c(boolean z) {
            this.f1096j = z;
            return this;
        }

        public b a(boolean z) {
            this.f1095i = z;
            return this;
        }

        public d a() {
            return new d(this);
        }
    }

    public static b b() {
        return new b();
    }

    public void a() {
        Map map = CollectionUtils.map(this.e);
        map.put("postback_ts", String.valueOf(System.currentTimeMillis()));
        this.e = map;
    }

    public int c() {
        return this.n;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.m;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.a.equals(((d) obj).a);
    }

    public u4.a f() {
        return this.f1089h;
    }

    public Map g() {
        return this.f;
    }

    public String h() {
        return this.b;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public Map i() {
        return this.e;
    }

    public Map j() {
        return this.f1088g;
    }

    public String k() {
        return this.c;
    }

    public void l() {
        this.n++;
    }

    public boolean m() {
        return this.f1092k;
    }

    public boolean n() {
        return this.f1090i;
    }

    public boolean o() {
        return this.f1091j;
    }

    public boolean p() {
        return this.l;
    }

    public JSONObject q() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("uniqueId", this.a);
        jSONObject.put("communicatorRequestId", this.m);
        jSONObject.put(PollingConstants.HTTP_METHOD, this.b);
        jSONObject.put("targetUrl", this.c);
        jSONObject.put("backupUrl", this.d);
        jSONObject.put("encodingType", this.f1089h);
        jSONObject.put("isEncodingEnabled", this.f1090i);
        jSONObject.put("gzipBodyEncoding", this.f1091j);
        jSONObject.put("isAllowedPreInitEvent", this.f1092k);
        jSONObject.put("attemptNumber", this.n);
        if (this.e != null) {
            jSONObject.put("parameters", new JSONObject(this.e));
        }
        if (this.f != null) {
            jSONObject.put("httpHeaders", new JSONObject(this.f));
        }
        if (this.f1088g != null) {
            jSONObject.put("requestBody", new JSONObject(this.f1088g));
        }
        return jSONObject;
    }

    public String toString() {
        return "PostbackRequest{uniqueId='" + this.a + "', communicatorRequestId='" + this.m + "', httpMethod='" + this.b + "', targetUrl='" + this.c + "', backupUrl='" + this.d + "', attemptNumber=" + this.n + ", isEncodingEnabled=" + this.f1090i + ", isGzipBodyEncoding=" + this.f1091j + ", isAllowedPreInitEvent=" + this.f1092k + ", shouldFireInWebView=" + this.l + '}';
    }

    public d(JSONObject jSONObject, k kVar) throws JSONException {
        String string = JsonUtils.getString(jSONObject, "uniqueId", UUID.randomUUID().toString());
        String string2 = JsonUtils.getString(jSONObject, "communicatorRequestId", "");
        String string3 = JsonUtils.getString(jSONObject, PollingConstants.HTTP_METHOD, "");
        String string4 = jSONObject.getString("targetUrl");
        String string5 = JsonUtils.getString(jSONObject, "backupUrl", "");
        int i2 = jSONObject.getInt("attemptNumber");
        Map mapSynchronizedMap = JsonUtils.valueExists(jSONObject, "parameters") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("parameters"))) : new HashMap();
        Map mapSynchronizedMap2 = JsonUtils.valueExists(jSONObject, "httpHeaders") ? Collections.synchronizedMap(JsonUtils.toStringMap(jSONObject.getJSONObject("httpHeaders"))) : new HashMap();
        Map mapSynchronizedMap3 = JsonUtils.valueExists(jSONObject, "requestBody") ? Collections.synchronizedMap(JsonUtils.toStringObjectMap(jSONObject.getJSONObject("requestBody"))) : new HashMap();
        this.a = string;
        this.b = string3;
        this.m = string2;
        this.c = string4;
        this.d = string5;
        this.e = mapSynchronizedMap;
        this.f = mapSynchronizedMap2;
        this.f1088g = mapSynchronizedMap3;
        this.f1089h = u4.a.a(jSONObject.optInt("encodingType", u4.a.DEFAULT.b()));
        this.f1090i = jSONObject.optBoolean("isEncodingEnabled", false);
        this.f1091j = jSONObject.optBoolean("gzipBodyEncoding", false);
        this.f1092k = jSONObject.optBoolean("isAllowedPreInitEvent", false);
        this.l = jSONObject.optBoolean("shouldFireInWebView", false);
        this.n = i2;
    }

    private d(b bVar) {
        this.a = UUID.randomUUID().toString();
        this.b = bVar.b;
        this.c = bVar.c;
        this.d = bVar.d;
        this.e = bVar.e;
        this.f = bVar.f;
        this.f1088g = bVar.f1093g;
        this.f1089h = bVar.f1094h;
        this.f1090i = bVar.f1095i;
        this.f1091j = bVar.f1096j;
        this.f1092k = bVar.f1097k;
        this.l = bVar.l;
        this.m = bVar.a;
        this.n = 0;
    }
}
